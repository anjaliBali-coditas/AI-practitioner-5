package com.incidentresponse.demo;

import com.incidentresponse.config.AppProperties;
import com.incidentresponse.system.AffectedSystem;
import com.incidentresponse.system.AffectedSystemRepository;
import com.incidentresponse.user.Role;
import com.incidentresponse.user.User;
import com.incidentresponse.user.UserRepository;
import java.time.Clock;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Loads the demo people and systems (requirements Section 10) on first start.
 * Runs only with the "demo" profile and refuses to start together with "prod".
 * All people and contact details are fictional.
 */
@Component
@Profile("demo")
public class DemoDataSeeder implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoDataSeeder.class);

    private final UserRepository users;
    private final AffectedSystemRepository systems;
    private final PasswordEncoder encoder;
    private final AppProperties props;
    private final Clock clock;

    public DemoDataSeeder(UserRepository users, AffectedSystemRepository systems, PasswordEncoder encoder,
                          AppProperties props, Clock clock, Environment environment) {
        if (environment.acceptsProfiles(Profiles.of("prod"))) {
            throw new IllegalStateException("The demo profile must never be active together with prod.");
        }
        this.users = users;
        this.systems = systems;
        this.encoder = encoder;
        this.props = props;
        this.clock = clock;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (users.count() == 0) {
            String hash = encoder.encode(props.demo().password());
            users.saveAll(List.of(
                    new User("priya", "Priya Nair", hash, Role.COMMANDER, clock.instant()),
                    new User("arjun", "Arjun Mehta", hash, Role.COMMANDER, clock.instant()),
                    new User("meera", "Meera Iyer", hash, Role.RESPONDER, clock.instant()),
                    new User("karan", "Karan Shah", hash, Role.RESPONDER, clock.instant()),
                    new User("neha", "Neha Kapoor", hash, Role.VIEWER, clock.instant())));
            log.info("Demo users created (sign in with the first name, for example 'priya').");
        }
        if (systems.count() == 0) {
            systems.saveAll(List.of(
                    new AffectedSystem("Payments", "Payments Team", "Dev Patel", "dev.patel@example.com · +91 90000 00001"),
                    new AffectedSystem("Login/Accounts", "Identity Team", "Isha Rao", "isha.rao@example.com · +91 90000 00002"),
                    new AffectedSystem("Search", "Discovery Team", "Vikram Das", "vikram.das@example.com · +91 90000 00003"),
                    new AffectedSystem("Notifications", "Messaging Team", "Anita Joshi", "anita.joshi@example.com · +91 90000 00004"),
                    new AffectedSystem("Database/Storage", "Platform Team", "Rohan Gupta", "rohan.gupta@example.com · +91 90000 00005"),
                    new AffectedSystem("Website/Frontend", "Web Team", "Sana Khan", "sana.khan@example.com · +91 90000 00006")));
            log.info("Demo systems created.");
        }
    }
}
