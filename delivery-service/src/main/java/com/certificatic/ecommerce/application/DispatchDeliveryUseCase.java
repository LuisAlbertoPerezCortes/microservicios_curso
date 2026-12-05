package com.certificatic.ecommerce.application;

import java.util.UUID;

import com.certificatic.ecommerce.application.port.CarrierGateway;
import com.certificatic.ecommerce.application.port.DeliveryEventPublisher;
import com.certificatic.ecommerce.application.port.DeliveryRepository;
import com.certificatic.ecommerce.domain.Delivery;
import com.certificatic.ecommerce.domain.DeliveryDispatched;

public class DispatchDeliveryUseCase {
	
	private final DeliveryRepository repository;
	private final DeliveryEventPublisher eventPublisher;
	private final CarrierGateway carrierGateway;
	
	
	public DispatchDeliveryUseCase(DeliveryRepository repository, DeliveryEventPublisher eventPublisher, CarrierGateway carrierGateway) {
		this.repository=repository;
		this.eventPublisher=eventPublisher;
		this.carrierGateway = carrierGateway;
		
		
	}
	
	public Delivery execute (UUID deliveryId) {
		Delivery delivery = repository.findById(deliveryId).orElseThrow(() -> new DeliveryNotFoundException(deliveryId));
		
		delivery.ensureStartTransit();
		String trackingCode =carrierGateway.requestPickUp(delivery.getId(), delivery.getDestinationAddress());
		
		DeliveryDispatched event = delivery.dispatch(trackingCode);
		delivery.startTransit();
		repository.save(delivery);
		eventPublisher.publish(event);
		
		return delivery;
		
		
		
	}
	

}
