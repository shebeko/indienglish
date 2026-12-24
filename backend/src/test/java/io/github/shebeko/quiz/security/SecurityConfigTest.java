package io.github.shebeko.quiz.security;

import io.github.shebeko.quiz.config.SecurityConfig;
import io.github.shebeko.quiz.controller.AuthController;
import io.github.shebeko.quiz.controller.CategoryController;
import io.github.shebeko.quiz.controller.LoginController;
import io.github.shebeko.quiz.controller.QuizController;
import io.github.shebeko.quiz.service.CategoryService;
import io.github.shebeko.quiz.service.QuizService;
import io.github.shebeko.quiz.service.auth.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@WebMvcTest(controllers = {LoginController.class, AuthController.class,
        QuizController.class, CategoryController.class})
@Import(SecurityConfig.class)
public class SecurityConfigTest {

    @Autowired
    MockMvcTester mvc;

    @MockitoBean
    LoginService loginService;
    @MockitoBean
    QuizService quizService;
    @MockitoBean
    CategoryService categoryService;

    private static final String QUIZ_PATCH_REQUEST = """
             {
                 "categoryIds": [1, 2],
                 "topicIds": [],
                 "sourceId": null,
                 "status": "ON_EDIT",
                 "comment": "test"
             }
            """;

    @Test
    void shouldAllowUnauthenticatedLoginRequest() {
        assertThat(mvc.post().uri("/api/login")
                .contentType("application/json")
                .content("""
                        {
                            "username": "test",
                            "password": "password"
                        }
                        """))
                .hasStatusOk();
        verify(loginService).login(eq("test"), eq("password"),
                any(HttpServletRequest.class), any(HttpServletResponse.class)
        );
    }

    @Test
    void shouldReturnUnauthorizedForUnauthenticatedUser() {
        assertThat(mvc.get().uri("/api/auth/me"))
                .hasStatus(HttpStatus.UNAUTHORIZED);
        assertThat(mvc.get().uri("/api/quizzes"))
                .hasStatus(HttpStatus.UNAUTHORIZED);
        assertThat(mvc.get().uri("/api/quizzes/1"))
                .hasStatus(HttpStatus.UNAUTHORIZED);
        assertThat(mvc.patch().uri("/api/quizzes/1")
                .contentType("application/json")
                .content(QUIZ_PATCH_REQUEST))
                .hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    @WithMockUser
    void shouldReturnOkForAuthenticatedUser() {
        assertThat(mvc.get().uri("/api/auth/me"))
                .hasStatusOk();
    }

    @Test
    @WithMockUser(username = "random_user", authorities = "RANDOM_AUTHORITY")
    void shouldReturnForbiddenForUserWithInsufficientAuthorities() {
        assertThat(mvc.get().uri("/api/quizzes"))
                .hasStatus(HttpStatus.FORBIDDEN);
        assertThat(mvc.get().uri("/api/quizzes/1"))
                .hasStatus(HttpStatus.FORBIDDEN);
        assertThat(mvc.patch().uri("/api/quizzes/1")
                .contentType("application/json")
                .content(QUIZ_PATCH_REQUEST))
                .hasStatus(HttpStatus.FORBIDDEN);
    }

    @Test
    @WithMockUser(username = "test_viewer", authorities = "VIEW_QUIZZES")
    void shouldAllowUserWithViewQuizzesAuthorityAccessToQuizzes() {
        assertThat(mvc.get().uri("/api/quizzes"))
                .hasStatusOk();
        assertThat(mvc.get().uri("/api/quizzes/1"))
                .hasStatusOk();

        verify(quizService).getAllQuizzes(null, null);
        verify(quizService).getQuiz(1L);
    }

    @Test
    @WithMockUser(username = "test_viewer", authorities = "VIEW_QUIZZES")
    void shouldNotAllowUserWithViewQuizzesAuthorityToUpdateQuiz() {
        assertThat(mvc.patch().uri("/api/quizzes/1")
                .contentType("application/json")
                .content(QUIZ_PATCH_REQUEST)).hasStatus(HttpStatus.FORBIDDEN);
    }

    @Test
    @WithMockUser(username = "test_editor", authorities = "EDIT_QUIZZES")
    void shouldAllowUserWithEditQuizzesAuthorityToUpdateQuiz() {
        assertThat(mvc.patch().uri("/api/quizzes/1")
                .contentType("application/json")
                .content(QUIZ_PATCH_REQUEST))
                .hasStatusOk();
    }

    @Test
    @WithMockUser(username = "test_editor", authorities = "EDIT_QUIZZES")
    void shouldNotAllowUserWithEditQuizzesAuthorityToViewQuizzes() {
        assertThat(mvc.get().uri("/api/quizzes/1"))
                .hasStatus(HttpStatus.FORBIDDEN);
        assertThat(mvc.get().uri("/api/quizzes"))
                .hasStatus(HttpStatus.FORBIDDEN);
    }

    @Test
    void shouldAllowUnauthenticatedAccessToCategories() {
        assertThat(mvc.get().uri("/api/root_categories"))
                .hasStatusOk();
        verify(categoryService).getRootCategories();
    }
}
