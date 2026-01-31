package org.example.springsecurity.exceptions;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(long message) {
        super(String.valueOf(message));
    }
}
