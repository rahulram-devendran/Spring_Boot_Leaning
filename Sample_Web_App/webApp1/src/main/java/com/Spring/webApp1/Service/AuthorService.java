package com.Spring.webApp1.Service;

import com.Spring.webApp1.Entity.Author;

public interface AuthorService {
    Iterable<Author> findAllAuthors();
}
