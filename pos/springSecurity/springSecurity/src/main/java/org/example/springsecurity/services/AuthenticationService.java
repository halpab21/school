package org.example.springsecurity.services;

import io.jsonwebtoken.JwtBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.springsecurity.exceptions.UserAlreadyExistsAuthException;
import org.example.springsecurity.pojos.*;
import org.example.springsecurity.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public JwtAuthResponse singup(SignupRequest request) {
        log.info("Service sign up...");
        // 1. User anlegen - aber prüfen ob schon vorhanden
        //       * user object create
        //       * insert into database

        // generate JWT based in user
        User user = User.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .eMail(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role(Role.USER)
                .build();

        try { // if user isn't storable in DB
            userRepository.save(user);
        } catch (DataIntegrityViolationException e) {
            throw new UserAlreadyExistsAuthException("The mail address is already in use!");
        } catch (Exception e) {
            throw new AuthenticationServiceException("User persist failed");
        }

        // return the token
        String jwt = jwtService.generateToken(user);

        return JwtAuthResponse.builder()
                .token(jwt).build();
    }

    public JwtAuthResponse signin(SigninRequest request) {
        log.info("Service sign in...");

        try {
            User user = userRepository.findUserByEmail(request.email());
            if(passwordEncoder.matches(request.password(), user.getPassword())) {
                String jwt = jwtService.generateToken(user);
                return JwtAuthResponse.builder().token(jwt).build();
            } else {
                return new JwtAuthResponse("Wrong password");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
