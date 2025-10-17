package com.epam.rd.autocode.spring.project.service;

import com.epam.rd.autocode.spring.project.dto.AuthorDTO;
import com.epam.rd.autocode.spring.project.model.Author;

import java.util.List;

public interface AuthorService {

    Author findById(String id);

    List<Author> findAll();

    public AuthorDTO findDTOById(String id);

    public void save(AuthorDTO dto);

    AuthorDTO update(String id, AuthorDTO authorDTO);

    public void deleteById(String id);

    public List<AuthorDTO> findAllDTO();

}

