package com.epam.rd.autocode.spring.project.repo;

import com.epam.rd.autocode.spring.project.model.BookItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BookItemRepository extends JpaRepository<BookItem, UUID> {

    List<BookItem> findByOrderId(UUID orderId);
}