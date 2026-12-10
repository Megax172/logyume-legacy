package org.logyume.core;

import org.logyume.Output;

public class DefaultOut implements Output {
	private boolean active = true;
	
	@Override
	public void append(String log) {
		if(!this.active)
			return;
		System.out.println(log);
	}
	
	@Override
	public void finish() {
		if(!this.active)
			return;
		this.active = false;
		System.out.println("\n--- END REGISTRY ---");
	}

}
