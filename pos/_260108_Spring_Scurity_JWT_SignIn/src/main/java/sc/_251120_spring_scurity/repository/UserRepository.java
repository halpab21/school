package sc._251120_spring_scurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sc._251120_spring_scurity.pojo.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByeMail(String mail);
}
