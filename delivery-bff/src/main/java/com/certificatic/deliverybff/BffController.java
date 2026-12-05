package com.certificatic.deliverybff;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certificatic.deliverybff.assembler.DeliveryViewAssembler;
import com.certificatic.deliverybff.infraestructure.MobileDeliveryView;
import com.certificatic.deliverybff.infraestructure.WebDeliveryView;
import com.certificatic.deliverybff.port.DeliveryClient;

@RestController
@RequestMapping("/bff")
public class BffController {
	
	private final DeliveryClient client;
	private final DeliveryViewAssembler assembler = new DeliveryViewAssembler();
	
	public BffController(DeliveryClient client) {
		this.client=client;
		
	}
	
	@GetMapping("/mobile/deliveries/{id}")
	public MobileDeliveryView mobile(@PathVariable UUID id) {
		return assembler.toMobile(client.findById(id));
		
	}
	
	@GetMapping("/web/deliveries/{id}")
	public WebDeliveryView web(@PathVariable UUID id) {
		return assembler.toWeb(client.findById(id));
		
	}
	

}
