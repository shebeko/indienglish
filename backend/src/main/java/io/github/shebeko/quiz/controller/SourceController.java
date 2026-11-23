package io.github.shebeko.quiz.controller;

import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.service.SourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SourceController {

    private final SourceService sourceService;

    @GetMapping("/sources")
    public List<SourceDto> all() {
        return sourceService.getAll();
    }
}
