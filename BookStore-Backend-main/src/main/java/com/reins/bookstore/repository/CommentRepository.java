package com.reins.bookstore.repository;

import com.reins.bookstore.entity.BookInfo;
import com.reins.bookstore.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    Page<Comment> findAllByBookOrderByCreatedAtDesc(BookInfo book, Pageable pageable);

    Page<Comment> findAllByBookOrderByLikeDesc(BookInfo book, Pageable pageable);
}
