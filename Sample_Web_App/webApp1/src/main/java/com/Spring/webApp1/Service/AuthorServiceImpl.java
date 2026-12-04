package com.Spring.webApp1.Service;

import com.Spring.webApp1.Entity.Author;
import com.Spring.webApp1.Repository.AuthorRepo;
import com.Spring.webApp1.Repository.BookRepo;
import org.springframework.stereotype.Service;

@Service("authImpl")
public class AuthorServiceImpl implements AuthorService{

    private final AuthorRepo authorRepo;

    public AuthorServiceImpl(AuthorRepo authorRepo) {
        this.authorRepo = authorRepo;
    }

    @Override
    public Iterable<Author> findAllAuthors() {
        return authorRepo.findAll();
    }
}
