package com.certificatic.ecommerce.application;

import java.util.UUID;

import com.certificatic.ecommerce.application.port.DeliveryEventPublisher;
import com.certificatic.ecommerce.application.port.DeliveryRepository;
import com.certificatic.ecommerce.domain.Delivery;
import com.certificatic.ecommerce.domain.DeliveryCancelled;

public class CancelDeliveryUseCase {
	
	private final DeliveryRepository repository;
	private final DeliveryEventPublisher eventPublisher;
	
	public CancelDeliveryUseCase(DeliveryRepository repository, DeliveryEventPublisher eventPublisher) {
		this.repository = repository;
		this.eventPublisher = eventPublisher;
		
	}
	
	public Delivery execute(UUID deliveryId, String reason) {
	Delivery delivery = repository.findById(deliveryId).orElseThrow(() -> new DeliveryNotFoundException(deliveryId));
	
	DeliveryCancelled event = delivery.cancel(reason);
	repository.save(delivery);
	eventPublisher.publish(event);
	return delivery;
	
		
	}

}
