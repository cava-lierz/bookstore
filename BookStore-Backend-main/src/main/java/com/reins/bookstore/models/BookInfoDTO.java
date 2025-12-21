package com.reins.bookstore.models;

import java.util.HashSet;
import java.util.Set;

import com.reins.bookstore.entity.BookInfo;

import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class BookInfoDTO {
    Long id;
    String title;
    String author;
    String description;
    Integer price;
    String cover;
    Set<String> tags;

    public BookInfoDTO(BookInfo bookInfo) {
        this.id = bookInfo.getId();
        this.title = bookInfo.getTitle();
        this.author = bookInfo.getAuthor();
        this.description = bookInfo.getDescription();
        this.price = bookInfo.getPrice();
        this.cover = bookInfo.getCover();
        this.tags = new HashSet<>(bookInfo.getTags());
    }
}
