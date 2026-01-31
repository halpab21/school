package org.example.springsecurity;


import lombok.extern.slf4j.Slf4j;
import org.example.springsecurity.pojos.SigninRequest;
import org.example.springsecurity.pojos.SignupRequest;
import org.example.springsecurity.services.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthenticationController {
    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@RequestBody SignupRequest request) {
        log.info("signup....");

        return ResponseEntity.ok(authenticationService.singup(request));
    }

    @PostMapping("/signin")
    public ResponseEntity<?> singIn(@RequestBody SigninRequest request) {
        log.info("singin....");
        return ResponseEntity.ok(authenticationService.signin(request));
    }
}
