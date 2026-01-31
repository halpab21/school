package org.example.springsecurity.repositories;

import org.example.springsecurity.pojos.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u WHERE :email=u.eMail")
    public User findUserByEmail(@Param("email") String email);
}
