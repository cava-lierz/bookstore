package com.reins.bookstore.dto;

import java.sql.Timestamp;
import java.util.List;

import com.reins.bookstore.entity.Order;
import com.reins.bookstore.entity.OrderItem;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderDTO {
    Long id;
    String receiver;
    String address;
    String tel;
    Timestamp createdAt;
    List<OrderItem> items;
    Integer totalPrice;

    public OrderDTO(Order order, Integer totalPrice) {
        this.id = order.getId();
        this.receiver = order.getReceiver();
        this.address = order.getAddress();
        this.tel = order.getTel();
        this.createdAt = order.getCreatedAt();
        this.items = order.getItems();
        this.totalPrice = totalPrice;
    }
}
