package com.incidentresponse.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.Duration;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

/** All application settings, checked at start-up so a bad configuration fails fast. */
@Validated
@ConfigurationProperties(prefix = "app")
public record AppProperties(
        @Valid @NotNull Security security,
        @DefaultValue Cors cors,
        @DefaultValue Demo demo) {

    public record Security(@Valid @NotNull Jwt jwt, @DefaultValue Login login) {}

    /** The secret signs sign-in tokens. It must be long and must come from the environment in production. */
    public record Jwt(
            @NotBlank @Size(min = 32, message = "app.security.jwt.secret must be at least 32 characters") String secret,
            @DefaultValue("8h") Duration expiry) {}

    /** Slows down password guessing (requirements E31: no hint about which part was wrong). */
    public record Login(
            @DefaultValue("5") int maxFailures,
            @DefaultValue("15m") Duration lockout) {}

    public record Cors(@DefaultValue("http://localhost:4200") List<String> allowedOrigins) {}

    /** Demo sign-ins (requirements Section 10). Only used when the "demo" profile is active. */
    public record Demo(@DefaultValue("demo1234") String password) {}
}
