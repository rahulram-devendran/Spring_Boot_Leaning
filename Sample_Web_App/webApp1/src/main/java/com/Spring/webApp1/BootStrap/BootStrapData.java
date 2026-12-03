package com.Spring.webApp1.BootStrap;

import com.Spring.webApp1.Entity.Author;
import com.Spring.webApp1.Entity.Book;
import com.Spring.webApp1.Repository.AuthorRepo;
import com.Spring.webApp1.Repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {

    @Autowired
    private AuthorRepo authorRepo;

    @Autowired
    private BookRepo bookRepo;

    @Override
    public void run(String... args) throws Exception {
        Author a1 = Author.builder().firstName("Eric").lastName("Lehnsherr").build();
        Book b1 = Book.builder().title("Magnets").isBn("1947").build();

        Author a1saved = authorRepo.save(a1);
        Book b1saved = bookRepo.save(b1);

        Author a2 = Author.builder().firstName("Charles").lastName("Xavier").build();
        Book b2 = Book.builder().title("Mutants").isBn("1947").build();

        Author a2saved = authorRepo.save(a2);
        Book b2saved = bookRepo.save(b2);

        a1.getBooks().add(b1);
        a2.getBooks().add(b2);

        System.out.println("Author Count : "+ authorRepo.count());
        System.out.println("Book Count : "+ bookRepo.count());
    }
}
