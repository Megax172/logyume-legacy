package org.logyume.event;

import java.util.Date;

public class LogEvent {
	public Date time;
	public Level level;
	public String name;
	public Throwable thrown;
	public String message;
	public Object[] arguments;
	
	public LogEvent(Level level, String name, Throwable thrown, String message, Object[] arguments)
	{
		this.time = new Date();
		this.level = level;
		this.name = name;
		this.thrown = thrown;
		this.message = message;
		this.arguments = arguments;
	}
	
}
