package com.certificatic.infraestructure.persistence;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.certificatic.application.port.ProcessedMessages;

@Repository
public class InMemoryProcessedMessages implements ProcessedMessages{

	private final Set<UUID> processed = ConcurrentHashMap.newKeySet();
	
	@Override
	public boolean alreadyProcessed(UUID eventId) {
		return processed.contains(eventId);
	}

	@Override
	public void markProcessed(UUID eventId) {
		processed.add(eventId);
		
	}

	
	
	
}
