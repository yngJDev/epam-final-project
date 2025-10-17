package com.epam.rd.autocode.spring.project.mapper;

import com.epam.rd.autocode.spring.project.dto.AuthorDTO;
import com.epam.rd.autocode.spring.project.model.Author;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.model.Order;
import org.mapstruct.*;

import java.util.UUID;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
public interface  AuthorMapper {

    AuthorDTO toDTO(Author author);

    Author toEntity(AuthorDTO dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(AuthorDTO dto, @MappingTarget Author entity);

    default Author map(String authorId) {
        if (authorId == null) return null;
        Author author = new Author();
        author.setId(authorId);
        return author;
    }


}