package com.reins.bookstore.dao;

import com.reins.bookstore.dto.Book;
import com.reins.bookstore.entity.CartItem;
import org.springframework.data.domain.Page;

import java.util.List;

public interface BookDAO {
    Page<Book> searchBooksByKeywordAndTag(String keyword, String tag, Integer pageIndex, Integer pageSize);

    Book getById(Long id);

    void updateSales(List<CartItem> cartItems);

    List<Book> getTop10BestsellingBooks();
}
