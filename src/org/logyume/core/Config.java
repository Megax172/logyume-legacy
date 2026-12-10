package org.logyume.core;

import java.util.HashMap;
import java.util.Map;

import org.logyume.Output;

public class Config {
	private static final Config INSTANCE = new Config();
	
	private Map<String, Object> options;
	
	private Config() {
		this.options = new HashMap<>(4);
		
		this.options.put("logDebug", "false");
		this.options.put("showTime", "true");
		this.options.put("outputMode", "default");
		this.options.put("outputClass", null);
	}
	
	/* Used by internal core */
	
	boolean logDebugEnabled() {
		return Boolean.valueOf((String) this.options.get("logDebug"));
	}
	
	boolean showTimeEnabled() {
		return Boolean.valueOf((String) this.options.get("showTime"));
	}
	
	OutputMode getOutputMode() {
		switch((String) this.options.get("outputMode")) {
		case "default":
			return OutputMode.JVM_CONSOLE;
		case "terminal":
			return OutputMode.TERMINAL;
		case "userDefined":
			return OutputMode.CUSTOM;
		}
		return null; // If null returns get worried
	}
	
	Output getOutputClass() throws ClassCastException {
		return (Output) this.options.get("outputClass"); // Patched - not checked
	}
	
	/* --------------------- */
	
	public static Config getConfig() {
		return INSTANCE;
	}
	
	public Config doLogDebug(boolean flag) {
		this.options.replace("logDebug", flag ? "true" : "false");
		return INSTANCE;
	}
	
	public Config doShowTime(boolean flag) {
		this.options.replace("showTime", flag ? "true" : "false");
		return INSTANCE;
	}
	
	public Config setOutputMode(OutputMode mode) {
		this.options.replace("outputMode", mode.toString());
		return INSTANCE;
	}
	
	public Config setOutputClass(Output output) {
		this.options.replace("outputMode", OutputMode.CUSTOM.toString());
		this.options.replace("outputClass", output);
		return INSTANCE;
	}
	
	public enum OutputMode {
		JVM_CONSOLE("default"),
		TERMINAL("terminal"),
		CUSTOM("userDefined");
		private final String literal;
		
		private OutputMode(String literal) {
			this.literal = literal;
		}
		
		@Override
		public String toString() {
			return this.literal;
		}
		
	}
	
}
