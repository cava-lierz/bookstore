package com.reins.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.reins.bookstore.entity.BookSales;

import java.util.List;

public interface BookSalesRepository extends JpaRepository<BookSales, Long> {
    List<BookSales> findAllByIdIn(List<Long> ids);

    @Modifying
    @Query("UPDATE BookSales bs SET bs.sales = bs.sales + :number WHERE bs.id = :bookId")
    void incrementSalesByBookId(@Param("bookId") Long bookId, @Param("number") Integer number);

    List<BookSales> findTop10ByOrderBySalesDesc();
}