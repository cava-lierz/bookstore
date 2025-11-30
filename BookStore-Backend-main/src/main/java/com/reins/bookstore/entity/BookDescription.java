package com.reins.bookstore.entity;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;
import lombok.Data;
import lombok.NoArgsConstructor;


@Document(collection = "book_description")
@Data
@NoArgsConstructor
public class BookDescription {
    @Id
    private String id;
    @Field("book_id")
    private Long bookId; 
    private String description;
}
