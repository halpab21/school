package sc._251120_spring_scurity.exception;

import org.springframework.security.core.AuthenticationException;

public class UserAlreadyExistsAuthException extends AuthenticationException {
    public UserAlreadyExistsAuthException(String msg){
        super(msg);
    }
}
