package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.model.Author;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.service.AuthorService;
import com.epam.rd.autocode.spring.project.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;
    private final BookService bookService;

    @GetMapping("/authors")
    public String authorsPage(Model model) {
        List<Author> authors = authorService.findAll();
        model.addAttribute("authors", authors);
        return "authors-page";
    }

    @GetMapping("/author/{id}")
    public String authorPage(@PathVariable String id, Model model) {
        Author author = authorService.findById(id);
        List<Book> books = bookService.findByAuthorId(id);

        model.addAttribute("author", author);
        model.addAttribute("books", books);
        return "author-page";
    }
}