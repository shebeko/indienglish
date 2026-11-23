package io.github.shebeko.quiz.entity;

import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Getter
@Setter
@Table(name = "quizzes")
@SecondaryTable(name = "quiz_picture",
        pkJoinColumns = @PrimaryKeyJoinColumn(name = "quiz_id"))
@SecondaryTable(name = "quiz_stats",
        pkJoinColumns = @PrimaryKeyJoinColumn(name = "quiz_id"))
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "quiz_id")
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "post_id")
    private Long postId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "quiz_options", joinColumns = @JoinColumn(name = "quiz_id"))
    @MapKeyColumn(name = "quiz_option")
    @Column(name = "quiz_value")
    private Map<String, String> options = new HashMap<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "quiz_answers", joinColumns = @JoinColumn(name = "quiz_id"))
    @Column(name = "right_option")
    private Set<String> rightOptions = new HashSet<>();

    @Column(nullable = false)
    private String question;

    @ManyToOne
    @JoinColumn(name = "source_id")
    private Source source;

    @Column
    private String comment;

    @Enumerated(EnumType.STRING)
    private QuizStatus status = QuizStatus.UPLOADED;

    @Column(name = "multiple_choice")
    private boolean multipleChoice;

    @Column(name = "post_date")
    private LocalDateTime postDate;

    @Column(table = "quiz_stats")
    @Basic(fetch = FetchType.LAZY)
    private Integer votes;

    @Column(table = "quiz_stats", name = "right_votes")
    @Basic(fetch = FetchType.LAZY)
    private Integer rightVotes;

    @Column(name = "level")
    @Enumerated(EnumType.STRING)
    private DifficultyLevel difficultyLevel;

    @Basic(fetch = FetchType.LAZY)
    @Column(table = "quiz_picture")
    private byte[] picture;

    @Column(name = "created_at")
    private Instant createdAt;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "categories_quizzes",
            joinColumns = @JoinColumn(name = "quiz_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id"))
    private Set<Category> categories = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "topics_quizzes",
            joinColumns = @JoinColumn(name = "quiz_id"),
            inverseJoinColumns = @JoinColumn(name = "topic_id"))
    private Set<Topic> topics = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "quiz_id")
    private List<QuizEditRecord> records = new ArrayList<>();

    public Quiz(Long postId, String question) {
        this.postId = postId;
        this.question = question;
    }

    public static Quiz forMigration(Long id, Long postId, String question) {
        Quiz quiz = new Quiz(postId, question);
        quiz.id = id;
        return quiz;
    }
}
