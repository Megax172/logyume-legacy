package org.logyume.core;

public sealed interface Output permits StdOut, Terminal
{
	
	static StdOut retrieveStdOut() {
		return StdOut.getInstance();
	}
	
	static Terminal retrieveTerminal() {
		return Terminal.getInstance();
	}
	
	void appendLog(Level level, String log);
	
	void markFinish();
	
}
