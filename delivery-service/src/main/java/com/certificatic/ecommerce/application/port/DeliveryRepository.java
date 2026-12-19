package com.certificatic.ecommerce.application.port;

import java.util.Optional;
import java.util.UUID;

import com.certificatic.ecommerce.domain.Delivery;

public interface DeliveryRepository {
	
	Delivery save(Delivery delivery);
	Optional<Delivery> findById (UUID id);

}
