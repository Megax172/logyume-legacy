package org.logyume.core;

import java.util.Date;

public class LogEvent {
	public Date time;
	public Level level;
	public String callerName;
	public Throwable exception;
	public String message;
	public Object[] arguments;
	
	private LogEvent(Date time, Level level, String name, Throwable exception, String message, Object[] arguments)
	{
		this.time = time;
		this.level = level;
		this.callerName = name;
		this.exception = exception;
		this.message = message;
		this.arguments = arguments;
	}
	
	public static LogEvent genEvent(Level level, String name, Throwable exception, String message, Object[] arguments)
	{
		return new LogEvent(new Date(), level, name, exception, message, arguments);
	}
	
}
