package com.javaexpress.service;

import com.javaexpress.dto.ShippingRequestDTO;
import com.javaexpress.dto.ShippingResponseDTO;

public interface IShippingService {

	ShippingResponseDTO shipOrder(ShippingRequestDTO request);
	
	void updateShippingStatus(Long orderId,String status);
}
