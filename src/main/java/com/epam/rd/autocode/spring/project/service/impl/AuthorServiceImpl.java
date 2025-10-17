package com.epam.rd.autocode.spring.project.service.impl;

import com.epam.rd.autocode.spring.project.dto.AuthorDTO;
import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.mapper.AuthorMapper;
import com.epam.rd.autocode.spring.project.model.Author;
import com.epam.rd.autocode.spring.project.repo.AuthorRepository;
import com.epam.rd.autocode.spring.project.repo.BookRepository;
import com.epam.rd.autocode.spring.project.service.AuthorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;
    private final BookRepository bookRepository;

    @Override
    public Author findById(String id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found: " + id));
    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public AuthorDTO findDTOById(String id) {
        Author author = findById(id);
        return authorMapper.toDTO(author);
    }

    @Override
    public void save(AuthorDTO dto) {
        Author author = authorMapper.toEntity(dto);
        authorRepository.save(author);
    }

    @Override
    @Transactional
    public void deleteById(String id) {
        bookRepository.deleteAllByAuthorId(id);
        authorRepository.deleteById(id);
    }

    @Override
    public List<AuthorDTO> findAllDTO() {
        return authorRepository.findAll().stream()
                .map(authorMapper::toDTO)
                .toList();
    }

    @Override
    public AuthorDTO update(String id, AuthorDTO authorDTO) {
        Author author = findAuthorById(id);
        authorMapper.updateEntityFromDTO(authorDTO, author);
        author = authorRepository.save(author);
        return authorMapper.toDTO(author);
    }


    private Author findAuthorById(String id) {
        return authorRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(Author.class, id.toString()));
    }

}

