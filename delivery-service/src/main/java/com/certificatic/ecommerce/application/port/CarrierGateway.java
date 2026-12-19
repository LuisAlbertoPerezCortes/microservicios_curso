package com.certificatic.ecommerce.application.port;

import java.util.UUID;

public interface CarrierGateway {
	String requestPickUp(UUID deliveryId, String destinationAddress);
	void cancelPickUp(String trackingCode);

}
