package io.github.shebeko.quiz.controller;

import io.github.shebeko.quiz.dto.api.session.*;
import io.github.shebeko.quiz.service.QuizSessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/quiz-sessions")
@RequiredArgsConstructor
public class QuizSessionController {

    private final QuizSessionService sessionService;

    @PostMapping
    public ResponseEntity<QuizSessionResponseDto> createQuizSession(@Valid @RequestBody CreateQuizSessionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sessionService.createSession(request));
    }

    @GetMapping("/{sessionUuid}")
    public QuizSessionSummaryDto getQuizSessionSummary(@PathVariable("sessionUuid") UUID sessionUuid) {
        return sessionService.getSessionSummary(sessionUuid);
    }

    @GetMapping("/{sessionUuid}/quizzes")
    public QuizSessionQuestionDto getQuizSessionQuestion(@PathVariable("sessionUuid") UUID sessionUuid, @RequestParam("position") int position) {
        return sessionService.getSessionQuestion(sessionUuid, position);
    }

    @PatchMapping("/{sessionUuid}/quizzes/{position}/answer")
    public ResponseEntity<Void> saveAnswer(@PathVariable("sessionUuid") UUID sessionUuid, @PathVariable("position") int questionOrder, @Valid @RequestBody SaveQuizAnswerRequest request) {
        sessionService.saveAnswer(sessionUuid, questionOrder, request.selectedOptions());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{sessionUuid}/unanswered")
    public QuizSessionUnansweredResponse unanswered(@PathVariable("sessionUuid") UUID sessionUuid) {
        return sessionService.unansweredPositions(sessionUuid);
    }

    @PostMapping("/{sessionUuid}/complete")
    public ResponseEntity<Void> finishSession(@PathVariable("sessionUuid") UUID sessionUuid, @Valid @RequestBody FinishQuizSessionRequest request) {
        sessionService.finishSession(sessionUuid, request);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{sessionUuid}/results")
    public QuizSessionResultDto getSessionResults(@PathVariable("sessionUuid") UUID sessionUuid) {
        return sessionService.getSessionResults(sessionUuid);
    }
}
