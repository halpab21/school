package org.example.springsecurity.exceptions;

import org.springframework.security.core.AuthenticationException;

public class UserAlreadyExistsAuthException extends AuthenticationException {

    public UserAlreadyExistsAuthException(String msg) {
        super(msg);
    }

}
