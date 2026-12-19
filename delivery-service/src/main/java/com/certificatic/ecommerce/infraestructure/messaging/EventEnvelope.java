package com.certificatic.ecommerce.infraestructure.messaging;

import java.util.UUID;

public record EventEnvelope(String eventId, String type, String ocurredAt, Object data) {
	
	public record DispatchedData(UUID deliveryId, UUID orderId, String trackingCode,String destinationAddress) {}
	public record CancelledData(UUID deliveryId, UUID orderId, String reason) {}
	
}
