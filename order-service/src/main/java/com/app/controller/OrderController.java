package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.OrderRequest;
import com.app.service.OrderService;

@RestController
@RequestMapping("/api/order/")
public class OrderController {
	
	@Autowired
	OrderService orderService;

	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public String placeOrder(@RequestBody OrderRequest orderRequest) {
		System.out.println("orderRequest:"+orderRequest);
		orderService.placeOrder(orderRequest);
		return "order placed successfully";
	}
	@GetMapping
	@ResponseStatus(code = HttpStatus.OK)
	public String getAllOrders() {
		orderService.getAllOrders();
		return "order placed successfully";
	}
}
