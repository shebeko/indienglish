package io.github.shebeko.quiz.controller;

import io.github.shebeko.quiz.dto.LoginRequest;
import io.github.shebeko.quiz.service.auth.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    @PostMapping
    public void authenticate(@RequestBody LoginRequest loginRequest, HttpServletRequest httpRequest, HttpServletResponse httpResponse) {
        loginService.login(loginRequest.username(), loginRequest.password(), httpRequest, httpResponse);
    }
}
