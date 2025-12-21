package com.reins.bookstore.dto;

import java.util.Set;

import com.reins.bookstore.entity.BookInfo;
import com.reins.bookstore.entity.BookSales;
import com.reins.bookstore.models.BookInfoDTO;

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
    Set<String> tags;
    Integer sales;

    public Book(BookInfoDTO bookInfo, BookSales bookSales) {
        this.id = bookInfo.getId();
        this.title = bookInfo.getTitle();
        this.author = bookInfo.getAuthor();
        this.description = bookInfo.getDescription();
        this.price = bookInfo.getPrice();
        this.cover = bookInfo.getCover();
        this.tags = bookInfo.getTags();
        this.sales = bookSales != null ? bookSales.getSales() : 0;
    }

    public Book(BookInfo bookInfo, BookSales bookSales) {
        this.id = bookInfo.getId();
        this.title = bookInfo.getTitle();
        this.author = bookInfo.getAuthor();
        this.description = bookInfo.getDescription();
        this.price = bookInfo.getPrice();
        this.cover = bookInfo.getCover();
        this.tags = bookInfo.getTags();
        this.sales = bookSales != null ? bookSales.getSales() : 0;
    }
}
