package sc._251120_spring_scurity.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import sc._251120_spring_scurity.pojo.Role;
import sc._251120_spring_scurity.pojo.User;

@Component
@Slf4j
@RequiredArgsConstructor
public class InitDbAppRunner implements ApplicationRunner {

    private final UserRepository userRepository;
    //private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); // ohne @Bean in SecurityConfig
    private final PasswordEncoder passwordEncoder; // mit @Bean in SecurityConfig
    @Override
    public void run(ApplicationArguments args) throws Exception {
        // your turn: generate a Admin user by default
        log.info("Runner starts: InitDbAppRunner: run()");

        User admin = User.builder()
                .eMail("admin@example.com")
        //        .password("adminadmin") // dont do this
                .password(passwordEncoder.encode("adminadmin"))
                .role(Role.ADMIN)
                .firstName("")
                .lastName("")
                .build();

        userRepository.save(admin);

        log.info("Runner ends: InitDbAppRunner: admin created()");
    }
}
