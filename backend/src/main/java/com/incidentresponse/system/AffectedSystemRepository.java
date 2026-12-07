package com.incidentresponse.system;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AffectedSystemRepository extends JpaRepository<AffectedSystem, UUID> {

    List<AffectedSystem> findAllByOrderByNameAsc();
}
