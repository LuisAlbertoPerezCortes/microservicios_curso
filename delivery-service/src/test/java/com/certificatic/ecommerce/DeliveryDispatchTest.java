package com.certificatic.ecommerce;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import com.certificatic.ecommerce.domain.Delivery;
import com.certificatic.ecommerce.domain.DeliveryDispatched;
import com.certificatic.ecommerce.domain.DeliveryStatus;

public class DeliveryDispatchTest {
	
	private Delivery pending() {
		return Delivery.create(UUID.randomUUID(), "Avenida Reforma");
		
	}
	
	@Test
	void dispatchMovestoTransit() {
		Delivery delivery = pending();
		DeliveryDispatched event = delivery.dispatch("DHL2026-ERICK");
		
		assertEquals(DeliveryStatus.EN_TRANSITO, delivery.getStatus());
		assertEquals(delivery.getId(), event.deliveryId());
		assertEquals("DHL2026-ERICK", event.trackingCode());
			
	}
	
	
	@Test
	void dispatchRequiresTrackingCode(){
		assertThrows(IllegalArgumentException.class, ()-> pending().dispatch(" "));
	}
	
	@Test
	void aDeliveryCannotBeDispatchedTwice() {
		Delivery delivery = pending();
		delivery.dispatch("DHL2026-ERICK");
		assertThrows(IllegalStateException.class, ()->delivery.dispatch("DHL2026-ERICK"));
				
		
	}
	

}
