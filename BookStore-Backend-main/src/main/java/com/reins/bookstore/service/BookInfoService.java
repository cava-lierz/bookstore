package com.reins.bookstore.service;

import com.reins.bookstore.models.BookInfoDTO;


public interface BookInfoService {
    public BookInfoDTO getBookInfoById(Long id);
}
