package com.certificatic.ecommerce.application;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.certificatic.ecommerce.application.port.CarrierGateway;
import com.certificatic.ecommerce.application.port.DeliveryEventPublisher;
import com.certificatic.ecommerce.application.port.DeliveryRepository;

@Configuration
public class DeliveryConfiguration {

	@Bean
	CreateDeliveryUseCase createDeliveryUseCase(DeliveryRepository repository) {
		return new CreateDeliveryUseCase(repository);		
	}
	
	@Bean
	CancelDeliveryUseCase cancelDeliveryUseCase(DeliveryRepository repository, DeliveryEventPublisher eventPublisher) {
		return new CancelDeliveryUseCase(repository, eventPublisher);		
	}
	
	@Bean
	DispatchDeliveryUseCase dispatchDeliveryUseCase(DeliveryRepository repository, DeliveryEventPublisher eventPublisher, CarrierGateway carrierGateway) {
		return new DispatchDeliveryUseCase(repository, eventPublisher,carrierGateway);		
	}
	
}
