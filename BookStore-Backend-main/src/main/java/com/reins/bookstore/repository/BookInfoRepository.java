package com.reins.bookstore.repository;

import com.reins.bookstore.entity.BookInfo;

import io.lettuce.core.dynamic.annotation.Param;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface BookInfoRepository extends JpaRepository<BookInfo, Long> {
    List<BookInfo> findAllByIdIn(List<Long> ids);
    Page<BookInfo> findAllByAuthorLikeOrTitleLike(String author, String title, Pageable pageable);

    @Query("SELECT DISTINCT b " +
       "FROM BookInfo b JOIN b.tags t " +
       "WHERE (b.title LIKE :keyword OR b.author LIKE :keyword) " +
       "AND t IN :tags")
    Page<BookInfo> findByKeywordAndTags(@Param("keyword") String keyword,
                                        @Param("tags") Set<String> tags,
                                        Pageable pageable);
}
