package com.ebook.order_price_service;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderItemForCalc {
    private Integer price;
    private Integer quantity;
}
