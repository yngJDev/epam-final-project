package com.epam.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.BookStoreServiceSolutionApplication;
import com.epam.rd.autocode.spring.project.controller.BookController;
import com.epam.rd.autocode.spring.project.model.Author;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.repo.BookRepository;
import com.epam.rd.autocode.spring.project.security.JwtService;
import com.epam.rd.autocode.spring.project.security.UserDetailsServiceImpl;
import com.epam.rd.autocode.spring.project.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
@AutoConfigureMockMvc(addFilters = false)
@ContextConfiguration(classes = BookStoreServiceSolutionApplication.class)
class BookControllerTest {

    @MockBean private JwtService jwtService;
    @MockBean private UserDetailsServiceImpl userDetailsService;

    @Autowired private MockMvc mockMvc;

    @MockBean private BookRepository bookRepository;
    @MockBean private BookService bookService;

    @Test
    void getBookPage_shouldReturnBookAndRecommendations() throws Exception {
        UUID bookId = UUID.randomUUID();

        Author author = new Author();
        author.setName("John Doe");

        Book mainBook = new Book();
        mainBook.setId(bookId);
        mainBook.setName("Main Book");
        mainBook.setAuthor(author); // 👈 обов’язково

        Book other1 = new Book();
        other1.setId(UUID.randomUUID());
        other1.setName("Other Book 1");

        Book other2 = new Book();
        other2.setId(UUID.randomUUID());
        other2.setName("Other Book 2");

        List<Book> allBooks = List.of(mainBook, other1, other2);

        when(bookRepository.findById(bookId)).thenReturn(Optional.of(mainBook));
        when(bookRepository.findAll()).thenReturn(allBooks);

        mockMvc.perform(get("/book/" + bookId))
                .andExpect(status().isOk())
                .andExpect(view().name("book-page"))
                .andExpect(model().attributeExists("book", "recommendedBooks"));
    }

    @Test
    void getBookPage_shouldThrow_whenBookNotFound() throws Exception {
        UUID bookId = UUID.randomUUID();
        when(bookRepository.findById(bookId)).thenReturn(Optional.empty());

        mockMvc.perform(get("/book/" + bookId))
                .andExpect(status().isInternalServerError()); // або .is4xxClientError() якщо є @ExceptionHandler
    }
}