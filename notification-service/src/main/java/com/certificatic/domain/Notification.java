package com.certificatic.domain;

import java.time.Instant;
import java.util.UUID;

public record Notification(UUID eventId, UUID deliveryId, String text, Instant sentAt) {

}
