package com.certificatic.infraestructure.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.certificatic.domain.Notification;
import com.certificatic.infraestructure.messaging.IncomingEventHandler;
import com.certificatic.infraestructure.persistence.notification.LogNotificationSender;

@RestController
public class NotificationController {
	
	private final IncomingEventHandler handler;
	private final LogNotificationSender sender;
	
	public NotificationController(IncomingEventHandler handler, LogNotificationSender sender) {
		this.handler=handler;
		this.sender=sender;
		
	}
	
	@PostMapping("/internal/events")
	@ResponseStatus(HttpStatus.ACCEPTED)
	public void receive(@RequestBody String json) {
		handler.handle(json);
		
	}
	
	@GetMapping("/api/notifications")
	public List<Notification> list(){
		
		return sender.sent();
	}
	
	
	
	

}
