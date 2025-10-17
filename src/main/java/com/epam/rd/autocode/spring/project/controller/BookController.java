package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.repo.BookRepository;
import com.epam.rd.autocode.spring.project.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/book")
@AllArgsConstructor
public class BookController {

    private final BookRepository bookRepository;
    private final BookService bookService;

    @GetMapping("/{id}")
    public String getBookPage(@PathVariable("id") UUID id, Model model) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(Book.class,"Book not found"));
        model.addAttribute("book", book);

        List<Book> recommendedBooks = bookRepository.findAll()
                .stream()
                .filter(b -> !b.getId().equals(id))
                .limit(4)
                .toList();
        model.addAttribute("recommendedBooks", recommendedBooks);

        return "book-page";
    }

}