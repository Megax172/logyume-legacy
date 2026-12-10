package org.logyume.core;

import java.text.SimpleDateFormat;
import java.util.Formatter;
import java.util.Objects;

public final class AsyncCore {
	private static AsyncCore core;
	
	private final Output output;
	private boolean debug;
	private boolean time;
	private final RingBuffer<LogEvent> logQueue;
	private volatile boolean active;
	
	public static AsyncCore getInstance(Output output, boolean debug, boolean time) {
		if(core == null) {
			core = new AsyncCore(output, debug, time);
		}
		return core; // One instance per VM
	}
	
	private AsyncCore(Output output, boolean debug, boolean time) {
		this.output = Objects.requireNonNull(output);
		this.debug = debug;
		this.time = time;
		this.logQueue = new RingBuffer<>(64);
		
		this.active = true;
		
		Runtime.getRuntime().addShutdownHook(new Thread(this::terminate, "Logger-Shutdown"));
		
		Thread thread = new Thread(this::manage, "Logger-Thread");
		thread.setDaemon(true);
		thread.start();
	}
	
	private void manage() {
		while(this.active) {
			LogEvent e = this.logQueue.poll();
			if(e != null) process(e);
		}
	}
	
	public void submit(LogEvent e) {
		this.logQueue.offer(e);
	}
	
	public void terminate() {
		if(!this.active) return;
		this.active = false;
		
		LogEvent remaining;
		
		while((remaining = this.logQueue.poll()) != null) {
			this.process(remaining);
		}
		this.output.markFinish();
	}
	
	private void process(LogEvent e) {
		if(!this.debug && e.level == Level.DEBUG) return;
		StringBuilder builder = new StringBuilder();
		
		if(this.time) {
			String time = SimpleDateFormat.getTimeInstance().format(e.time);
			builder.append(time).append(" - ");
		}
		builder.append(e.callerName).append(" ");
		builder.append(e.level.toString()).append(" >> ");
		
		String result;
		
		if(e.arguments.length != 0) {
			Formatter formatter = new Formatter(builder);
			formatter.format(e.message, e.arguments);
			
			result = formatter.toString();
			
			formatter.close();
		} else {
			builder.append(e.message);
			result = builder.toString();
		}
		this.output.appendLog(e.level, result);
		if(e.exception != null) this.output.appendLog(Level.FATAL, e.exception.toString());
	}
	
}
