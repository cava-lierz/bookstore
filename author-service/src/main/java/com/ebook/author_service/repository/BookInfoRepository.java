package com.ebook.author_service.repository;

import com.ebook.author_service.entity.BookInfo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


public interface BookInfoRepository extends JpaRepository<BookInfo, Long> {
    Optional<BookInfo> findByTitle(String title); 
}
