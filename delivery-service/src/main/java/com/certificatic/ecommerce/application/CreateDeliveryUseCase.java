package com.certificatic.ecommerce.application;

import java.util.Optional;
import java.util.UUID;

import com.certificatic.ecommerce.application.port.DeliveryRepository;
import com.certificatic.ecommerce.domain.Delivery;

public class CreateDeliveryUseCase {
	
	private final DeliveryRepository repository;
	
	public CreateDeliveryUseCase(DeliveryRepository repository) {
		this.repository=repository;		
	}
	
	
	public Delivery execute(UUID orderId, String destionationAddress) {
		Delivery delivery = Delivery.create(orderId,destionationAddress);
		return repository.save(delivery);
		
	}
	
	public Optional<Delivery> findById(UUID deliveryId){
		
		return repository.findById(deliveryId);
	}

}

