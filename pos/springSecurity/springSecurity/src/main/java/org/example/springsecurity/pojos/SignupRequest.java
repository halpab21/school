package org.example.springsecurity.pojos;

public record SignupRequest(
        String firstName,
        String lastName,
        String email,
        String password
) {
}
