package com.certificatic.infraestructure.messaging;

public class InvalidMessageException  extends RuntimeException{
	
	public InvalidMessageException(String message, Throwable cause) {
		super(message,cause);
	}

}
