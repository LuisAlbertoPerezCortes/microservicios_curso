package com.certificatic.ecommerce.application.port;

import com.certificatic.ecommerce.domain.DeliveryCancelled;
import com.certificatic.ecommerce.domain.DeliveryDispatched;

public interface DeliveryEventPublisher {
	
	void publish(DeliveryCancelled event);
	void publish(DeliveryDispatched event);

}
