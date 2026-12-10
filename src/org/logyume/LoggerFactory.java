package org.logyume;

import static java.lang.StackWalker.Option.RETAIN_CLASS_REFERENCE;

import org.logyume.api.LoggerLinker;
import org.logyume.core.Config;

public final class LoggerFactory {
	private static final StackWalker WALKER = StackWalker.getInstance(RETAIN_CLASS_REFERENCE);
	private static final LoggerLinkerI LINKER = new LoggerLinker();
	
	public static LoggerI getLogger() {
		return getLogger(WALKER.getCallerClass().getName());
	}
	
	public static LoggerI getLogger(Class<?> clazz) {
		return getLogger(clazz.getName());
	}
	
	public static LoggerI getLogger(final String name) {
		return LINKER.getLogger(name);
	}
	
	public static Config getConfig() {
		return Config.getConfig();
	}
	
	private LoggerFactory() {}
	
}
