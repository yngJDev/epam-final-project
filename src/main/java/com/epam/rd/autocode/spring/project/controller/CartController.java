package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.model.BookItem;
import com.epam.rd.autocode.spring.project.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public String viewCart(Model model) {
        List<BookItem> bookItems = cartService.getItems();
        model.addAttribute("bookItems", bookItems);
        model.addAttribute("totalPrice", cartService.getTotal());
        return "cart-page";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam UUID bookId) {
        cartService.add(bookId);
        return "redirect:/cart";
    }

    @PostMapping("/clear")
    public String clearCart() {
        cartService.clear();
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String updateQuantity(@RequestParam UUID bookId, @RequestParam String action) {
        if ("increase".equals(action)) {
            cartService.increaseQuantity(bookId);
        } else if ("decrease".equals(action)) {
            cartService.decreaseQuantity(bookId);
        }
        return "redirect:/cart";
    }

    @PostMapping("/remove")
    public String removeItem(@RequestParam UUID bookId) {
        cartService.remove(bookId);
        return "redirect:/cart";
    }

    @PostMapping("/checkout")
    public String checkout(Authentication authentication, RedirectAttributes redirectAttributes) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        boolean success = cartService.checkout(authentication.getName());

        if (!success) {
            redirectAttributes.addFlashAttribute("error", "Недостатньо коштів або корзина порожня");
            return "redirect:/cart";
        }

        redirectAttributes.addFlashAttribute("success", "Замовлення успішно оформлено");
        return "redirect:/profile";
    }
}