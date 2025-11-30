package com.reins.bookstore.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.reins.bookstore.entity.BookInfo;
import com.reins.bookstore.repository.BookInfoRepository;
import com.reins.bookstore.service.BookInfoService;

@Service
public class BookInfoServiceImpl implements BookInfoService {

    @Autowired
    private BookInfoRepository bookInfoRepository;

    //@Cacheable(value = "bookInfo", key = "#id")
    public BookInfo getBookInfoById(Long id) {
        return bookInfoRepository.findById(id).orElse(null);
    }
}
