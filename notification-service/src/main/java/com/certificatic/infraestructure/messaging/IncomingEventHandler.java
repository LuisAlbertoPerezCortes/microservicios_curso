package com.certificatic.infraestructure.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.certificatic.application.DeliveryDispatchedMessage;
import com.certificatic.application.HandleDeliveryDispatchedUseCase;

import tools.jackson.databind.ObjectMapper;

@Component
public class IncomingEventHandler {

	private static final Logger log =LoggerFactory.getLogger(IncomingEventHandler.class);
	private final ObjectMapper mapper;
	
	private final HandleDeliveryDispatchedUseCase useCase;
	
	public IncomingEventHandler(ObjectMapper mapper,HandleDeliveryDispatchedUseCase useCase) {
		this.mapper=mapper;
		this.useCase=useCase;
		
	}
	
	public void handle(String json) {
		IncomingEvent event = mapper.readValue(json, IncomingEvent.class);
		
		if(event.eventId()==null|| event.type()==null) {
			throw new IllegalArgumentException("Faltan campos");
			
		}
		
		if(!"DeliveryDispatched".equals(event.type())) {
			log.info("Evento ignorado: {}" + event.type());
			return;
			
		}
		
		DispatchedData data = mapper.treeToValue(event.data(), DispatchedData.class);
		boolean processed = useCase.execute(new DeliveryDispatchedMessage(event.eventId(),data.deliveryId(),data.orderId(),data.trackingCode(),data.destinationAddress()));
		if(!processed) {
			log.info("Mensaje duplicado ignorado {}: " + event.eventId());
			
		}
		
		
	}
	
}
