package com.certificatic.application;

import java.util.UUID;

public record DeliveryDispatchedMessage(UUID eventId, UUID deliveryId, UUID orderId, 
		String trackingCode, String destionationAddress) {

}
