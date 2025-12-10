package com.javaexpress.service;

import java.time.LocalDateTime;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.OrderResponseDTO;
import com.javaexpress.dto.ShippingRequestDTO;
import com.javaexpress.dto.ShippingResponseDTO;
import com.javaexpress.exceptions.ResourceNotFoundException;
import com.javaexpress.feignclients.OrderFeignClient;
import com.javaexpress.models.ShippingInfo;
import com.javaexpress.repository.ShippingRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ShippingServiceImpl implements IShippingService{

	@Autowired
	private ShippingRepository shippingRepository;
	
	@Autowired
	private OrderFeignClient orderFeignClient;
	
	@Override
	public ShippingResponseDTO shipOrder(ShippingRequestDTO request) {
		log.info("ShippingServiceImpl :: shipOrder for {}", request.getOrderId());
		
		// TODO : Assingment for order communcation
		OrderResponseDTO order=orderFeignClient.getOrder(request.getOrderId());
		
		ShippingInfo shippingInfo = new ShippingInfo();
		BeanUtils.copyProperties(request, shippingInfo);
		shippingInfo.setStatus("SHIPPED");
		shippingInfo.setShippedAt(LocalDateTime.now());
		
		ShippingInfo dbShipping = shippingRepository.save(shippingInfo);
		
		// TODO: update the order status to SHIPPED
		orderFeignClient.updateOrderStatus(shippingInfo.getOrderId(), shippingInfo.getStatus());
		
		return mapToDto(dbShipping);
	}

	private ShippingResponseDTO mapToDto(ShippingInfo dbShipping) {
		log.info("ShippingResponseDTO returning API Response");
		ShippingResponseDTO response = new ShippingResponseDTO();
		BeanUtils.copyProperties(dbShipping, response);
		response.setShippedAt(response.getShippedAt());
		return response;
	}

	@Override
	public void updateShippingStatus(Long orderId, String status) {
		log.info("ShippingServiceImpl :: updateShippingStatus for {} {}", orderId, status);
		
		ShippingInfo shippingInfo = shippingRepository.findByOrderId(orderId);
		if(shippingInfo == null) {
			throw new RuntimeException("Order Not Found");
		}
		
		shippingInfo.setStatus(status);
		shippingInfo.setDeliveryDate("DELIVERED".equals(status) ? LocalDateTime.now(): null);
		
		shippingRepository.save(shippingInfo);
		
		if("DELIVERED".equals(status)) {
			// update the order status to SHIPPED to DELIVERED
			orderFeignClient.updateOrderStatus(orderId, "DELIVERED");
		}
	}

	
	
}
