package com.incidentresponse.system;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

/** A part of the product that can be affected by an incident, with its owning team and on-call contact. */
@Entity
@Table(name = "systems")
public class AffectedSystem {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "owner_team", nullable = false, length = 100)
    private String ownerTeam;

    @Column(name = "on_call_name", length = 100)
    private String onCallName;

    @Column(name = "on_call_contact", length = 200)
    private String onCallContact;

    protected AffectedSystem() {
        // for JPA
    }

    public AffectedSystem(String name, String ownerTeam, String onCallName, String onCallContact) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.ownerTeam = ownerTeam;
        this.onCallName = onCallName;
        this.onCallContact = onCallContact;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getOwnerTeam() { return ownerTeam; }
    public String getOnCallName() { return onCallName; }
    public String getOnCallContact() { return onCallContact; }
}
