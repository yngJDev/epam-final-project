package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.dto.*;
import com.epam.rd.autocode.spring.project.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class AdminController {

    public final UserService userService;
    public final AuthorService authorService;
    public final BookService bookService;
    public final OrderService orderService;
    public final BookItemService bookItemService;

    @GetMapping("/admin")
    public String adminPage(Model model) {
        model.addAttribute("users", userService.findAll());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("orders", orderService.findAll());
        model.addAttribute("bookItems", bookItemService.findAll());

        return "admin-page";
    }

    @GetMapping("/admin/books/create")
    public String createBook(Model model) {
        model.addAttribute("book", new BookDTO());
        model.addAttribute("authors", authorService.findAll());
        return "book_form-page"; // шаблон с формой
    }

    @PostMapping("/admin/books/save")
    public String saveBook(BookDTO book) {
        bookService.save(book);
        return "redirect:/admin";
    }

    @GetMapping("/admin/books/edit/{id}")
    public String editBook(@PathVariable String id, Model model) {
        BookDTO book = bookService.findDTOById(id);
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.findAll());
        return "book_form-page";
    }

    @PostMapping("/admin/books/update")
    public String update(UUID id, BookDTO bookDTO) {
        bookService.update(id,bookDTO);
        return "redirect:/admin";
    }

    @GetMapping("/admin/books/delete/{id}")
    public String deleteBook(@PathVariable String id) {
        bookService.deleteById(id);
        return "redirect:/admin";
    }

    @GetMapping("/admin/users/create")
    public String createUser(Model model) {
        model.addAttribute("user", new UserDTO());
        return "user_form-page";
    }

    @PostMapping("/admin/users/save")
    public String saveUser(UserDTO user) {
        userService.save(user);
        return "redirect:/admin";
    }

    @GetMapping("/admin/users/edit/{id}")
    public String editUser(@PathVariable String id, Model model) {
        UserDTO user = userService.findDTOById(id);
        model.addAttribute("user", user);
        return "user_form-page";
    }

    @PostMapping("/admin/users/update")
    public String updateUser(UserDTO user) {
        userService.update(user);
        return "redirect:/admin";
    }

    @GetMapping("/admin/users/delete/{id}")
    public String deleteUser(@PathVariable String id) {
        userService.deleteById(id);
        return "redirect:/admin";
    }

    @GetMapping("/admin/authors/create")
    public String createAuthor(Model model) {
        model.addAttribute("author", new AuthorDTO());
        return "author_form-page";
    }

    @PostMapping("/admin/authors/save")
    public String saveAuthor(AuthorDTO author) {
        authorService.save(author);
        return "redirect:/admin";
    }

    @GetMapping("/admin/authors/edit/{id}")
    public String editAuthor(@PathVariable String id, Model model) {
        AuthorDTO author = authorService.findDTOById(id);
        model.addAttribute("author", author);
        return "author_form-page";
    }

    @PostMapping("/admin/authors/update")
    public String updateAuthor(String id,AuthorDTO author) {
        authorService.update(id,author);
        return "redirect:/admin";
    }

    @GetMapping("/admin/authors/delete/{id}")
    public String deleteAuthor(@PathVariable String id) {
        authorService.deleteById(id);
        return "redirect:/admin";
    }

    @GetMapping("/admin/orders/create")
    public String createOrder(Model model) {
        model.addAttribute("order", new OrderDTO());
        model.addAttribute("users", userService.findAll());
        return "order_form-page";
    }

    @PostMapping("/admin/orders/save")
    public String saveOrder(OrderDTO order) {
        orderService.save(order);
        return "redirect:/admin";
    }

    @GetMapping("/admin/orders/edit/{id}")
    public String editOrder(@PathVariable UUID id, Model model) {
        OrderDTO order = orderService.findDTOById(id);
        model.addAttribute("order", order);
        model.addAttribute("users", userService.findAll());
        return "order_form-page";
    }

    @PostMapping("/admin/orders/update")
    public String updateOrder(UUID id,OrderDTO order) {
        orderService.update(id,order);
        return "redirect:/admin";
    }

    @GetMapping("/admin/orders/delete/{id}")
    public String deleteOrder(@PathVariable String id) {
        orderService.deleteById(id);
        return "redirect:/admin";
    }
    @GetMapping("/admin/book-items/create")
    public String createBookItem(Model model) {
        model.addAttribute("bookItem", new BookItemDTO());
        model.addAttribute("books", bookService.findAll()); // або findAllDTO()
        model.addAttribute("orders", orderService.findAll()); // або findAllDTO()
        return "bookItem_form-page";
    }

    @PostMapping("/admin/book-items/save")
    public String saveBookItem(BookItemDTO bookItem) {
        bookItemService.save(bookItem);
        return "redirect:/admin";
    }

    @GetMapping("/admin/book-items/edit/{id}")
    public String editBookItem(@PathVariable String id, Model model) {
        BookItemDTO bookItem = bookItemService.findDTOById(id);
        model.addAttribute("bookItem", bookItem);
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("orders", orderService.findAll());
        return "bookItem_form-page";
    }

    @PostMapping("/admin/book-items/update")
    public String updateBookItem(UUID id, BookItemDTO bookItem) {
        bookItemService.update(id,bookItem);
        return "redirect:/admin";
    }

    @GetMapping("/admin/book-items/delete/{id}")
    public String deleteBookItem(@PathVariable String id) {
        bookItemService.deleteById(id);
        return "redirect:/admin";
    }


}
