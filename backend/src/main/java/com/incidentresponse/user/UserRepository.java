package com.incidentresponse.user;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByUsernameIgnoreCaseAndActiveTrue(String username);

    List<User> findAllByActiveTrueOrderByDisplayNameAsc();
}
