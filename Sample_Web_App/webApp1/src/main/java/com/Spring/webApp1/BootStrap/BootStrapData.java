package com.Spring.webApp1.BootStrap;

import com.Spring.webApp1.Entity.Author;
import com.Spring.webApp1.Entity.Book;
import com.Spring.webApp1.Entity.Publisher;
import com.Spring.webApp1.Repository.AuthorRepo;
import com.Spring.webApp1.Repository.BookRepo;
import com.Spring.webApp1.Repository.pubRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.util.*;
@Component
public class BootStrapData implements CommandLineRunner {

    @Autowired
    private AuthorRepo authorRepo;

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private pubRepo pubRepo;

    @Override
    public void run(String... args) throws Exception {
        Author a1 = Author.builder().firstName("Eric").lastName("Lehnsherr").build();
        Book b1 = Book.builder().title("Magnets").isBn("1947").build();
        Publisher p1 = Publisher.builder().publisherName("Scott Summers")
                .build();

        Author a1saved = authorRepo.save(a1);
        Book b1saved = bookRepo.save(b1);
        Publisher p1saved = pubRepo.save(p1);

        Author a2 = Author.builder().firstName("Charles").lastName("Xavier").build();
        Book b2 = Book.builder().title("Mutants").isBn("1947").build();

        Author a2saved = authorRepo.save(a2);
        Book b2saved = bookRepo.save(b2);

        a1.getBooks().add(b1);
        a2.getBooks().add(b2);

        b1.getAuthors().add(a1);
        b2.getAuthors().add(a2);
        b1.setPublisher(p1);
        b2.setPublisher(p1);
        bookRepo.saveAll(List.of(b1,b2));

        System.out.println("Author Count : "+ authorRepo.count());
        System.out.println("Book Count : "+ bookRepo.count());
        System.out.println("Publisher Count :"+pubRepo.count());
    }
}
