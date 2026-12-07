package com.incidentresponse.auth;

import com.incidentresponse.config.AppProperties;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

/**
 * Locks a sign-in name for a while after too many wrong passwords.
 * Kept in memory, so with several server instances each one counts on its own;
 * move the counters to shared storage if the app is ever scaled out.
 */
@Component
public class LoginRateLimiter {

    private final int maxFailures;
    private final java.time.Duration lockout;
    private final Clock clock;
    private final ConcurrentHashMap<String, Deque<Instant>> failures = new ConcurrentHashMap<>();

    public LoginRateLimiter(AppProperties props, Clock clock) {
        this.maxFailures = props.security().login().maxFailures();
        this.lockout = props.security().login().lockout();
        this.clock = clock;
    }

    public void checkAllowed(String key) {
        Deque<Instant> recent = failures.get(key);
        if (recent == null) {
            return;
        }
        synchronized (recent) {
            prune(recent);
            if (recent.size() >= maxFailures) {
                throw new TooManyAttemptsException();
            }
        }
    }

    public void recordFailure(String key) {
        Deque<Instant> recent = failures.computeIfAbsent(key, k -> new ArrayDeque<>());
        synchronized (recent) {
            prune(recent);
            recent.addLast(clock.instant());
        }
    }

    public void reset(String key) {
        failures.remove(key);
    }

    private void prune(Deque<Instant> recent) {
        Instant cutoff = clock.instant().minus(lockout);
        while (!recent.isEmpty() && recent.peekFirst().isBefore(cutoff)) {
            recent.removeFirst();
        }
    }
}
