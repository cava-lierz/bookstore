package com.reins.bookstore.repository;

import com.reins.bookstore.entity.BookInfo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BookInfoRepository extends JpaRepository<BookInfo, Long> {
    List<BookInfo> findAllByIdIn(List<Long> ids);
    Page<BookInfo> findAllByAuthorLikeOrTitleLike(String author, String title, Pageable pageable);
}
