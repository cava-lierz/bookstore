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

    public static BookInfoDTO from(BookInfo bookInfo) {
        BookInfoDTO bi = new BookInfoDTO();
        bi.id = bookInfo.getId();
        bi.title = bookInfo.getTitle();
        bi.author = bookInfo.getAuthor();
        bi.description = bookInfo.getDescription();
        bi.price = bookInfo.getPrice();
        bi.cover = bookInfo.getCover();
        bi.tags = new HashSet<>(bookInfo.getTags());
        return bi;
    }
}
