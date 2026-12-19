package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.annotation.RepositoryTest;
import io.github.shebeko.quiz.dto.api.TopicDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

@RepositoryTest
public class TopicRepositoryTest {

    @Autowired
    TopicRepository topicRepository;

    @Test
    void shouldReturnTopicDtoById() {
        var dto = topicRepository.getDtoById(20L);
        assertThat(dto)
                .isPresent()
                .get()
                .isEqualTo(new TopicDto(20L, "Food"));
    }

    @Test
    void shouldReturnEmptyWhenTopicDoesNotExist() {
        var dto = topicRepository.getDtoById(1_000_000L);
        assertThat(dto).isEmpty();
    }

    @Test
    void shouldReturnTopicByNameInAnyCase() {
        var dto = topicRepository.getByNameLikeIgnoreCase("%sport%");
        assertThat(dto)
                .hasSize(3)
                .extracting(TopicDto::name)
                .containsExactlyInAnyOrder("Transport", "Sport and leisure", "Competitive sport");
    }

    @Test
    void shouldReturnTopicByName() {
        var dto = topicRepository.getByName("Food");
        assertThat(dto)
                .isPresent()
                .get()
                .isEqualTo(new TopicDto(20L, "Food"));
    }

    @Test
    void shouldReturnEmptyWhenTopicNameDoesNotExist() {
        var dto = topicRepository.getByName("Unknown topic");
        assertThat(dto).isEmpty();
    }

    @Test
    void shouldReturnMajorTopicsSortedByName() {
        var topics = topicRepository.getAllByMajorIsTrueOrderByNameAsc();
        assertThat(topics)
                .hasSize(14)
                .extracting(TopicDto::name)
                .containsExactly(
                        "Basic concepts",
                        "Communication and technology",
                        "Complaining and protesting",
                        "Daily life",
                        "Education and study",
                        "Functional language",
                        "IN THE NEWS",
                        "Learning",
                        "Leisure and entertainment",
                        "People",
                        "Social issues",
                        "The world around us",
                        "Tourism",
                        "Work and business"
                );
    }

    @Test
    void shouldReturnAllTopicDtos() {
        var topics = topicRepository.getAllDtos();
        assertThat(topics).hasSize(92);
    }
}
