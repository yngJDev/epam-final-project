package com.epam.rd.autocode.spring.project.oauth2;

import com.epam.rd.autocode.spring.project.model.User;
import com.epam.rd.autocode.spring.project.security.JwtService;
import com.epam.rd.autocode.spring.project.security.SecurityUser;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@AllArgsConstructor
public class OAuth2LoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtService jwtService;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException {
        SecurityUser user = (SecurityUser) authentication.getPrincipal();
        String jwt = jwtService.generateAccessToken(extractPayload(user));
        response.addCookie(buildCookie(jwt));
        response.sendRedirect("/profile");
    }

    private Cookie buildCookie(String jwt) {
        Cookie jwtCookie = new Cookie("accessToken", jwt);
        jwtCookie.setHttpOnly(true);
        jwtCookie.setPath("/");
        jwtCookie.setMaxAge(((int) Duration.ofMinutes(30).getSeconds()));
        return jwtCookie;
    }

    private Map<String, Object> extractPayload(SecurityUser principal) {
        User user = principal.getUser();
        return Map.of(
                "id", user.getId(),
                "email", user.getEmail(),
                "role", user.getRole(),
                "firstName", user.getFullName() != null ? user.getFullName().getFirstName() : "",
                "lastName", user.getFullName() != null ? user.getFullName().getLastName() : ""
        );
    }

}
