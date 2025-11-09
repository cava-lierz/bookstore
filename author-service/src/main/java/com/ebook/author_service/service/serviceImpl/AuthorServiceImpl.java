package com.ebook.author_service.service.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ebook.author_service.repository.BookInfoRepository;
import com.ebook.author_service.service.AuthorService;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private BookInfoRepository bookInfoRepository;

    @Override
    public String findAuthorByTitle(String title) {
        return bookInfoRepository.findByTitle(title)
                .map(BookInfo -> BookInfo.getAuthor())
                .orElse("未知作者");
    }

}
