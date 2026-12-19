package com.certificatic.ecommerce.infraestructure.persistence;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.certificatic.ecommerce.application.port.DeliveryRepository;
import com.certificatic.ecommerce.domain.Delivery;

@Repository
public class InMemoryDeliveryRepository implements DeliveryRepository{

	private Map<UUID,Delivery> deliveries = new ConcurrentHashMap<>();
	
	public Delivery save(Delivery delivery) {
		deliveries.put(delivery.getId(),delivery);
		return delivery;
	}

	
	public Optional<Delivery> findById(UUID id) {
		return Optional.ofNullable(deliveries.get(id));
	}

}
