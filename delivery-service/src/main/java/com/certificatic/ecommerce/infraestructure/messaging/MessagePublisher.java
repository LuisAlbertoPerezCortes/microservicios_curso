package com.certificatic.ecommerce.infraestructure.messaging;

public interface MessagePublisher {
	
	void publish(OutboxMessage message);

}
