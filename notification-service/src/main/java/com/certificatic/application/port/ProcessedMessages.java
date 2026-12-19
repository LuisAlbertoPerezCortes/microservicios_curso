package com.certificatic.application.port;

import java.util.UUID;

//Registro de mensajes ya atendidos
public interface ProcessedMessages {
	
	boolean alreadyProcessed(UUID eventId);
	void markProcessed(UUID eventId);

}
