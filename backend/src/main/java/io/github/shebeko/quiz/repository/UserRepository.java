package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface UserRepository extends Repository<User, String> {

    @Query("""
            SELECT u
            FROM User u
            LEFT JOIN FETCH u.authorities
            WHERE u.username = :username
            """)
    Optional<User> findByUsername(String username);
}
