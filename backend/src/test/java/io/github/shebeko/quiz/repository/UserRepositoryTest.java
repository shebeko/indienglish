package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.annotation.RepositoryTest;
import io.github.shebeko.quiz.entity.Authority;
import io.github.shebeko.quiz.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@RepositoryTest
public class UserRepositoryTest {

    @Autowired
    UserRepository userRepository;

    @Autowired
    TestEntityManager entityManager;

    @BeforeEach
    void createUser() {
        var delAuthority = new Authority();
        delAuthority.setAuthority("DELETE_QUIZZES");
        entityManager.persist(delAuthority);

        User user = new User();
        user.setUsername("test-admin");
        user.setPassword("password");
        user.setEnabled(true);
        user.setAccountNonExpired(true);
        user.setAccountNonLocked(true);
        user.setCredentialsNonExpired(true);
        user.getAuthorities().add(delAuthority);
        entityManager.persist(user);
        entityManager.flush();
        entityManager.clear();
    }

    @Test
    void shouldReturnUserWithAuthorities() {
        Optional<User> user = userRepository.findByUsername("test-admin");
        assertThat(user)
                .isPresent()
                .get()
                .satisfies(foundUser -> {
                    assertThat(foundUser.getUsername()).isEqualTo("test-admin");
                    assertThat(foundUser.getAuthorities())
                            .extracting(Authority::getAuthority)
                            .containsExactly("DELETE_QUIZZES");
                });
    }

    @Test
    void shouldReturnEmptyWhenUserDoesNotExist() {
        Optional<User> user = userRepository.findByUsername("unknown-user");
        assertThat(user).isEmpty();
    }
}
