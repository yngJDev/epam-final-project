package com.epam.rd.autocode.spring.project.mapper;

import java.util.UUID;

import com.epam.rd.autocode.spring.project.dto.BookDTO;
import com.epam.rd.autocode.spring.project.dto.OrderDTO;
import com.epam.rd.autocode.spring.project.model.Author;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.model.Order;
import com.epam.rd.autocode.spring.project.model.enums.AgeGroup;
import com.epam.rd.autocode.spring.project.model.enums.Language;
import org.mapstruct.*;


@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        imports = {UUID.class, AgeGroup.class, Language.class, Author.class},
        uses = {AuthorMapper.class}
)
public interface BookMapper {

    @Mapping(target = "id", expression = "java(book.getId() != null ? book.getId().toString() : null)")
    @Mapping(target = "ageGroup", expression = "java(book.getAgeGroup() != null ? book.getAgeGroup().name() : null)")
    @Mapping(target = "language", expression = "java(book.getLanguage() != null ? book.getLanguage().name() : null)")
    @Mapping(target = "author", expression = "java(book.getAuthor() != null ? book.getAuthor().getName() : null)")
    BookDTO toDTO(Book book);

    @Mapping(target = "id", expression = "java(bookDTO.getId() != null ? UUID.fromString(bookDTO.getId()) : null)")
    @Mapping(target = "ageGroup", expression = "java(bookDTO.getAgeGroup() != null ? AgeGroup.valueOf(bookDTO.getAgeGroup()) : null)")
    @Mapping(target = "language", expression = "java(bookDTO.getLanguage() != null ? Language.valueOf(bookDTO.getLanguage()) : null)")
    @Mapping(target = "author", expression = "java(new Author(null, bookDTO.getAuthor(), null, null))") // створюємо Author вручну
    Book toEntity(BookDTO bookDTO);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(BookDTO dto, @MappingTarget Book entity);

}
