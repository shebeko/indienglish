package io.github.shebeko.quiz.controller;

import io.github.shebeko.quiz.dto.api.TopicDto;
import io.github.shebeko.quiz.service.TopicService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TopicController {

    private final TopicService topicService;

    @GetMapping(path = "/topic", params = "name")
    public TopicDto topic(@RequestParam String name) {
        return topicService.getTopic(name);
    }

    @GetMapping("topic/{id}")
    public TopicDto topicById(@PathVariable("id") long topicId) {
        return topicService.getTopic(topicId);
    }

    @GetMapping(path = "/topic", params = "like")
    public List<TopicDto> topics(@RequestParam String like) {
        return topicService.getTopicsLike(like);
    }

    @GetMapping("/topics")
    public List<TopicDto> all() {
        return topicService.getAllTopics();
    }

    @GetMapping("/major_topics")
    public List<TopicDto> majors() {
        return topicService.getAllMajorTopics();
    }
}