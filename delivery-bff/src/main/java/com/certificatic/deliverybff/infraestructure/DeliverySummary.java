package com.certificatic.deliverybff.infraestructure;

import java.util.UUID;

public record DeliverySummary(UUID id, UUID orderId, String destinationAddress, String status) {

}
