package com.example.order.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.order.entity.Order;
import com.example.order.repo.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    @Autowired
    private OrderProducer producer;

    public Order createOrder(Order order) {
        Order saved = repo.save(order);
        OrderEvent event = new OrderEvent(
        	    saved.getId(),
        	    saved.getUserId(),
        	    saved.getProductId(),
        	    saved.getQuantity()
        	);
        	producer.sendOrderEvent(event);
        	
        return saved;
    }
    

    public List<Order> getAllOrders() {
        return repo.findAll();
    }
}