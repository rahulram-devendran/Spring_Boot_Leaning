package com.Spring.webApp1.Controller;

import com.Spring.webApp1.Service.AuthorService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AuthorController {
    private final AuthorService authorService;

    public AuthorController(@Qualifier("authImpl") AuthorService authorService) {
        this.authorService = authorService;
    }


    @RequestMapping("/authors")
    public String getBooks(Model model){
        model.addAttribute("authors",authorService.findAllAuthors());
        return "authors";
    }
}
