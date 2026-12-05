package com.certificatic.deliverybff.infraestructure;

import java.util.List;

public record WebDeliveryView(String id, String orderId, String destinationAddress, String status, List<String> story) {

}
