package org.logyume;

import java.util.HashMap;
import java.util.Map;

public final class Config {
	private final Map<String, String> configMap;
	
	Config() {
		this.configMap = new HashMap<>(3);
		
		this.configMap.put("debug", "false");
		this.configMap.put("timestamp", "false");
		this.configMap.put("channel", "standard");
	}
	
	public void enableDebug(boolean choice) {
		this.configMap.replace("debug", choice ? "true" : "false");
	}
	
	public void enableTimestamp(boolean choice) {
		this.configMap.replace("timestamp", choice ? "true" : "false");
	}
	
	public void setLogChannel(LogChannel channel) {
		switch(channel) {
		case STANDARD:
			this.configMap.replace("channel", "standard");
			break;
		case TERMINAL:
			this.configMap.replace("channel", "terminal");
			break;
		}
	}
	
	Map<String, String> getConfigMap() {
		return this.configMap;
	}
	
	public enum LogChannel {
		STANDARD,
		TERMINAL;
	}
	
}
