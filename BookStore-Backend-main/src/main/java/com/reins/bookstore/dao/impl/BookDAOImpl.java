package com.reins.bookstore.dao.impl;

import com.reins.bookstore.dao.BookDAO;
import com.reins.bookstore.dto.Book;
import com.reins.bookstore.entity.BookInfo;
import com.reins.bookstore.entity.BookSales;
import com.reins.bookstore.entity.CartItem;
import com.reins.bookstore.entity.Tag;
import com.reins.bookstore.models.BookInfoDTO;
import com.reins.bookstore.repository.BookDescriptionRepository;
import com.reins.bookstore.repository.BookInfoRepository;
import com.reins.bookstore.repository.BookSalesRepository;
import com.reins.bookstore.repository.TagRepository;
import com.reins.bookstore.service.BookInfoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;


@Component
public class BookDAOImpl implements BookDAO {
    
    @Autowired
    BookInfoRepository bookInfoRepository;

    @Autowired
    BookDescriptionRepository bookDescriptionRepository;

    @Autowired
    BookSalesRepository bookSalesRepository;

    @Autowired
    BookInfoService bookInfoService;

    @Autowired
    TagRepository tagRepository;


    @Override
    public Page<Book> searchBooksByKeywordAndTag(String keyword, String tag, Integer pageIndex, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageIndex, pageSize);
        String wrapped = "%" + keyword + "%";

        Page<BookInfo> bookInfosPage;
        if (tag == null || tag.isEmpty()) {
            bookInfosPage = bookInfoRepository.findAllByAuthorLikeOrTitleLike(wrapped, wrapped, pageable);
        } else {
            Set<String> tags = tagRepository.findRelatedTagsInOneHops(tag);
            bookInfosPage = bookInfoRepository.findByKeywordAndTags(wrapped, tags, pageable);
        }
        List<Long> bookIds = bookInfosPage.getContent().stream()
                                     .map(BookInfo::getId)
                                     .collect(Collectors.toList());
        List<BookSales> salesList = bookSalesRepository.findAllByIdIn(bookIds);
        return assemblePageBooks(bookInfosPage, salesList, pageable);
    }

    private Page<Book> assemblePageBooks(
        Page<BookInfo> bookInfosPage, 
        List<BookSales> salesList, 
        Pageable pageable) 
    {
        Map<Long, BookSales> salesMap = salesList.stream()
            .collect(Collectors.toMap(BookSales::getId, sales -> sales));

        List<Book> detailsList = bookInfosPage.getContent().stream()
            .map(info -> {
                BookSales sales = salesMap.get(info.getId());
                return new Book(info, sales);
            })
            .collect(Collectors.toList());

        return new PageImpl<>(detailsList, pageable, bookInfosPage.getTotalElements());
    }

    @Override
    public Book getById(Long id) {
        BookInfoDTO bookInfo = bookInfoService.getBookInfoById(id);
        if (bookInfo == null) {
            return null;
        }
        bookDescriptionRepository.findByBookId(id)
                .ifPresentOrElse(desc -> bookInfo.setDescription(desc.getDescription()),
                                () -> {System.out.println("简介未查询到");});
        BookSales bookSales = bookSalesRepository.findById(id).orElse(null);
        return new Book(bookInfo, bookSales);
    }

    @Override
    @Transactional
    public void updateSales(List<CartItem> cartItems) {
        for (CartItem cartItem : cartItems) {
            Long bookId = cartItem.getBook().getId(); // 假设 BookInfo 已经设置了 ID
            Integer number = cartItem.getNumber();
            if (bookId == null || number == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }
            bookSalesRepository.incrementSalesByBookId(bookId, number);
        }
        bookSalesRepository.flush();
    }



    @Override
    public List<Book> getTop10BestsellingBooks() {
        List<BookSales> salesList = bookSalesRepository.findTop10ByOrderBySalesDesc();
        
        List<Long> bookIds = salesList.stream()
            .map(BookSales::getId)
            .collect(Collectors.toList());

        List<BookInfo> infoList = bookInfoRepository.findAllByIdIn(bookIds); 
        
        Map<Long, BookInfo> infoMap = infoList.stream()
            .collect(Collectors.toMap(BookInfo::getId, bookInfo -> bookInfo));

        return salesList.stream().map(bookSales -> {
            BookInfo bookInfo = infoMap.get(bookSales.getId());
            return new Book(bookInfo, bookSales);
        }).collect(Collectors.toList());
    }
}
