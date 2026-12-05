package com.certificatic.ecommerce.application;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.certificatic.ecommerce.application.port.CarrierGateway;
import com.certificatic.ecommerce.application.port.SimulatedCarrerGateway;

@Configuration
public class CarrierConfiguration {
	
	@Bean
	CarrierGateway carrierGateway(@Value("${carrier.simulate-failure:false}") boolean simulateFailure) {
		return new SimulatedCarrerGateway(simulateFailure);
	}

}
