package com.lab.billing.consumer;

import com.lab.billing.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BillingConsumer {

    @KafkaListener(topics="order-topic",groupId="billing-group")
    public void consume(Order order){

        System.out.println("Invoice Generated for Order: " + order.getOrderId());

    }

}