package sc._251120_spring_scurity.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

@Slf4j
public class UserAuthenticationProvider implements AuthenticationProvider {

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        log.info("UserAuthenticationProvider.authenticate");

        return null;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return false;
    }
}
