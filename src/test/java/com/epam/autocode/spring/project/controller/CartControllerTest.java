package com.epam.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.BookStoreServiceSolutionApplication;
import com.epam.rd.autocode.spring.project.controller.CartController;
import com.epam.rd.autocode.spring.project.model.BookItem;
import com.epam.rd.autocode.spring.project.security.JwtService;
import com.epam.rd.autocode.spring.project.security.UserDetailsServiceImpl;
import com.epam.rd.autocode.spring.project.service.CartService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CartController.class)
@AutoConfigureMockMvc(addFilters = false)
@ContextConfiguration(classes = BookStoreServiceSolutionApplication.class)
class CartControllerTest {

    @Autowired private MockMvc mockMvc;

    @MockBean private JwtService jwtService;
    @MockBean private UserDetailsServiceImpl userDetailsService;
    @MockBean private CartService cartService;


    @Test
    void updateQuantity_shouldIncrease() throws Exception {
        UUID bookId = UUID.randomUUID();

        mockMvc.perform(post("/cart/update")
                        .param("bookId", bookId.toString())
                        .param("action", "increase"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart-page"));

        verify(cartService).increaseQuantity(bookId);
    }

    @Test
    void updateQuantity_shouldDecrease() throws Exception {
        UUID bookId = UUID.randomUUID();

        mockMvc.perform(post("/cart/update")
                        .param("bookId", bookId.toString())
                        .param("action", "decrease"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart-page"));

        verify(cartService).decreaseQuantity(bookId);
    }

    @Test
    void removeItem_shouldCallServiceAndRedirect() throws Exception {
        UUID bookId = UUID.randomUUID();

        mockMvc.perform(post("/cart/remove")
                        .param("bookId", bookId.toString()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart-page"));

        verify(cartService).remove(bookId);
    }
}