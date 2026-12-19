package com.certificatic.ecommerce.application.port;

import java.util.UUID;

public class SimulatedCarrerGateway implements CarrierGateway {

	private final boolean simulateFailure;
	
	public SimulatedCarrerGateway(boolean simulateFailure) {
		
		this.simulateFailure = simulateFailure;
	}
	
	@Override
	public String requestPickUp(UUID deliveryId, String destinationAddress) {
		if(simulateFailure) {
			throw new IllegalStateException("La paqueteria no respondió");
					
		}
		return "TRK-"+ deliveryId.toString().substring(0,8).toUpperCase();
	}

	@Override
	public void cancelPickUp(String trackingCode) {
		

	}

}
