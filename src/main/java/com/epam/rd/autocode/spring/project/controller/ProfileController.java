package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.dto.PasswordChangeDTO;
import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.model.FullName;
import com.epam.rd.autocode.spring.project.model.User;
import com.epam.rd.autocode.spring.project.model.Order;
import com.epam.rd.autocode.spring.project.repo.UserRepository;
import com.epam.rd.autocode.spring.project.repo.OrderRepository;
import com.epam.rd.autocode.spring.project.security.SecurityUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProfileController {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final PasswordEncoder passwordEncoder;


    /*@GetMapping("/profile")
    public String profilePage(Model model, Authentication authentication) {
        SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
        User user = extractUser(authentication);

        if (user.getFullName() == null) {
            user.setFullName(new FullName());
        }

        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/admin";
        }

        List<Order> orders = orderRepository.findByUserEmailOrderByOrderDateDesc(user.getEmail());

        model.addAttribute("user", user);
        model.addAttribute("orders", orders);
        model.addAttribute("isLocalUser", !securityUser.isOauth2User());
        model.addAttribute("balance", user.getBalance());

        return "profile-page";
    }*/

    @GetMapping("/profile")
    public String profilePage(Model model, Authentication authentication) {
        SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException(User.class, email));

        if (user.getFullName() == null) {
            user.setFullName(new FullName());
        }

        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/admin";
        }

        List<Order> orders = orderRepository.findByUserEmailOrderByOrderDateDesc(user.getEmail());

        model.addAttribute("user", user);
        model.addAttribute("orders", orders);
        model.addAttribute("isLocalUser", !securityUser.isOauth2User());
        model.addAttribute("balance", user.getBalance());

        return "profile-page";
    }


    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute User updatedUser, Authentication authentication) {
        User user = extractUser(authentication);

        user.setFullName(updatedUser.getFullName());
        user.setPhone(updatedUser.getPhone());
        user.setBirthDate(updatedUser.getBirthDate());

        userRepository.save(user);
        return "redirect:/profile";
    }

    @PostMapping("/profile/change-password")
    public String changePassword(@ModelAttribute PasswordChangeDTO request,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        User user = extractUser(authentication);

        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            redirectAttributes.addFlashAttribute("error", "Неверный текущий пароль");
            return "redirect:/profile";
        }

        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            redirectAttributes.addFlashAttribute("error", "Новый пароль и подтверждение не совпадают");
            return "redirect:/profile";
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        redirectAttributes.addFlashAttribute("success", "Пароль успешно изменён");
        return "redirect:/profile";
    }


    private User extractUser(Authentication authentication) {
        if (authentication == null || authentication.getPrincipal() == null) {
            throw new RuntimeException("Authentication is missing");
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof SecurityUser securityUser) {
            return securityUser.getUser();
        }

        throw new RuntimeException("Unsupported principal type: " + principal.getClass().getSimpleName());
    }
}