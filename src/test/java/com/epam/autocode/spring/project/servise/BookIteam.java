package com.epam.autocode.spring.project.servise;

import com.epam.rd.autocode.spring.project.dto.BookItemDTO;
import com.epam.rd.autocode.spring.project.mapper.BookItemMapper;
import com.epam.rd.autocode.spring.project.model.BookItem;
import com.epam.rd.autocode.spring.project.repo.BookItemRepository;
import com.epam.rd.autocode.spring.project.service.impl.BookItemServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookItemServiceImplTest {

    @Mock
    private BookItemRepository bookItemRepository;

    @Mock
    private BookItemMapper bookItemMapper;

    @InjectMocks
    private BookItemServiceImpl bookItemService;

    @Test
    void findAll_shouldReturnMappedDTOs() {
        BookItem item1 = new BookItem();
        BookItem item2 = new BookItem();
        BookItemDTO dto1 = new BookItemDTO();
        BookItemDTO dto2 = new BookItemDTO();

        when(bookItemRepository.findAll()).thenReturn(List.of(item1, item2));
        when(bookItemMapper.toDTO(item1)).thenReturn(dto1);
        when(bookItemMapper.toDTO(item2)).thenReturn(dto2);

        List<BookItemDTO> result = bookItemService.findAll();

        assertEquals(List.of(dto1, dto2), result);
    }

    @Test
    void findDTOById_shouldReturnMappedDTO_whenFound() {
        UUID id = UUID.randomUUID();
        BookItem item = new BookItem();
        BookItemDTO dto = new BookItemDTO();

        when(bookItemRepository.findById(id)).thenReturn(Optional.of(item));
        when(bookItemMapper.toDTO(item)).thenReturn(dto);

        BookItemDTO result = bookItemService.findDTOById(id.toString());

        assertEquals(dto, result);
    }

    @Test
    void findDTOById_shouldThrow_whenNotFound() {
        UUID id = UUID.randomUUID();
        when(bookItemRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> bookItemService.findDTOById(id.toString()));
    }

    @Test
    void save_shouldMapAndPersistEntity() {
        BookItemDTO dto = new BookItemDTO();
        BookItem entity = new BookItem();

        when(bookItemMapper.toEntity(dto)).thenReturn(entity);
        when(bookItemRepository.save(entity)).thenReturn(entity);

        bookItemService.save(dto);

        verify(bookItemMapper).toEntity(dto);
        verify(bookItemRepository).save(entity);
    }

    @Test
    void update_shouldModifyAndReturnDTO() {
        UUID id = UUID.randomUUID();
        BookItemDTO dto = new BookItemDTO();
        BookItem existing = new BookItem();
        BookItem updated = new BookItem();
        BookItemDTO resultDTO = new BookItemDTO();

        when(bookItemRepository.findById(id)).thenReturn(Optional.of(existing));
        doNothing().when(bookItemMapper).updateEntityFromDTO(dto, existing);
        when(bookItemRepository.save(existing)).thenReturn(updated);
        when(bookItemMapper.toDTO(updated)).thenReturn(resultDTO);

        BookItemDTO result = bookItemService.update(id, dto);

        assertEquals(resultDTO, result);
    }

    @Test
    void deleteById_shouldDeleteEntity() {
        UUID id = UUID.randomUUID();

        bookItemService.deleteById(id.toString());

        verify(bookItemRepository).deleteById(id);
    }
}