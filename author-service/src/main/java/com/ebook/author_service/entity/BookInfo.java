package com.ebook.author_service.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class BookInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String title;

    String author;

    @Column(columnDefinition = "TEXT")
    String description;

    Integer price;

    String cover;

    public BookInfo(Long id) {
        this.id = id;
    }
}
