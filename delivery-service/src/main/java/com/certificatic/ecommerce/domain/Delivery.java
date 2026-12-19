package com.certificatic.ecommerce.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Delivery {
	
	private UUID id;
	private UUID orderId = null;
	private final String destinationAddress;
	private DeliveryStatus status;
	
	
	private Delivery(UUID id, UUID orderId, String destinationAddress,  DeliveryStatus status)
	{
		
		this.id= Objects.requireNonNull(id, "id es obligatorio");
		this.orderId = Objects.requireNonNull(orderId, "id es obligatorio");
		
		if(destinationAddress==null|| destinationAddress.isBlank()) {
			throw new IllegalArgumentException("La dirección es obligatoria");
		}
		this.destinationAddress =destinationAddress;
		this.status =  Objects.requireNonNull(status, "status es obligatorio");
			
	}

	public void startTransit() {
		ensureStartTransit();
		this.status = DeliveryStatus.EN_TRANSITO;
	}
	
	public void ensureStartTransit() {
		if(status!= DeliveryStatus.PENDIENTE) {
			throw new IllegalStateException("Solo una entrega pendiente puede iniciar el transito");
		}
		
	}
	
	
	public static Delivery create(UUID orderId, String destinatioAddress) {
		return new Delivery(UUID.randomUUID(),orderId,destinatioAddress,DeliveryStatus.PENDIENTE);
		
	}
	
	public void markDelivered() {
		if(status!=DeliveryStatus.EN_TRANSITO) {
			throw new IllegalStateException("Solo una entrega en transito puede marcarse como entregado");
		}
		
		status = DeliveryStatus.ENTREGADA;
	}
	
	public DeliveryCancelled cancel(String reason) {
	
		if(reason ==null || reason.isBlank()) {
			throw new IllegalArgumentException("El motivo es obligatorio");
			
		}
		
		if(status!= DeliveryStatus.PENDIENTE) {
			throw new IllegalStateException("Solo una entrega pendiente (aun no recogida) puede cancelarse");
			
		}
		
		status = DeliveryStatus.CANCELADA;
		return new DeliveryCancelled(id,orderId,reason,Instant.now());
			
			
	}
	
	public void refund() {
		if(!(status==DeliveryStatus.ENTREGADA||status==DeliveryStatus.CANCELADA)) {
			throw new IllegalStateException("No se puede tramitar reembolso");
		}
		
		status = DeliveryStatus.EN_DEVOLUCION;
	}

	
	public DeliveryDispatched dispatch(String trackingCode) {
		if(trackingCode==null||trackingCode.isBlank()) {
			throw new IllegalArgumentException("El codigo de area es obligatorio");
		}
		
		return new DeliveryDispatched(id,orderId,trackingCode,destinationAddress,Instant.now());
	}
	
	

	public UUID getId() {
		return id;
	}

	public UUID getOrderId() {
		return orderId;
	}

	public DeliveryStatus getStatus() {
		return status;
	}

    public String getDestinationAddress() {
		return destinationAddress;
	}	
	
	
	

}
