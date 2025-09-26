package com.reins.bookstore.messaging.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reins.bookstore.models.OrderInfo;
import com.reins.bookstore.models.OrderMessage;

import org.springframework.kafka.core.KafkaTemplate;

@Service
public class OrderProducer {
    
    @Autowired
    private KafkaTemplate<String, OrderMessage> kafkaTemplate;

    public void sendOrder(Long userId, OrderInfo orderInfo) {
        kafkaTemplate.send("place_orders", userId.toString(), new OrderMessage(userId, orderInfo));
    }
}