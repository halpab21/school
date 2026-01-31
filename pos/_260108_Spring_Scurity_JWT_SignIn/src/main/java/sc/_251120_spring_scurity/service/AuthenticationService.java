package sc._251120_spring_scurity.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.NotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import sc._251120_spring_scurity.exception.UserAlreadyExistsAuthException;
import sc._251120_spring_scurity.exception.UserNotFoundException;
import sc._251120_spring_scurity.pojo.*;
import sc._251120_spring_scurity.repository.UserRepository;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationService {
    @Autowired // because there is no @RequiredArgsConstructor
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationManager authenticationManager;

    public JwtAuthResponse signup(SignupRequest request){
        log.info("Service sign up ...");
        // 1. user anlegen - aber prüfen ob schon vorhanden.
        //   + user object create
        //   + insert into DB
        User user = User.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .eMail(request.email()) // unique
                .password(passwordEncoder.encode(request.password()))
                .role(Role.USER)
                .build();


        try { //if user isnt storeable in DB
            userRepository.save(user);
        } catch (DataIntegrityViolationException e){
            log.info("Mail exists");
            throw new UserAlreadyExistsAuthException("The mail adresse is already in use!");
        } catch (Exception e) {
            log.info("DB failed");
            throw new AuthenticationServiceException("User persist failed");
        }

        // generate JWT token based on user
        String jwt = jwtService.generateToken(user);

        // return the token
        log.info(jwt);
        return JwtAuthResponse.builder()
                .token(jwt)
                .build();
    }

    public JwtAuthResponse signin(SignInRequest request){
        log.info("start sign in ...");

        /*
        Authentication contains:
        * Principal -> username
        * Credentials -> password (cleartext)
        * Status authenticated -> false
        * DTO für die Zugangsdaten

         */
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken( // spring boot
                        request.username(),
                        request.password()
                )
        );

        String jwt = jwtService.generateToken((User)authentication.getPrincipal());

        // return the token
        log.info(jwt);
        return JwtAuthResponse.builder()
                .token(jwt)
                .build();
    }
}
