package com.reins.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import com.reins.bookstore.dto.Book;
import com.reins.bookstore.models.PagedItems;
import com.reins.bookstore.service.BookService;

@Controller
public class BookQueryResolver {

    @Autowired
    BookService bookService;

    @QueryMapping
    public PagedItems<Book> searchBooksByGraphQL(
        @Argument String keyword, 
        @Argument String tag, 
        @Argument Integer pageIndex, 
        @Argument Integer pageSize) {
        System.out.println("开始进行GraphQL查询");
        return bookService.searchBooks(keyword, tag, pageIndex, pageSize);
    }
}