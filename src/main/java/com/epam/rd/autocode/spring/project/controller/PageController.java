package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.model.User;
import com.epam.rd.autocode.spring.project.repo.BookRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@AllArgsConstructor
public class PageController {

    private final BookRepository bookRepository;

    @GetMapping("/")
    public ModelAndView getMainPage(@RequestParam(defaultValue = "name") String sortBy,
                                    @PageableDefault(page = 0, size = 40) Pageable pageable,
                                    ModelMap model) {

        Sort sort;
        switch (sortBy) {
            case "price" -> sort = Sort.by("price");
            case "author.name", "authorName" -> sort = Sort.by("author.name");
            default -> sort = Sort.by("name");
        }

        Pageable sortedPageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sort);
        Page<Book> bookPage = bookRepository.findAll(sortedPageable);

        int currentPage = bookPage.getNumber(); // 0-based
        int totalPages = bookPage.getTotalPages();
        int lastPage = Math.max(totalPages - 1, 0);
        int nextPage = Math.min(currentPage + 1, lastPage);
        int prevPage = Math.max(currentPage - 1, 0);

        model.addAttribute("books", bookPage.getContent());
        model.addAttribute("bookPage", bookPage);
        model.addAttribute("currentPage", currentPage + 1);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("sortBy", sortBy);

        model.addAttribute("lastPage", lastPage);
        model.addAttribute("nextPage", nextPage);
        model.addAttribute("prevPage", prevPage);

        return new ModelAndView("main-page", model);
    }

    @GetMapping("/about")
    public String getMainPage(Model model) {
        return "about_us-page";
    }


}
