package org.logyume.api;

import org.logyume.LoggerI;
import org.logyume.LoggerLinkerI;

public class LoggerLinker implements LoggerLinkerI {

	@Override
	public LoggerI getLogger(String name) {
		return new Logger(name);
	}

}
