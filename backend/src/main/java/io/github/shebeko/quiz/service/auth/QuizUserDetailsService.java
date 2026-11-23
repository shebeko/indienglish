package io.github.shebeko.quiz.service.auth;

import io.github.shebeko.quiz.entity.Authority;
import io.github.shebeko.quiz.entity.User;
import io.github.shebeko.quiz.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuizUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).
                orElseThrow(() -> new UsernameNotFoundException("User '%s' not found".formatted(username)));
        return org.springframework.security.core.userdetails.User.withUsername(user.getUsername()).
                password(user.getPassword()).
                authorities(user.getAuthorities().stream().
                        map(Authority::getAuthority).
                        toArray(String[]::new)).
                accountExpired(!user.isAccountNonExpired()).
                accountLocked(!user.isAccountNonLocked()).
                credentialsExpired(!user.isCredentialsNonExpired()).
                disabled(!user.isEnabled()).build();
    }
}
