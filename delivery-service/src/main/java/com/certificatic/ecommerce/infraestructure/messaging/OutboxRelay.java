package com.certificatic.ecommerce.infraestructure.messaging;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OutboxRelay {
	
	private static final int BATCH_SIZE=50;
	private final OutboxRepository repository;
	private final MessagePublisher publisher;
	private static final Logger log = LoggerFactory.getLogger(OutboxRelay.class);
	
	public OutboxRelay( OutboxRepository repository,MessagePublisher publisher) {
		this.publisher=publisher;
		this.repository=repository;
	}
	
	
	@Scheduled(fixedDelayString = "${out.relay-delay-ms:2000}")
	public void relayPending() {
		for(OutboxMessage message : repository.findPending(BATCH_SIZE)) {
			try {
				publisher.publish(message);
				message.markSent(Instant.now());
				
			}catch(RuntimeException ex) {
				message.registerFailedAttempt();
				log.warn("No se pudo enviar {} intento {}: {}",message.getId(),message.getAttempts(),ex.getMessage());
				
			}
			repository.save(message);
			
		}
		
	}
	
}
