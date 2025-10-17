package com.epam.rd.autocode.spring.project.mapper;

import com.epam.rd.autocode.spring.project.dto.AuthorDTO;
import com.epam.rd.autocode.spring.project.dto.BookItemDTO;
import com.epam.rd.autocode.spring.project.dto.OrderDTO;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.model.BookItem;
import com.epam.rd.autocode.spring.project.model.Order;
import org.mapstruct.*;

import java.util.UUID;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        imports = {UUID.class}

)
public interface BookItemMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookId", source = "bookId.id")
    @Mapping(target = "bookName", source = "bookId.name")
    @Mapping(target = "orderId", source = "order.id")
    BookItemDTO toDTO(BookItem item);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookId.id", source = "bookId")
    @Mapping(target = "order.id", source = "orderId")
    BookItem toEntity(BookItemDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "bookId", source = "bookId") // мапимо String → Book
    @Mapping(target = "order", source = "orderId")
    void updateEntityFromDTO(BookItemDTO dto, @MappingTarget BookItem entity);

    // ручний мапінг String → Book
    default Book map(String bookId) {
        if (bookId == null) return null;
        Book book = new Book();
        book.setId(UUID.fromString(bookId));
        return book;
    }

    // ручний мапінг String → Order
    default Order mapOrder(String orderId) {
        if (orderId == null) return null;
        Order order = new Order();
        order.setId(UUID.fromString(orderId));
        return order;
    }

}