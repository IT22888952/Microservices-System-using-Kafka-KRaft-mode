package com.lab.inventory.consumer;

import com.lab.inventory.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    @KafkaListener(topics="order-topic",groupId="inventory-group")
    public void consume(Order order){

        System.out.println("Inventory Updated for product: " + order.getProduct());

    }

}