package org.logyume.core;

import java.awt.Frame;
import java.awt.TextArea;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import org.logyume.Output;

public class Terminal implements Output {
	private boolean active;
	private final Frame window;
	private final TextArea output;
	
	public Terminal() {		
		this.window = new Frame("Terminal");
		this.window.addWindowListener(new WindowAdapter() {
			
			@Override
			public void windowClosing(WindowEvent e) {
				finish();
				e.getWindow().dispose();
			}
			
		});
		this.window.setLayout(null);
		this.window.setSize(400, 400);
		this.window.setResizable(false);
		
		this.output = new TextArea("Output Terminal\n", 0, 0, TextArea.SCROLLBARS_VERTICAL_ONLY);
		this.output.setSize(370, 330);
		this.output.setLocation(15, 30);
		this.output.setEditable(false);
		
		this.window.add(this.output);
		this.output.setVisible(true);
		this.window.setVisible(true);
		
		this.active = true;
	}
	
	@Override
	public void append(String log) {
		if(!this.active)
			return;
		if(log == null)
			log = "null";
		String line = log.concat("\n");
		this.output.append(line);
	}
	
	@Override
	public void finish() {
		if(!this.active)
			return;
		this.active = false;
		this.output.append("\n--- END REGISTRY ---");
	}
	
}
