package org.logyume.core;

import java.text.SimpleDateFormat;
import java.util.Formatter;
import java.util.Objects;

import org.logyume.Output;
import org.logyume.event.Level;
import org.logyume.event.LogEvent;

public class AsyncCore {
	private static final AsyncCore INSTANCE;
	
	private final Output output;
	private boolean logDebug;
	private boolean showTime;
	private RingBuffer<LogEvent> logQueue;
	private volatile boolean active;
	
	static {
		Config config = Config.getConfig();
		Output output; // Immutable once the static instance is created
		
		switch(config.getOutputMode()) {
		case JVM_CONSOLE:
			output = new DefaultOut();
			break;
		case TERMINAL:
			output = new Terminal();
			break;
		case CUSTOM:
			output = config.getOutputClass();
			break;
			default:
				output = new DefaultOut();
				output.append("LOGYUME WARN: Using default output due to internal error.");
				break;
		}
		output.append("Running! . Logyume (v1.1 pre1)\n"); // Proud papa
		INSTANCE = new AsyncCore(output, config.logDebugEnabled(), config.showTimeEnabled());
	}
	
	public static AsyncCore getCore() {
		return INSTANCE;
	}
	
	private AsyncCore(Output output, boolean logDebug, boolean showTime) {
		this.output = Objects.requireNonNull(output);
		this.logQueue = new RingBuffer<>(256);
		this.logDebug = logDebug;
		this.showTime = showTime;
		
		Runtime.getRuntime().addShutdownHook(new Thread(this::terminate, "Logger-Shutdown"));
		Thread thread = new Thread(this::manage, "Logger-Thread");
		
		thread.setDaemon(true);
		thread.start();
		this.active = true;
	}
	
	private void manage() {
		while(this.active) {
			LogEvent e = this.logQueue.poll();
			if(e != null)
				process(e);
		}
	}
	
	public void submit(LogEvent event) {
		this.logQueue.offer(event); // Null pollution not checked
	}
	
	public void terminate() {
		if(!this.active) {
			return;
		}
		this.active = false;
		
		LogEvent remaining;
		
		while((remaining = this.logQueue.poll()) != null) {
			process(remaining);
		}
		this.output.finish();
	}
	
	private void process(LogEvent e) {
		if(!this.logDebug && e.level == Level.DEBUG) {
			return;
		}
		StringBuilder builder = new StringBuilder();
		
		if(this.showTime) {
			String time = SimpleDateFormat.getTimeInstance().format(e.time);
			builder.append(time).append(" - ");
		}
		builder.append(e.name).append(" ");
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
		this.output.append(result);
		
		if(e.thrown != null) {
			this.output.append(e.thrown.toString());
		}
	}
	
}
