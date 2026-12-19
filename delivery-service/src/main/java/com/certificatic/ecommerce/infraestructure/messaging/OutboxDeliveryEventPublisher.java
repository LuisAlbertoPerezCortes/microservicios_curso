package com.certificatic.ecommerce.infraestructure.messaging;

import java.time.Instant;
import java.util.UUID;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.certificatic.ecommerce.application.port.DeliveryEventPublisher;
import com.certificatic.ecommerce.domain.DeliveryCancelled;
import com.certificatic.ecommerce.domain.DeliveryDispatched;

import tools.jackson.databind.ObjectMapper;

@Component
@Primary
public class OutboxDeliveryEventPublisher implements DeliveryEventPublisher{
	
	private final OutboxRepository outbox;
	private final ObjectMapper mapper;
	
	public OutboxDeliveryEventPublisher(OutboxRepository outbox,ObjectMapper mapper) {
		this.mapper = mapper;
		this.outbox = outbox;
	}

	@Override
	public void publish(DeliveryCancelled event) {
		store("DeliveryCancelled",event.ocurredAt(), new EventEnvelope.CancelledData(event.deliveryId(),
				event.orderId(), event.reason()));
		
	}

	@Override
	public void publish(DeliveryDispatched event) {
		store("DeliveryDispatched",event.ocurredat(), new EventEnvelope.DispatchedData(event.deliveryId(),
				event.orderId(), event.trackingCode(),event.destinationAddress()));
		
	}
	
	
	private void store(String type, Instant ocurredAt, Object data) {
		UUID eventId = UUID.randomUUID();
		String payload = toJson(new EventEnvelope(eventId.toString(), type, ocurredAt.toString(), data));
		outbox.save(new OutboxMessage(eventId, type, payload, Instant.now()));
		
	}
	
	private String toJson(EventEnvelope envelope) {
		return mapper.writeValueAsString(envelope);
		
		
	}

}
