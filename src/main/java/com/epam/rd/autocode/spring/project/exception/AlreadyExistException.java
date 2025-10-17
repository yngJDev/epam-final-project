package com.epam.rd.autocode.spring.project.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.CONFLICT)
public class AlreadyExistException extends RuntimeException {

    private final String resource;
    private final String value;

    public AlreadyExistException(Class<?> clazz, String param) {
        super("%s [%s] already exists".formatted(clazz.getSimpleName(), param));
        this.resource = clazz.getSimpleName();
        this.value = param;
    }
}
