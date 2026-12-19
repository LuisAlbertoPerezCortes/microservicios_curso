package com.certificatic.infraestructure.messaging;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import tools.jackson.databind.JsonNode;

@JsonIgnoreProperties(ignoreUnknown = true)
public record IncomingEvent(UUID eventId, String type, String occurredAt, JsonNode data) {

}
