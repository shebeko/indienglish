package io.github.shebeko.quiz.service;

import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.entity.Source;
import io.github.shebeko.quiz.mapper.SourceMapper;
import io.github.shebeko.quiz.repository.SourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SourceService {

    private final SourceRepository sourceRepository;
    private final SourceMapper sourceMapper;

    public List<SourceDto> getAll() {
        return sourceRepository.getAllDtos();
    }

    @Transactional(readOnly = true)
    public SourceDto getSource(Long sourceId) {
        Source source = sourceRepository.getById(1L).get();
        return sourceMapper.toDto(source);
    }
}
