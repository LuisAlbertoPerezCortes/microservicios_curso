package com.certificatic.ecommerce.domain;

import java.time.Instant;
import java.util.UUID;

public record DeliveryDispatched (
		UUID deliveryId,
		UUID orderId,
		String trackingCode,
		String destinationAddress,
		Instant ocurredat
		) {
	
}
