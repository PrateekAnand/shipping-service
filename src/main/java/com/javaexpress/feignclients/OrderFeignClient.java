package com.javaexpress.feignclients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import com.javaexpress.dto.OrderResponseDTO;

@FeignClient(name="order-service", path = "/api/orders")
public interface OrderFeignClient {
	
	@PutMapping("/{orderId}/status/{status}")
	public void updateOrderStatus(@PathVariable Long orderId, @PathVariable String status);
	
	@GetMapping("/{orderId}")
	public OrderResponseDTO getOrder(@PathVariable Long orderId);
}
