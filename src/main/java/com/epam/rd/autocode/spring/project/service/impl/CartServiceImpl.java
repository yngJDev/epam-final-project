package com.epam.rd.autocode.spring.project.service.impl;

import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.model.BookItem;
import com.epam.rd.autocode.spring.project.model.Order;
import com.epam.rd.autocode.spring.project.model.User;
import com.epam.rd.autocode.spring.project.repo.BookRepository;
import com.epam.rd.autocode.spring.project.repo.OrderRepository;
import com.epam.rd.autocode.spring.project.repo.UserRepository;
import com.epam.rd.autocode.spring.project.service.CartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.annotation.SessionScope;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
@SessionScope
public class CartServiceImpl implements CartService {

    private final Map<UUID, BookItem> cart = new LinkedHashMap<>();

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    private final BookRepository bookRepository;

    @Autowired
    public CartServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional
    @Override
    public boolean checkout(String email) {
        if (cart.isEmpty()) return false;

        BigDecimal total = getTotal();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException(User.class, email));

        if (user.getBalance().compareTo(total) < 0) {
            return false;
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("Completed");
        order.setPrice(total);
        order.setBookItems(new ArrayList<>(cart.values()));

        for (BookItem item : cart.values()) {
            item.setOrder(order);
        }
        order.setBookItems(new ArrayList<>(cart.values()));

        orderRepository.save(order)
        ;
        user.setBalance(user.getBalance().subtract(total));
        userRepository.save(user);


        cart.clear();
        return true;
    }


    @Override
    public void add(UUID bookId) {
        increaseQuantity(bookId);
    }

    @Override
    public List<BookItem> getItems() {
        return new ArrayList<>(cart.values());
    }

    @Override
    public void clear() {
        cart.clear();
    }

    @Override
    public void increaseQuantity(UUID bookId) {
        cart.compute(bookId, (id, item) -> {
            if (item == null) {
                Book book = bookRepository.findById(bookId)
                        .orElseThrow(() -> new NotFoundException(Book.class, bookId.toString()));
                return BookItem.builder()
                        .bookId(book)
                        .quantity(1)
                        .build();
            }
            item.setQuantity(item.getQuantity() + 1);
            return item;
        });
    }

    @Override
    public void decreaseQuantity(UUID bookId) {
        cart.computeIfPresent(bookId, (id, item) -> {
            int newQty = item.getQuantity() - 1;
            return newQty > 0 ? BookItem.builder()
                    .bookId(item.getBookId())
                    .quantity(newQty)
                    .build() : null;
        });
    }

    @Override
    public void remove(UUID bookId) {
        cart.remove(bookId);
    }

    @Override
    public BigDecimal getTotal() {
        return cart.values().stream()
                .map(item -> item.getBookId().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}