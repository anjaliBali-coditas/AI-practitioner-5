package com.incidentresponse.user;

/** Account roles (requirements Section 3.1). The name is also the authority checked on the server. */
public enum Role {
    COMMANDER("Incident Commander"),
    RESPONDER("Responder"),
    VIEWER("Viewer");

    private final String label;

    Role(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
