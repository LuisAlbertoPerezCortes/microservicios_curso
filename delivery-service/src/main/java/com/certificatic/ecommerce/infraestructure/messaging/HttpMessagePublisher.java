package com.certificatic.ecommerce.infraestructure.messaging;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;


@Component
@Profile("http")
public class HttpMessagePublisher implements MessagePublisher {

	private final RestClient restClient;
	private final String baseUrl;

	public HttpMessagePublisher(ObjectProvider<RestClient.Builder> builder,
			@Value("${notification-service.url:http://localhost:8083}") String baseUrl) {
		this.restClient = builder.getIfAvailable(RestClient::builder).build();
		this.baseUrl = baseUrl;
	}

	@Override
	public void publish(OutboxMessage message) {
		restClient.post().uri(baseUrl + "/internal/events").contentType(MediaType.APPLICATION_JSON)
				.body(message.getPayload()).retrieve().toBodilessEntity();
	}
}