package com.epam.rd.autocode.spring.project.service.impl;

import com.epam.rd.autocode.spring.project.dto.BookItemDTO;
import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.mapper.BookItemMapper;
import com.epam.rd.autocode.spring.project.model.BookItem;
import com.epam.rd.autocode.spring.project.repo.BookItemRepository;
import com.epam.rd.autocode.spring.project.service.BookItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookItemServiceImpl implements BookItemService {

    private final BookItemRepository bookItemRepository;
    private final BookItemMapper bookItemMapper;

    @Override
    public List<BookItemDTO> findAll() {
        return bookItemRepository.findAll().stream()
                .map(bookItemMapper::toDTO)
                .toList();
    }

    @Override
    public BookItemDTO findDTOById(String id) {
        BookItem item = bookItemRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("BookItem not found"));
        return bookItemMapper.toDTO(item);
    }

    @Override
    public void save(BookItemDTO dto) {
        BookItem item = bookItemMapper.toEntity(dto);
        bookItemRepository.save(item);
    }

    @Override
    public BookItemDTO update(UUID id, BookItemDTO bookItemDTO) {
        BookItem bookItem = findBookItemById(id);
        bookItemMapper.updateEntityFromDTO(bookItemDTO, bookItem);
        bookItem = bookItemRepository.save(bookItem);
        return bookItemMapper.toDTO(bookItem);
    }


    @Override
    public void deleteById(String id) {
        bookItemRepository.deleteById(UUID.fromString(id));
    }

    private BookItem findBookItemById(UUID id) {
        return bookItemRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(BookItem.class, id.toString()));
    }
}
