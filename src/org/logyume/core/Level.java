package org.logyume.core;

public enum Level {
	INFO("[INFO]"),
	DEBUG("[DEBUG]"),
	WARN("[WARN]"),
	ERROR("[ERROR]"),
	FATAL("[FATAL]");
	
	private final String toString;
	
	private Level(String toString) {
		this.toString = toString;
	}
	
	@Override
	public String toString() {
		return this.toString;
	}
	
}
