package com.certificatic.application;

import java.time.Instant;

import com.certificatic.application.port.NotificationSender;
import com.certificatic.application.port.ProcessedMessages;
import com.certificatic.domain.Notification;

public class HandleDeliveryDispatchedUseCase {
	
	private final ProcessedMessages processedMessages;
	private final NotificationSender sender;
	
	
	public HandleDeliveryDispatchedUseCase(ProcessedMessages processedMessages,NotificationSender sender) {
		this.processedMessages=processedMessages;
		this.sender=sender;
		
	}
	
	public boolean execute(DeliveryDispatchedMessage message) {
		if(processedMessages.alreadyProcessed(message.eventId())) {
			return false;
		}
		
		String text= "Tu pedido " + message.orderId() + " va en camino. Rastreo: " + message.trackingCode()+
				" . Destino:" + message.destionationAddress();
		
		sender.send(new Notification(message.eventId(),message.deliveryId(),text,Instant.now()));
		
		processedMessages.markProcessed(message.eventId());
		return true;
		
	}
}
