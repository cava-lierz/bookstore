package com.ebook.order_price_service;

import java.util.List;
import java.util.function.Function;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OrderPriceServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderPriceServiceApplication.class, args);
	}

	@Bean
	public Function<List<OrderItemForCalc>, Integer> calculate() {
    	return items -> items.stream()
                         .mapToInt(item -> item.getPrice() * item.getQuantity())
                         .sum();
	}

}
