package com.incidentresponse.system;

import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/systems")
public class SystemController {

    private final AffectedSystemRepository systems;

    public SystemController(AffectedSystemRepository systems) {
        this.systems = systems;
    }

    /** Systems with owning team and on-call contact (FR-21). Everyone signed in may read them. */
    @GetMapping
    public List<SystemDto> list() {
        return systems.findAllByOrderByNameAsc().stream().map(SystemDto::from).toList();
    }

    public record SystemDto(UUID id, String name, String ownerTeam, String onCallName, String onCallContact) {
        static SystemDto from(AffectedSystem s) {
            return new SystemDto(s.getId(), s.getName(), s.getOwnerTeam(), s.getOnCallName(), s.getOnCallContact());
        }
    }
}
