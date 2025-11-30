package com.reins.bookstore.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.reins.bookstore.entity.BookDescription;

public interface BookDescriptionRepository extends MongoRepository<BookDescription, String> {
    Optional<BookDescription> findByBookId(Long bookId);
}