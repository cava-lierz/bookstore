package com.reins.bookstore.dto;

import com.reins.bookstore.entity.BookInfo;
import com.reins.bookstore.entity.BookSales;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Book {
    Long id;
    String title;
    String author;
    String description;
    Integer price;
    String cover;
    Integer sales;

    public Book(BookInfo bookInfo, BookSales bookSales) {
        this.id = bookInfo.getId();
        this.title = bookInfo.getTitle();
        this.author = bookInfo.getAuthor();
        this.description = bookInfo.getDescription();
        this.price = bookInfo.getPrice();
        this.cover = bookInfo.getCover();
        this.sales = bookSales != null ? bookSales.getSales() : 0;
    }
}
