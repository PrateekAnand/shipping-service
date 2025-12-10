package com.javaexpress.controller;

import java.lang.System.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dto.ShippingRequestDTO;
import com.javaexpress.dto.ShippingResponseDTO;
import com.javaexpress.service.IShippingService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/shipping")
@Slf4j
public class ShippingController {

	@Autowired
	private IShippingService shippingService;

	@PostMapping
	public ShippingResponseDTO shipOrder(@RequestBody ShippingRequestDTO request) {
		log.info("ShippingController :: shipOrder for {}", request.getOrderId());
		return shippingService.shipOrder(request);
	}
}
