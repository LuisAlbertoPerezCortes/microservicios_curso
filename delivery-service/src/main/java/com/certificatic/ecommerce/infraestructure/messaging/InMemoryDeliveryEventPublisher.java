package com.certificatic.ecommerce.infraestructure.messaging;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.certificatic.ecommerce.application.port.DeliveryEventPublisher;
import com.certificatic.ecommerce.domain.DeliveryCancelled;
import com.certificatic.ecommerce.domain.DeliveryDispatched;

@Component
public class InMemoryDeliveryEventPublisher implements DeliveryEventPublisher {
	private static final Logger log = LoggerFactory.getLogger(InMemoryDeliveryEventPublisher.class);
	
	private final List<Object> published = new CopyOnWriteArrayList<>();

	@Override
	public void publish(DeliveryCancelled event) {
		

	}

	@Override
	public void publish(DeliveryDispatched event) {
		published.add(event);
		log.info("Evento dispatch publicado: {}");
		
			
	}

}
