package com.epam.rd.autocode.spring.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO{

    private String id;
    private String firstName;
    private String lastName;
    private String middleName;
    private String password;
    private String number;
    private String email;
    private String role;
    private LocalDate birthDay;
    private BigDecimal balance;

}
