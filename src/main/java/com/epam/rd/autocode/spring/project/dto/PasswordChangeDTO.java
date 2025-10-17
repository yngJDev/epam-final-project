package com.epam.rd.autocode.spring.project.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PasswordChangeDTO {
    private String oldPassword;
    private String newPassword;
    private String confirmPassword;

}

