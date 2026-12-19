package com.certificatic.application;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.certificatic.application.port.NotificationSender;
import com.certificatic.application.port.ProcessedMessages;

@Configuration
public class NotificationConfiguration {
	
	@Bean
	HandleDeliveryDispatchedUseCase handleDeliveryDispatchedUseCase(ProcessedMessages processedMessages, NotificationSender sender) {
		return new HandleDeliveryDispatchedUseCase(processedMessages,sender);
	}

}
