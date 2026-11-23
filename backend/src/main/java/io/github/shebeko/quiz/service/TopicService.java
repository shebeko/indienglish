package io.github.shebeko.quiz.service;

import io.github.shebeko.quiz.dto.api.TopicDto;
import io.github.shebeko.quiz.exception.TopicNotFoundException;
import io.github.shebeko.quiz.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TopicService {

    private final TopicRepository topicRepository;

    public TopicDto getTopic(String name) {
        return topicRepository.getByName(name)
                .orElseThrow(() ->
                        new TopicNotFoundException(String.format("Topic '%s' not found", name)));
    }

    public TopicDto getTopic(Long id) {
        return topicRepository.getDtoById(id)
                .orElseThrow(() ->
                        new TopicNotFoundException(String.format("Topic with id=%d not found", id)));
    }

    public List<TopicDto> getTopicsLike(String name) {
        return topicRepository.getByNameLikeIgnoreCase("%" + name + "%");
    }

    public List<TopicDto> getAllTopics() {
        return topicRepository.getAllDtos();
    }

    public List<TopicDto> getAllMajorTopics() {
        return topicRepository.getAllByMajorIsTrueOrderByNameAsc();
    }
}