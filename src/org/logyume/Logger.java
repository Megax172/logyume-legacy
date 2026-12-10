package org.logyume;

import java.util.Map;

import org.logyume.core.AsyncCore;
import org.logyume.core.Level;
import org.logyume.core.LogEvent;
import org.logyume.core.Output;

final class Logger implements LoggerI {
	private final AsyncCore core;
	private final String name;
	
	Logger(final Map<String, String> config, final String name) {
		Output out;
		
		switch(config.get("channel")) {
		case "standard":
			out = Output.retrieveStdOut();
			break;
		case "terminal":
			out = Output.retrieveTerminal();
			break;
			default:
				out = Output.retrieveStdOut();
		}
		this.core = AsyncCore.getInstance(out, getBoolean(config.get("debug")), getBoolean(config.get("timestamp")));
		this.name = name;
	}
	
	private boolean getBoolean(String val) {
		switch(val) {
		case "true":
			return true;
		case "false":
			return false;
		}
		return false;
	}
	
	@Override
	public void info(String msg, Object... args) {
		this.core.submit(LogEvent.genEvent(Level.INFO, this.name, null, msg, args));
	}

	@Override
	public void debug(String msg, Object... args) {
		this.core.submit(LogEvent.genEvent(Level.DEBUG, this.name, null, msg, args));
	}

	@Override
	public void warn(String msg, Object... args) {
		this.core.submit(LogEvent.genEvent(Level.WARN, this.name, null, msg, args));
	}

	@Override
	public void error(String msg, Object... args) {
		this.core.submit(LogEvent.genEvent(Level.ERROR, this.name, null, msg, args));
	}

	@Override
	public void fatal(Throwable e, String msg, Object... args) {
		this.core.submit(LogEvent.genEvent(Level.FATAL, this.name, e, msg, args));
	}

}
