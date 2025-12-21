package com.reins.bookstore.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.reins.bookstore.models.BookInfoDTO;
import com.reins.bookstore.repository.BookInfoRepository;
import com.reins.bookstore.service.BookInfoService;

@Service
public class BookInfoServiceImpl implements BookInfoService {

    @Autowired
    private BookInfoRepository bookInfoRepository;

    @Cacheable(value = "bookInfo", key = "#id")
    public BookInfoDTO getBookInfoById(Long id) {
        return BookInfoDTO.from(bookInfoRepository.findById(id).orElse(null));
    }
}
