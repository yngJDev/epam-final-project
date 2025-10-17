package com.epam.rd.autocode.spring.project.service;

import com.epam.rd.autocode.spring.project.dto.BookDTO;
import com.epam.rd.autocode.spring.project.model.Book;

import java.util.List;
import java.util.UUID;

public interface BookService {

    List<Book> searchByName(String query);

    List<Book> findByAuthorId(String author);

    List<Book> findAll();

    BookDTO findDTOById(String id);

    void save(BookDTO bookDTO);

    BookDTO update(UUID id, BookDTO bookDTO);

    void deleteById(String id);


}
