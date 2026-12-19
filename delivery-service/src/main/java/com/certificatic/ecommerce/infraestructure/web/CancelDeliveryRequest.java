package com.certificatic.ecommerce.infraestructure.web;

import jakarta.validation.constraints.NotBlank;

public record CancelDeliveryRequest(
	@NotBlank String reason
) {}

