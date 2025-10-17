package com.epam.rd.autocode.spring.project.service;

import com.epam.rd.autocode.spring.project.model.BookItem;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface CartService {
    public void add(UUID bookId);

    public List<BookItem> getItems();

    public void increaseQuantity(UUID bookId);


    public void decreaseQuantity(UUID bookId);

    public void remove(UUID bookId);

    public BigDecimal getTotal();

    public boolean checkout(String email);

    public void clear();

}
