package com.certificatic.application.port;

import com.certificatic.domain.Notification;

//Puerto de salida: correo,SMS WhatsAPP etc...
public interface NotificationSender {
	
	void send(Notification notification);

}
