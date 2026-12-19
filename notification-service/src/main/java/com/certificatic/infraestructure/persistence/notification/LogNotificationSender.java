package com.certificatic.infraestructure.persistence.notification;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.certificatic.application.port.NotificationSender;
import com.certificatic.domain.Notification;

//"Envia" el aviso escribiendolo en el log y guardándolo para poder consultarlo via GET

@Component
public class LogNotificationSender implements NotificationSender{

	private static final Logger log = LoggerFactory.getLogger(LogNotificationSender.class);
	private final List<Notification> sent = new CopyOnWriteArrayList<>();
	
	@Override
	public void send(Notification notification) {
		sent.add(notification);
		log.info("AVISO AL CLIENTE:{} " + notification.text());
		
	}

	public List<Notification> sent(){
		return List.copyOf(sent);
		
	}

}
