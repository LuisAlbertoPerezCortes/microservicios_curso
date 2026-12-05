package com.certificatic.ecommerce.infraestructure.web;

import java.util.UUID;

import com.certificatic.ecommerce.domain.Delivery;
import com.certificatic.ecommerce.domain.DeliveryStatus;

public record DeliveryResponse (
		UUID id,
		UUID orderId,
		String destinationAddress,
		DeliveryStatus status

) {
	public static DeliveryResponse from(Delivery delivery) {
		return new DeliveryResponse(
				delivery.getId(),
				delivery.getOrderId(),
				delivery.getDestinationAddress(),
				delivery.getStatus()
				);
		
	}
		
}





