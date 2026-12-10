package org.logyume.api;

import org.logyume.LoggerI;
import org.logyume.core.AsyncCore;
import org.logyume.event.Level;
import org.logyume.event.LogEvent;

final class Logger implements LoggerI {
	private final String name;
	private final AsyncCore core;
	
	Logger(final String name) {
		this.name = name;
		this.core = AsyncCore.getCore();
	}
	
	@Override
	public void info(String msg, Object... args) {
		this.core.submit(new LogEvent(Level.INFO, this.name, null, msg, args));
	}

	@Override
	public void debug(String msg, Object... args) {
		this.core.submit(new LogEvent(Level.DEBUG, this.name, null, msg, args));
	}

	@Override
	public void warn(String msg, Object... args) {
		this.core.submit(new LogEvent(Level.WARN, this.name, null, msg, args));
	}

	@Override
	public void error(String msg, Object... args) {
		this.core.submit(new LogEvent(Level.ERROR, this.name, null, msg, args));
	}

	@Override
	public void fatal(Throwable thrown, String msg, Object... args) {
		this.core.submit(new LogEvent(Level.FATAL, this.name, thrown, msg, args));
	}

}
