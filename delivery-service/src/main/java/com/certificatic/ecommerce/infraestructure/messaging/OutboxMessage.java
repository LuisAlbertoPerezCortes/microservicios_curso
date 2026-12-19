package com.certificatic.ecommerce.infraestructure.messaging;

import java.time.Instant;
import java.util.UUID;

public class OutboxMessage {

	private final UUID id;
	private final String type;
	private final String payload;
	private final Instant createdAt;
	private Instant sentAt;
	private int attempts;

	public OutboxMessage(UUID id, String type, String payload, Instant createdAt, Instant sentAt, int attempts) {
		this.id = id;
		this.type = type;
		this.payload = payload;
		this.createdAt = createdAt;
		this.sentAt = sentAt;
		this.attempts = attempts;

	}

	public OutboxMessage(UUID id, String type, String payload, Instant createdAt) {
		this(id, type, payload, createdAt, null, 0);
	}
	
	public void markSent(Instant when) {
		this.sentAt = when;
		this.attempts++;
	}
	
	public void registerFailedAttempt() {
		this.attempts++;
	}
	
	public boolean isPending() {
		return sentAt==null;
		
	}
	

	public UUID getId() {
		return id;
	}

	public String getType() {
		return type;
	}

	public String getPayload() {
		return payload;
	}

	public Instant createdAt() {
		return createdAt;
	}

	public Instant getSentAt() {
		return sentAt;
	}

	public int getAttempts() {
		return attempts;
	}

	

}
