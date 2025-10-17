package com.epam.rd.autocode.spring.project.service;

import com.epam.rd.autocode.spring.project.dto.BookItemDTO;

import java.util.List;
import java.util.UUID;

public interface BookItemService {
    List<BookItemDTO> findAll();

    BookItemDTO findDTOById(String id);

    void save(BookItemDTO dto);

    BookItemDTO update(UUID id, BookItemDTO bookItemDTO);

    void deleteById(String id);
}
