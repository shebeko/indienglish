package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.entity.Source;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface SourceRepository extends Repository<Source, Long> {

    @Query("""
            select s.id, s.name
            from Source s
            """)
    List<SourceDto> getAllDtos();

    Optional<Source> getById(Long id);
}
