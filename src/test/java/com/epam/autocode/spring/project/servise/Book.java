package com.epam.autocode.spring.project.servise;

import com.epam.rd.autocode.spring.project.dto.BookDTO;
import com.epam.rd.autocode.spring.project.mapper.BookMapper;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.repo.BookRepository;
import com.epam.rd.autocode.spring.project.service.impl.BookServiceImpl;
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
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private BookMapper bookMapper;

    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    void findAll_shouldReturnAllBooks() {
        Book b1 = new Book();
        Book b2 = new Book();

        when(bookRepository.findAll()).thenReturn(List.of(b1, b2));

        List<Book> result = bookService.findAll();

        assertEquals(List.of(b1, b2), result);
    }

    @Test
    void searchByName_shouldReturnMatchingBooks() {
        Book b1 = new Book();
        when(bookRepository.findByNameContainingIgnoreCase("java")).thenReturn(List.of(b1));

        List<Book> result = bookService.searchByName("java");

        assertEquals(List.of(b1), result);
    }

    @Test
    void findByAuthorId_shouldReturnBooksByAuthor() {
        Book b1 = new Book();
        when(bookRepository.findByAuthor_Id("author-id")).thenReturn(List.of(b1));

        List<Book> result = bookService.findByAuthorId("author-id");

        assertEquals(List.of(b1), result);
    }

    @Test
    void findDTOById_shouldReturnMappedDTO_whenFound() {
        UUID id = UUID.randomUUID();
        Book book = new Book();
        BookDTO dto = new BookDTO();

        when(bookRepository.findById(id)).thenReturn(Optional.of(book));
        when(bookMapper.toDTO(book)).thenReturn(dto);

        BookDTO result = bookService.findDTOById(id.toString());

        assertEquals(dto, result);
    }

    @Test
    void findDTOById_shouldThrow_whenNotFound() {
        UUID id = UUID.randomUUID();
        when(bookRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> bookService.findDTOById(id.toString()));
    }

    @Test
    void save_shouldMapAndPersistBook() {
        BookDTO dto = new BookDTO();
        Book book = new Book();

        when(bookMapper.toEntity(dto)).thenReturn(book);
        when(bookRepository.save(book)).thenReturn(book);

        bookService.save(dto);

        verify(bookMapper).toEntity(dto);
        verify(bookRepository).save(book);
    }

    @Test
    void update_shouldModifyAndReturnDTO() {
        UUID id = UUID.randomUUID();
        BookDTO dto = new BookDTO();
        Book existing = new Book();
        Book updated = new Book();
        BookDTO resultDTO = new BookDTO();

        when(bookRepository.findById(id)).thenReturn(Optional.of(existing));
        doNothing().when(bookMapper).updateEntityFromDTO(dto, existing);
        when(bookRepository.save(existing)).thenReturn(updated);
        when(bookMapper.toDTO(updated)).thenReturn(resultDTO);

        BookDTO result = bookService.update(id, dto);

        assertEquals(resultDTO, result);
    }

    @Test
    void deleteById_shouldDeleteBook() {
        UUID id = UUID.randomUUID();

        bookService.deleteById(id.toString());

        verify(bookRepository).deleteById(id);
    }
}