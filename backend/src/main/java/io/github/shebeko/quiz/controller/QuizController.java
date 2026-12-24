package io.github.shebeko.quiz.controller;

import io.github.shebeko.quiz.dto.api.QuizCardDto;
import io.github.shebeko.quiz.dto.api.QuizEditDto;
import io.github.shebeko.quiz.dto.api.QuizUpdateRequest;
import io.github.shebeko.quiz.enums.QuizStatus;
import io.github.shebeko.quiz.service.QuizService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @GetMapping(value = "/{id}/picture", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> loadPicture(@PathVariable("id") Long quizId) {
        byte[] picture = quizService.loadPicture(quizId);
        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(picture);
    }

    @GetMapping(value = "/{id}")
    public QuizEditDto getQuiz(@PathVariable("id") Long quizId) {
        return quizService.getQuiz(quizId);
    }

    @GetMapping
    public List<QuizCardDto> all(@RequestParam(required = false) QuizStatus status,
                                 @RequestParam(required = false) String searchText) {
        return quizService.getAllQuizzes(status, searchText);
    }

    @PatchMapping("/{id}")
    public QuizEditDto update(@PathVariable Long id, @Valid @RequestBody QuizUpdateRequest request) {
        return quizService.update(id, request);
    }
}
