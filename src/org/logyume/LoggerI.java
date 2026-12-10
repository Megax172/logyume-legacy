package org.logyume;

public interface LoggerI {
	
	void info(String msg, Object... args);
	
	void debug(String msg, Object... args);
	
	void warn(String msg, Object... args);
	
	void error(String msg, Object... args);
	
	void fatal(Throwable thrown, String msg, Object... args);
	
}
