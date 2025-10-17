package com.epam.rd.autocode.spring.project.exception;

public class InvalidDataException extends BaseException {
    public InvalidDataException(String statusCode, String statusMessage) {
        super(statusCode, statusMessage);
    }
}
