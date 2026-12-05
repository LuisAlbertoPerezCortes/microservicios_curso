package com.certificatic.apigateway.callback;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallBackController {
	
	@RequestMapping("/fallback/deliveries")
	public ProblemDetail deliveriesFallback() {
		return ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE, 
				" El servicio de entregas no esta disponible, intenta mas tarde");
		
	}
	

}
