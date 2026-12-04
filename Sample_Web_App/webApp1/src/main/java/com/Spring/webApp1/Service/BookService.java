package com.Spring.webApp1.Service;

import com.Spring.webApp1.Entity.Book;
import com.Spring.webApp1.Repository.BookRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepo bookRepo;

    public BookService(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    public Iterable<Book> findAllBooks(){
        return bookRepo.findAll();
    }
}
