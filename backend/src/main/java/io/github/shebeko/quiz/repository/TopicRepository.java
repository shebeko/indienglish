package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.dto.api.TopicDto;
import io.github.shebeko.quiz.entity.Topic;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface TopicRepository extends Repository<Topic, Long> {

    Set<Topic> findAllByIdIn(Set<Long> ids);

    Optional<Topic> getById(Long id);

    @Query("""
            select t.id, t.name
            from Topic t
            where t.id = :id
            """)
    Optional<TopicDto> getDtoById(Long id);

    List<TopicDto> getByNameLikeIgnoreCase(String name);

    Optional<TopicDto> getByName(String name);

    List<TopicDto> getAllByMajorIsTrueOrderByNameAsc();

    @Query("""
            select t.id, t.name
            from Topic t
            """)
    List<TopicDto> getAllDtos();
}
