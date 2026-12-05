package com.certificatic.ecommerce.domain;

import java.util.UUID;
import java.time.Instant;

public record DeliveryCancelled(
	
	UUID deliveryId,
	UUID orderId,
	String reason,
	Instant ocurredAt

) {}
