package org.logyume.event;

public enum Level {
	INFO("[INFO]"),
	DEBUG("[DEBUG]"),
	WARN("[WARN]"),
	ERROR("[ERROR]"),
	FATAL("[FATAL]");
	private final String literal;
	
	private Level(String literal) {
		this.literal = literal;
	}
	
	@Override
	public String toString() {
		return this.literal;
	}
	
}
