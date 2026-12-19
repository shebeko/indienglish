package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.annotation.RepositoryTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

@RepositoryTest
public class SourceRepositoryTest {

    @Autowired
    SourceRepository sourceRepository;

    @Test
    void shouldReturnAllSourceDtos() {
        var sources = sourceRepository.getAllDtos();
        assertThat(sources).hasSize(8);
    }
}
