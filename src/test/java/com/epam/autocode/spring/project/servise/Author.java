package com.epam.autocode.spring.project.servise;

import com.epam.rd.autocode.spring.project.dto.AuthorDTO;
import com.epam.rd.autocode.spring.project.mapper.AuthorMapper;
import com.epam.rd.autocode.spring.project.model.Author;
import com.epam.rd.autocode.spring.project.repo.AuthorRepository;
import com.epam.rd.autocode.spring.project.repo.BookRepository;
import com.epam.rd.autocode.spring.project.service.impl.AuthorServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceImplTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private AuthorMapper authorMapper;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    @Test
    void save_shouldMapAndPersistAuthor() {
        AuthorDTO dto = new AuthorDTO();
        Author author = new Author();

        when(authorMapper.toEntity(dto)).thenReturn(author);
        when(authorRepository.save(author)).thenReturn(author);

        authorService.save(dto);

        verify(authorMapper).toEntity(dto);
        verify(authorRepository).save(author);
    }

    @Test
    void findById_shouldReturnAuthor_whenExists() {
        Author author = new Author();
        when(authorRepository.findById("123")).thenReturn(Optional.of(author));

        Author result = authorService.findById("123");

        assertEquals(author, result);
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(authorRepository.findById("123")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> authorService.findById("123"));
    }

    @Test
    void findDTOById_shouldReturnMappedDTO() {
        Author author = new Author();
        AuthorDTO dto = new AuthorDTO();

        when(authorRepository.findById("123")).thenReturn(Optional.of(author));
        when(authorMapper.toDTO(author)).thenReturn(dto);

        AuthorDTO result = authorService.findDTOById("123");

        assertEquals(dto, result);
    }

    @Test
    void findAllDTO_shouldMapAllAuthorsToDTOs() {
        Author a1 = new Author();
        Author a2 = new Author();
        AuthorDTO d1 = new AuthorDTO();
        AuthorDTO d2 = new AuthorDTO();

        when(authorRepository.findAll()).thenReturn(List.of(a1, a2));
        when(authorMapper.toDTO(a1)).thenReturn(d1);
        when(authorMapper.toDTO(a2)).thenReturn(d2);

        List<AuthorDTO> result = authorService.findAllDTO();

        assertEquals(List.of(d1, d2), result);
    }

    @Test
    void update_shouldModifyAndReturnDTO() {
        AuthorDTO dto = new AuthorDTO();
        Author author = new Author();
        Author updated = new Author();
        AuthorDTO resultDTO = new AuthorDTO();

        when(authorRepository.findById("123")).thenReturn(Optional.of(author));
        doNothing().when(authorMapper).updateEntityFromDTO(dto, author);
        when(authorRepository.save(author)).thenReturn(updated);
        when(authorMapper.toDTO(updated)).thenReturn(resultDTO);

        AuthorDTO result = authorService.update("123", dto);

        assertEquals(resultDTO, result);
    }

    @Test
    void deleteById_shouldDeleteBooksAndAuthor() {
        authorService.deleteById("123");

        verify(bookRepository).deleteAllByAuthorId("123");
        verify(authorRepository).deleteById("123");
    }
}