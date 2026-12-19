package com.certificatic.infraestructure.messaging;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DispatchedData(UUID deliveryId,UUID orderId, String trackingCode, String destinationAddress) {

}
