package com.certificatic.ecommerce.infraestructure.messaging;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;


@Repository
@Profile("!jpa")
public class InMemoryOutboxRepository implements OutboxRepository {
	
	private final Map<UUID, OutboxMessage> messages = new ConcurrentHashMap<>();

	@Override
	public void save(OutboxMessage message) {
		messages.put(message.getId(), message);

	}

	@Override
	public List<OutboxMessage> findPending(int limit) {
		return messages.values().stream()
				.filter(OutboxMessage::isPending)
				.sorted(Comparator.comparing(OutboxMessage::createdAt))
				.limit(limit)
				.toList();
	}

}
