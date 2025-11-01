package com.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dto.OrderLineItemsDto;
import com.app.dto.OrderRequest;
import com.app.model.Order;
import com.app.model.OrderLineItems;
import com.app.repository.OrderRepository;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;
	public void placeOrder(OrderRequest orderRequest) {
		Order order=buildOrderObject(orderRequest);
		System.out.println("--order:"+order);
		orderRepository.save(order);
		
	}
	private Order buildOrderObject(OrderRequest orderRequest) {
		Order order=new Order();
		order.setOrderNumber(UUID.randomUUID().toString());
		List<OrderLineItemsDto> orderLineItemsDtoList = orderRequest.getOrderLineItemsDto();
		List<OrderLineItems> list=new ArrayList<>();
		for(OrderLineItemsDto each:orderLineItemsDtoList) {
			OrderLineItems obj=new OrderLineItems();
			obj.setPrice(each.getPrice());
			obj.setQuantity(each.getQuantity());
			obj.setSkuCode(each.getSkuCode());
			list.add(obj);
		}
		order.setOrderLineItems(list);
		return order;
	}
	public void getAllOrders() {
		List<Order> orders = orderRepository.findAll();
		
	}

}
