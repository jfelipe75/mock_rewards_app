package com.rewardsapp.user;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // SELECT 1 FROM users WHERE email = ? LIMIT 1;
    boolean existsByUsername(String username);
    // SELECT 1 FROM users WHERE email = ? LIMIT 1;
    boolean existsByEmail(String email);
    //  SELECT * FROM account WHERE email = ?
    Optional<User> findByEmail(String email);
    // SELECT * FROM account WHERE username = ?
    Optional<User> findByUsername(String username);

}
