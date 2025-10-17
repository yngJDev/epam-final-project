package com.epam.rd.autocode.spring.project;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class TestMain {
    public static void main(String[] args) {
        System.out.println(new BCryptPasswordEncoder().encode("pas123"));
    }

}
