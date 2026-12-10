package org.logyume.core;

import java.awt.Frame;
import java.awt.TextArea;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public final class Terminal implements Output {
	private static final Terminal COMMON = new Terminal();
	private static final String INFO = "LogYume Terminal\n--- BEGIN REGISTRY ---\n";
	
	private boolean active;
	private final Frame window;
	private final TextArea output;
	
	static Terminal getInstance() {
		return COMMON; // Avoid making a terminal for every logger
	}
	
	private Terminal() {		
		this.window = new Frame("Terminal");
		this.window.addWindowListener(new Adapter());
		this.window.setLayout(null);
		this.window.setSize(400, 400);
		this.window.setResizable(false);
		
		this.output = new TextArea(INFO, 0, 0, TextArea.SCROLLBARS_VERTICAL_ONLY);
		this.output.setSize(370, 330);
		this.output.setLocation(15, 30);
		this.output.setEditable(false);
		
		this.window.add(this.output);
		this.output.setVisible(true);
		this.window.setVisible(true);
		
		this.active = true;
	}
	
	@Override
	public void appendLog(Level unused, String log) {
		if(!this.active) return;
		if(log == null) log = "null";
		String line = "\n".concat(log);
		this.output.append(line);
	}
	
	@Override
	public void markFinish() {
		if(!this.active) return;
		this.active = false;
		this.output.append("\n\n--- END REGISTRY ---");
	}
	
	private class Adapter implements WindowListener {

		@Override
		public void windowOpened(WindowEvent e) {}

		@Override
		public void windowClosing(WindowEvent e) {
			e.getWindow().dispose();
		}

		@Override
		public void windowClosed(WindowEvent e) {}

		@Override
		public void windowIconified(WindowEvent e) {}

		@Override
		public void windowDeiconified(WindowEvent e) {}

		@Override
		public void windowActivated(WindowEvent e) {}

		@Override
		public void windowDeactivated(WindowEvent e) {}
		
	}
	
}
