package com.epam.rd.autocode.spring.project.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.NOT_FOUND)
public class NotFoundException extends RuntimeException {

    private final String resource;
    private final String value;

    public NotFoundException(Class<?> clazz, String param) {
        super("%s [%s] not found".formatted(clazz.getSimpleName(), param));
        this.resource = clazz.getSimpleName();
        this.value = param;
    }
}
