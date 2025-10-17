package com.epam.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.BookStoreServiceSolutionApplication;
import com.epam.rd.autocode.spring.project.controller.ProfileController;
import com.epam.rd.autocode.spring.project.model.FullName;
import com.epam.rd.autocode.spring.project.model.User;
import com.epam.rd.autocode.spring.project.model.enums.Role;
import com.epam.rd.autocode.spring.project.repo.OrderRepository;
import com.epam.rd.autocode.spring.project.repo.UserRepository;
import com.epam.rd.autocode.spring.project.security.JwtService;
import com.epam.rd.autocode.spring.project.security.SecurityUser;
import com.epam.rd.autocode.spring.project.security.UserDetailsServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(ProfileController.class)
@AutoConfigureMockMvc(addFilters = false)
@ContextConfiguration(classes = BookStoreServiceSolutionApplication.class)
class ProfileControllerTest {

    @Autowired private MockMvc mockMvc;

    @MockBean private UserRepository userRepository;
    @MockBean private OrderRepository orderRepository;
    @MockBean private PasswordEncoder passwordEncoder;

    @MockBean private JwtService jwtService;
    @MockBean private UserDetailsServiceImpl userDetailsService;
    @MockBean private Authentication authentication;

    private User mockUser() {
        User user = new User();
        user.setId(UUID.randomUUID());
        user.setEmail("user@example.com");
        user.setPassword("encodedPassword");
        user.setFullName(new FullName("John", "Doe", "Johny"));
        user.setPhone("123456789");
        user.setRole(Role.CUSTOMER);
        user.setBirthDate(LocalDate.of(1990, 1, 1));
        user.setBalance(BigDecimal.valueOf(10.0));
        return user;
    }

    private SecurityUser mockSecurityUser(User user) {
        return new SecurityUser(user);
    }


    /*@Test
    void profilePage_shouldRenderWithUserAndOrders() throws Exception {
        User user = mockUser();
        SecurityUser securityUser = mockSecurityUser(user);

        when(orderRepository.findByUserEmailOrderByOrderDateDesc(user.getEmail()))
                .thenReturn(List.of(new Order()));

        TestingAuthenticationToken authToken = new TestingAuthenticationToken(securityUser, null);


        mockMvc.perform(get("/profile")
                        .with(SecurityMockMvcRequestPostProcessors.authentication(authToken)))
                .andExpect(status().isOk())
                .andExpect(view().name("profile-page"))
                .andExpect(model().attributeExists("user", "orders", "isLocalUser"));
    }
*/

    @Test
    void updateProfile_shouldSaveAndRedirect() throws Exception {
        User user = mockUser();
        SecurityUser securityUser = mockSecurityUser(user);

        when(authentication.getPrincipal()).thenReturn(securityUser);

        mockMvc.perform(post("/profile/update")
                        .param("fullName.firstName", "Jane")
                        .param("fullName.lastName", "Smith")
                        .param("phone", "987654321")
                        .param("birthDate", "1995-05-05")
                        .principal(authentication))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/profile"));

        verify(userRepository).save(argThat(saved -> 
            saved.getFullName().getFirstName().equals("Jane") &&
            saved.getPhone().equals("987654321")
        ));
    }

    @Test
    void changePassword_shouldSucceed() throws Exception {
        User user = mockUser();
        SecurityUser securityUser = mockSecurityUser(user);

        when(authentication.getPrincipal()).thenReturn(securityUser);
        when(passwordEncoder.matches("oldPass", user.getPassword())).thenReturn(true);
        when(passwordEncoder.encode("newPass")).thenReturn("encodedNewPass");

        mockMvc.perform(post("/profile/change-password")
                        .param("oldPassword", "oldPass")
                        .param("newPassword", "newPass")
                        .param("confirmPassword", "newPass")
                        .principal(authentication))
                .andExpect(status().is3xxRedirection())
                .andExpect(flash().attribute("success", "Пароль успешно изменён"))
                .andExpect(redirectedUrl("/profile"));

        verify(userRepository).save(argThat(saved -> 
            saved.getPassword().equals("encodedNewPass")
        ));
    }

    @Test
    void changePassword_shouldFail_ifOldPasswordIncorrect() throws Exception {
        User user = mockUser();
        SecurityUser securityUser = mockSecurityUser(user);

        when(authentication.getPrincipal()).thenReturn(securityUser);
        when(passwordEncoder.matches("wrongOld", user.getPassword())).thenReturn(false);

        mockMvc.perform(post("/profile/change-password")
                        .param("oldPassword", "wrongOld")
                        .param("newPassword", "newPass")
                        .param("confirmPassword", "newPass")
                        .principal(authentication))
                .andExpect(status().is3xxRedirection())
                .andExpect(flash().attribute("error", "Неверный текущий пароль"))
                .andExpect(redirectedUrl("/profile"));

        verify(userRepository, never()).save(any());
    }

    @Test
    void changePassword_shouldFail_ifNewPasswordsMismatch() throws Exception {
        User user = mockUser();
        SecurityUser securityUser = mockSecurityUser(user);

        when(authentication.getPrincipal()).thenReturn(securityUser);
        when(passwordEncoder.matches("oldPass", user.getPassword())).thenReturn(true);

        mockMvc.perform(post("/profile/change-password")
                        .param("oldPassword", "oldPass")
                        .param("newPassword", "newPass")
                        .param("confirmPassword", "wrongConfirm")
                        .principal(authentication))
                .andExpect(status().is3xxRedirection())
                .andExpect(flash().attribute("error", "Новый пароль и подтверждение не совпадают"))
                .andExpect(redirectedUrl("/profile"));

        verify(userRepository, never()).save(any());
    }
}