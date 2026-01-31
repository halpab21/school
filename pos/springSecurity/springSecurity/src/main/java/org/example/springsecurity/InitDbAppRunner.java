package org.example.springsecurity;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.springsecurity.pojos.Role;
import org.example.springsecurity.pojos.User;
import org.example.springsecurity.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class InitDbAppRunner implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.info("Runner starts");

        User admin = User.builder()
                .eMail("admin@example.com")
                //.password("adminadmin") // don't do this
                .password(passwordEncoder.encode("adminadmin"))
                .role(Role.ADMIN)
                .firstName("")
                .lastName("").build();

        userRepository.save(admin);

        log.info("Runner ended");
    }
}
