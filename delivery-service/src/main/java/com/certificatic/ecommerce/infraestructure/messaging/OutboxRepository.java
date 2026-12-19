package com.certificatic.ecommerce.infraestructure.messaging;

import java.util.List;

public interface OutboxRepository {
	
	void save (OutboxMessage message);
	
	List<OutboxMessage> findPending(int limit);

}
