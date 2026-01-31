package org.example.springsecurity.pojos;

public record SigninRequest(
        String email,
        String password
) {
}
