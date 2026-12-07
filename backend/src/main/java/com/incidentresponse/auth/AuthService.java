package com.incidentresponse.auth;

import com.incidentresponse.user.User;
import com.incidentresponse.user.UserDto;
import com.incidentresponse.user.UserRepository;
import java.time.Instant;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    public record LoginResult(String token, Instant expiresAt, UserDto user) {}

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final TokenService tokens;
    private final LoginRateLimiter limiter;
    /** Compared against when the name is unknown, so timing does not reveal which names exist. */
    private final String dummyHash;

    public AuthService(UserRepository users, PasswordEncoder encoder, TokenService tokens, LoginRateLimiter limiter) {
        this.users = users;
        this.encoder = encoder;
        this.tokens = tokens;
        this.limiter = limiter;
        this.dummyHash = encoder.encode("not-a-real-password");
    }

    public LoginResult login(String username, String password) {
        String key = username.trim().toLowerCase(Locale.ROOT);
        limiter.checkAllowed(key);

        Optional<User> user = users.findByUsernameIgnoreCaseAndActiveTrue(key);
        boolean passwordMatches = encoder.matches(password, user.map(User::getPasswordHash).orElse(dummyHash));
        if (user.isEmpty() || !passwordMatches) {
            limiter.recordFailure(key);
            throw new BadCredentialsException("Invalid sign-in details");
        }

        limiter.reset(key);
        TokenService.IssuedToken token = tokens.issue(user.get());
        return new LoginResult(token.value(), token.expiresAt(), UserDto.from(user.get()));
    }

    public UserDto currentUser(UUID id) {
        return users.findById(id)
                .filter(User::isActive)
                .map(UserDto::from)
                .orElseThrow(() -> new BadCredentialsException("Unknown user"));
    }
}
