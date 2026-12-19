package com.certificatic.ecommerce.infraestructure.web;

import java.awt.DisplayMode;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.certificatic.ecommerce.application.CancelDeliveryUseCase;
import com.certificatic.ecommerce.application.CreateDeliveryUseCase;
import com.certificatic.ecommerce.application.DeliveryNotFoundException;
import com.certificatic.ecommerce.application.DispatchDeliveryUseCase;
import com.certificatic.ecommerce.domain.Delivery;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {
	
	private final CreateDeliveryUseCase createUseCase;
	private final CancelDeliveryUseCase cancelUseCase;
	private final DispatchDeliveryUseCase dispatchUseCase;
	
	public DeliveryController(CreateDeliveryUseCase createUseCase, CancelDeliveryUseCase cancelUseCase,
			DispatchDeliveryUseCase dispatchUseCase) {
		
		this.createUseCase = createUseCase;
		this.cancelUseCase = cancelUseCase;
		this.dispatchUseCase = dispatchUseCase;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public DeliveryResponse createDelivery(@Valid @RequestBody DeliveryRequest request) {
		Delivery delivery = createUseCase.execute(request.orderId(), request.destinationAddress());
		return DeliveryResponse.from(delivery);
		
	}
	
	@GetMapping("/{id}")
	public DeliveryResponse getDelivery(@PathVariable UUID id) {
		Delivery delivery = createUseCase.findById(id).orElseThrow(
				()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Entrega no encontrada")
				);
		return DeliveryResponse.from(delivery);
				
		
	}
	
	@PostMapping("/{id}/cancellation")
	public DeliveryResponse cancelDelivery(@PathVariable UUID id,@Valid @RequestBody CancelDeliveryRequest request) {
		try {return DeliveryResponse.from(cancelUseCase.execute(id, request.reason()));
		}catch(DeliveryNotFoundException e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
		}
		catch(IllegalStateException e) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, e.getMessage());
		}
		
	}
	
	@PostMapping("/{id}/dispatch")
	public DeliveryResponse dispatchDelivery(@PathVariable UUID id) {
		return DeliveryResponse.from(dispatchUseCase.execute(id));
		
	}
	

}
