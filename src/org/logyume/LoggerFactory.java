package org.logyume;

import java.lang.StackWalker.Option;

public final class LoggerFactory {
	private static final Config CONFIG = new Config();
	private static final StackWalker WALKER = StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE);
	
	public static LoggerI getLogger() {
		return getLogger(WALKER.getCallerClass().getName());
	}
	
	public static LoggerI getLogger(Class<?> clazz) {
		return getLogger(clazz.getName());
	}
	
	public static LoggerI getLogger(String name) {
		return new Logger(CONFIG.getConfigMap(), name);
	}
	
	public static Config getConfig() {
		return CONFIG;
	}
	
	private LoggerFactory() {}
	
}
