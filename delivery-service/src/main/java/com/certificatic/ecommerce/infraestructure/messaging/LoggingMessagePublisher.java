package com.certificatic.ecommerce.infraestructure.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!rabbit & !http")
public class LoggingMessagePublisher implements MessagePublisher {
	private static final Logger log = LoggerFactory.getLogger(LoggingMessagePublisher.class);

	@Override
	public void publish(OutboxMessage message) {
		log.info("Mensaje listo para el broker {}", message.getType(), message.getPayload());

	}

}
