package com.epam.rd.autocode.spring.project.oauth2;


import com.epam.rd.autocode.spring.project.model.FullName;
import com.epam.rd.autocode.spring.project.model.User;
import com.epam.rd.autocode.spring.project.model.enums.Role;
import com.epam.rd.autocode.spring.project.repo.UserRepository;
import com.epam.rd.autocode.spring.project.security.SecurityUser;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;

@Slf4j
@Service
@AllArgsConstructor
public class CustomOAuth2UserService extends OidcUserService {

    private final UserRepository userRepository;

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
        OidcUser oidcUser = super.loadUser(userRequest);
        Map<String, Object> attributes = oidcUser.getAttributes();

        String email = (String) attributes.get("email");
        User user = userRepository.findByEmail(email)
                .orElseGet(() -> createUser(attributes));

        return new SecurityUser(user, attributes, oidcUser.getIdToken(), oidcUser.getUserInfo());
    }

    private User createUser(Map<String, Object> attributes) {
        String email = (String) attributes.get("email");
        String firstName = (String) attributes.get("given_name");
        String lastName = (String) attributes.get("family_name");
        String phone = (String) attributes.get("phone_number");
        String birthdate = (String) attributes.get("birthdate");


        FullName fullName = FullName.builder()
                .firstName(firstName != null ? firstName : "Google")
                .lastName(lastName != null ? lastName : "User")
                .middleName(null)
                .build();

        User.UserBuilder builder = User.builder()
                .email(email)
                .fullName(fullName)
                .role(Role.CUSTOMER);

        if (phone != null) {
            builder.phone(phone);
        }

        if (birthdate != null) {
            try {
                builder.birthDate(LocalDate.parse(birthdate));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid birthdate format: " + birthdate);
            }
        }

        return userRepository.save(builder.build());

    }
}