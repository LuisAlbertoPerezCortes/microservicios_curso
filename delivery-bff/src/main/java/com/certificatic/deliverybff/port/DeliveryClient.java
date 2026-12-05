package com.certificatic.deliverybff.port;

import java.util.UUID;

import com.certificatic.deliverybff.infraestructure.DeliverySummary;

public interface DeliveryClient {
	
	DeliverySummary findById(UUID id);

}
