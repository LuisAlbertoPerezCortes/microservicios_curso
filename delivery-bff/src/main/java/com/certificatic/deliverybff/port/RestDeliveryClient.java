package com.certificatic.deliverybff.port;

import java.util.UUID;

import org.springframework.web.client.RestClient;

import com.certificatic.deliverybff.infraestructure.DeliverySummary;

public class RestDeliveryClient implements DeliveryClient {
	
	private final RestClient restClient;
	
	public RestDeliveryClient(RestClient restClient) {
		this.restClient = restClient;
	}

	@Override
	public DeliverySummary findById(UUID id) {
		return restClient.get().uri("/api/deliveries/{id}",id).retrieve().body(DeliverySummary.class);
	}

}
