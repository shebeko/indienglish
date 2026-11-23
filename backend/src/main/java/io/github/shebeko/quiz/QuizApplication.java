package io.github.shebeko.quiz;

import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.entity.Source;
import io.github.shebeko.quiz.mapper.SourceMapper;
import io.github.shebeko.quiz.repository.SourceRepository;
import io.github.shebeko.quiz.service.SourceService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class QuizApplication {

    static void main(String[] args) {
        SpringApplication.run(QuizApplication.class, args);
    }

    @Bean
    CommandLineRunner run() {
        return (args) -> {
            /*String pswd = "12345";
            String encoded = passwordEncoder.encode(pswd);
            System.out.println(encoded);*/
        };
    }
}
