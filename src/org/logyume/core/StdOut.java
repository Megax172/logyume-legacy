package org.logyume.core;

public final class StdOut implements Output {
	private static final StdOut INSTANCE = new StdOut();
	
	private boolean active;
	
	static StdOut getInstance() {
		return INSTANCE;
	}
	
	private StdOut() {
		this.active = true;
	}
	
	@Override
	public void appendLog(Level level, String log) {
		if(!this.active) return;
		
		switch(level) {
		case INFO:
		case DEBUG:
			System.out.println(log);
			break;
		case WARN:
		case ERROR:
		case FATAL:
			System.err.println(log);
			break;
			default:
				System.err.println(log);
		}
	}
	
	@Override
	public void markFinish() {
		if(!this.active) return;
		this.active = false;
		System.out.println("\n--- END REGISTRY ---");
	}

}
