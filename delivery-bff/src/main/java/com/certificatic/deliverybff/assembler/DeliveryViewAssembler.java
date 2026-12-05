package com.certificatic.deliverybff.assembler;

import java.util.ArrayList;
import java.util.List;

import com.certificatic.deliverybff.infraestructure.DeliverySummary;
import com.certificatic.deliverybff.infraestructure.MobileDeliveryView;
import com.certificatic.deliverybff.infraestructure.WebDeliveryView;

public class DeliveryViewAssembler {
	
	
	private final List<String> FLOW = List.of("PENDIENTE","EN_TRANSITO","ENTREGADA");
	
	public MobileDeliveryView toMobile(DeliverySummary summary) {
		return new MobileDeliveryView(summary.id().toString(), label(summary.status()));
		
	}
	
	public WebDeliveryView toWeb(DeliverySummary summary) {
		return new WebDeliveryView(summary.id().toString(), summary.orderId().toString(),
				summary.destinationAddress(), summary.status(), timeline(summary.status()));
	}
	
	private String label(String status) {
		return switch(status) {
		case "PENDIENTE" -> "Preparando tu envio";
		case "EN_TRANSITO" -> "En camino";
		case "ENTREGADA" -> "Entregada";
		case "CANCELADA" -> "Cancelado";
		case "EN_DEVOLUCION" -> "En devolución";
		default -> "Estado desconocido";
		
		};
	}	
		
		private List<String> timeline(String status){
			List<String> steps = new ArrayList<>();
			int index = FLOW.indexOf(status);
			
			if(index<0) {
				steps.add(label(status));
				return steps;
			}
			
			for (int i=0;i<=index;i++) {
				steps.add(label(FLOW.get(i)));
			}
			
			return steps;
			
		}
		
		
	}


