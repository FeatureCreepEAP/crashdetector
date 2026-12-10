package com.asbestosstar.crashdetector;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;

import org.junit.jupiter.api.Test;

class PruebaSandboxModrinth {

	@Test
	void reconoceElAgenteDelSandboxDeModrinth() {
		assertTrue(MonitorDePID.estaEnSandboxDeModrinth(Collections.singletonList(
				"-javaagent:/launcher/ModrinthSandboxAgent-abc123.jar")));
		assertFalse(MonitorDePID.estaEnSandboxDeModrinth(Collections.singletonList(
				"-javaagent:/launcher/other-agent.jar")));
		assertFalse(MonitorDePID.estaEnSandboxDeModrinth(Collections.singletonList("-Dexample=value")));
	}
}