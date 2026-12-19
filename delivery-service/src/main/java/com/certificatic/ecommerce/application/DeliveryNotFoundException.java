package com.certificatic.ecommerce.application;

import java.util.UUID;

public class DeliveryNotFoundException extends RuntimeException{
	
	public DeliveryNotFoundException(UUID delivery) {
		
		super("Pedido no encontrado: " + delivery);
	}

}
