package com.lab.orderservice.controller;

import com.lab.orderservice.model.Order;
import com.lab.orderservice.producer.OrderProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String createOrder(@RequestBody Order order) {

        producer.sendOrder(order);

        return "Order Created";
    }
}