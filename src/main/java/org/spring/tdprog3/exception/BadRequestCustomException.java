package org.spring.tdprog3.exception;

public class BadRequestCustomException extends RuntimeException{
    public BadRequestCustomException(String message) {
        super(message);
    }
}
