package com.reins.bookstore.entity;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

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

    @Transient
    String description;

    Integer price;

    String cover;

    @JsonIgnore
    @ElementCollection(fetch = FetchType.LAZY)
    private Set<String> tags;

    public BookInfo(Long id) {
        this.id = id;
    }
}
