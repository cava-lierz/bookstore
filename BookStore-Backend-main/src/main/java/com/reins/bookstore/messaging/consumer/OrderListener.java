package com.reins.bookstore.messaging.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.reins.bookstore.constants.Messages;
import com.reins.bookstore.models.OrderMessage;
import com.reins.bookstore.service.OrderService;

@Service
public class OrderListener {
    
    @Autowired
    private OrderService orderService;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @KafkaListener(topics = "place_orders", groupId = "1")
    public void placeOrdersListener(OrderMessage orderMessage) {
        Long userId = orderMessage.getUserId();
        System.out.println(Messages.PLACE_ORDER_PROCESSING);
        orderService.placeOrder(userId, orderMessage.getOrderInfo());
        kafkaTemplate.send("orders_succeed", userId.toString(), userId.toString());
    }

    @KafkaListener(topics = "orders_succeed", groupId = "1")
    public void ordersSucceedListener(String userId) {
        System.out.println(Messages.PLACE_ORDER_SUCCEED);
        messagingTemplate.convertAndSendToUser(userId, "/queue/orders", "done");
    }

}
