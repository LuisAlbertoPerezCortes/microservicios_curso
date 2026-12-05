package com.certificatic.deliverybff.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import com.certificatic.deliverybff.port.DeliveryClient;
import com.certificatic.deliverybff.port.RestDeliveryClient;

@Configuration
public class BffConfiguration {
	
	
	@Bean
	DeliveryClient deliveryClient(@Value("${delivery-service.url:http://localhost:8080}") String baseUrl){
			
			return new RestDeliveryClient(RestClient.builder().baseUrl(baseUrl).build());
	}

}
