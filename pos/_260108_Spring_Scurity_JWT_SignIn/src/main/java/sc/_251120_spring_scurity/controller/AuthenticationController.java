package sc._251120_spring_scurity.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sc._251120_spring_scurity.pojo.SignInRequest;
import sc._251120_spring_scurity.pojo.SignupRequest;
import sc._251120_spring_scurity.service.AuthenticationService;

@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
public class AuthenticationController {

    @Autowired // Todo
    private AuthenticationService authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request){
        log.info("signup ...");

        return ResponseEntity.ok(authenticationService.signup(request));
    }

    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SignInRequest request){
        // your turn :implement the whole pipeline

        return ResponseEntity.ok(authenticationService.signin(request));
    }
}
