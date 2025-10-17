package com.epam.rd.autocode.spring.project.service.impl;

import com.epam.rd.autocode.spring.project.dto.BookDTO;
import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.mapper.BookMapper;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.repo.BookRepository;
import com.epam.rd.autocode.spring.project.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    public List<Book> searchByName(String query) {
        return bookRepository.findByNameContainingIgnoreCase(query);
    }

    @Override
    public List<Book> findByAuthorId(String id) {
        return bookRepository.findByAuthor_Id(id);
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public BookDTO findDTOById(String id) {
        Book book = bookRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Book not found"));
        return bookMapper.toDTO(book);
    }

    @Override
    public void save(BookDTO bookDTO) {
        Book book = bookMapper.toEntity(bookDTO);
        bookRepository.save(book);
    }

    @Override
    public BookDTO update(UUID id, BookDTO bookDTO) {
        Book book = findBookById(id);
        bookMapper.updateEntityFromDTO(bookDTO, book);
        book = bookRepository.save(book);
        return bookMapper.toDTO(book);
    }

    @Override
    public void deleteById(String id) {
        bookRepository.deleteById(UUID.fromString(id));
    }

    private Book findBookById(UUID id) {
        return bookRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(Book.class, id.toString()));
    }
}

