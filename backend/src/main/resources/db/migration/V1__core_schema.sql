-- Core schema for the Incident Response App (requirements Section 6).
-- Portable SQL: runs on PostgreSQL (production) and H2 in PostgreSQL mode (dev/test).
-- Nothing is ever deleted (requirements Section 2): content rows carry withdrawn_* columns
-- and every edit keeps the original in entry_revisions.

CREATE TABLE users (
    id            UUID                     NOT NULL PRIMARY KEY,
    username      VARCHAR(50)              NOT NULL,
    display_name  VARCHAR(100)             NOT NULL,
    password_hash VARCHAR(100)             NOT NULL,
    role          VARCHAR(20)              NOT NULL,
    active        BOOLEAN                  NOT NULL DEFAULT TRUE,
    created_at    TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT uq_users_username UNIQUE (username),
    CONSTRAINT ck_users_role CHECK (role IN ('COMMANDER', 'RESPONDER', 'VIEWER'))
);

CREATE TABLE systems (
    id              UUID         NOT NULL PRIMARY KEY,
    name            VARCHAR(100) NOT NULL,
    owner_team      VARCHAR(100) NOT NULL,
    on_call_name    VARCHAR(100),
    on_call_contact VARCHAR(200),
    CONSTRAINT uq_systems_name UNIQUE (name)
);

CREATE TABLE incidents (
    id                UUID                     NOT NULL PRIMARY KEY,
    title             VARCHAR(120)             NOT NULL,
    description       VARCHAR(2000)            NOT NULL,
    severity          VARCHAR(10)              NOT NULL,
    highest_severity  VARCHAR(10)              NOT NULL,
    status            VARCHAR(20)              NOT NULL,
    customer_impact   VARCHAR(500),
    reported_by       UUID                     NOT NULL REFERENCES users (id),
    declared_at       TIMESTAMP WITH TIME ZONE NOT NULL,
    resolved_at       TIMESTAMP WITH TIME ZONE,
    reopen_count      INTEGER                  NOT NULL DEFAULT 0,
    next_update_due   TIMESTAMP WITH TIME ZONE,
    version           BIGINT                   NOT NULL DEFAULT 0,
    updated_at        TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT ck_incidents_severity CHECK (severity IN ('SEV1', 'SEV2', 'SEV3', 'SEV4')),
    CONSTRAINT ck_incidents_highest CHECK (highest_severity IN ('SEV1', 'SEV2', 'SEV3', 'SEV4')),
    CONSTRAINT ck_incidents_status CHECK (status IN ('INVESTIGATING', 'IDENTIFIED', 'MONITORING', 'RESOLVED'))
);
CREATE INDEX ix_incidents_status ON incidents (status, severity);

CREATE TABLE incident_systems (
    incident_id UUID NOT NULL REFERENCES incidents (id),
    system_id   UUID NOT NULL REFERENCES systems (id),
    PRIMARY KEY (incident_id, system_id)
);

-- Who holds which job on one incident (Commander, Communications lead, Scribe, Responder).
CREATE TABLE incident_roles (
    id          UUID                     NOT NULL PRIMARY KEY,
    incident_id UUID                     NOT NULL REFERENCES incidents (id),
    role        VARCHAR(20)              NOT NULL,
    user_id     UUID                     NOT NULL REFERENCES users (id),
    assigned_by UUID                     NOT NULL REFERENCES users (id),
    assigned_at TIMESTAMP WITH TIME ZONE NOT NULL,
    ended_at    TIMESTAMP WITH TIME ZONE,
    CONSTRAINT ck_incident_roles_role CHECK (role IN ('COMMANDER', 'COMMS_LEAD', 'SCRIBE', 'RESPONDER'))
);
CREATE INDEX ix_incident_roles_incident ON incident_roles (incident_id);

CREATE TABLE updates (
    id                 UUID                     NOT NULL PRIMARY KEY,
    incident_id        UUID                     NOT NULL REFERENCES incidents (id),
    author_id          UUID                     NOT NULL REFERENCES users (id),
    body               VARCHAR(2000)            NOT NULL,
    status_at_post     VARCHAR(20)              NOT NULL,
    severity_at_post   VARCHAR(10)              NOT NULL,
    assistant_drafted  BOOLEAN                  NOT NULL DEFAULT FALSE,
    posted_at          TIMESTAMP WITH TIME ZONE NOT NULL,
    withdrawn_by       UUID REFERENCES users (id),
    withdrawn_at       TIMESTAMP WITH TIME ZONE
);
CREATE INDEX ix_updates_incident ON updates (incident_id, posted_at);

CREATE TABLE notes (
    id           UUID                     NOT NULL PRIMARY KEY,
    incident_id  UUID                     NOT NULL REFERENCES incidents (id),
    author_id    UUID                     NOT NULL REFERENCES users (id),
    body         VARCHAR(2000)            NOT NULL,
    created_at   TIMESTAMP WITH TIME ZONE NOT NULL,
    withdrawn_by UUID REFERENCES users (id),
    withdrawn_at TIMESTAMP WITH TIME ZONE
);
CREATE INDEX ix_notes_incident ON notes (incident_id, created_at);

CREATE TABLE actions (
    id                 UUID                     NOT NULL PRIMARY KEY,
    incident_id        UUID                     NOT NULL REFERENCES incidents (id),
    title              VARCHAR(200)             NOT NULL,
    owner_id           UUID REFERENCES users (id),
    priority           VARCHAR(10)              NOT NULL,
    due_at             TIMESTAMP WITH TIME ZONE,
    action_type        VARCHAR(20)              NOT NULL,
    status             VARCHAR(20)              NOT NULL,
    created_by         UUID                     NOT NULL REFERENCES users (id),
    created_at         TIMESTAMP WITH TIME ZONE NOT NULL,
    status_changed_at  TIMESTAMP WITH TIME ZONE NOT NULL,
    withdrawn_by       UUID REFERENCES users (id),
    withdrawn_at       TIMESTAMP WITH TIME ZONE,
    CONSTRAINT ck_actions_priority CHECK (priority IN ('HIGH', 'MEDIUM', 'LOW')),
    CONSTRAINT ck_actions_type CHECK (action_type IN ('INCIDENT_ACTION', 'FOLLOW_UP')),
    CONSTRAINT ck_actions_status CHECK (status IN ('TO_DO', 'IN_PROGRESS', 'DONE'))
);
CREATE INDEX ix_actions_incident ON actions (incident_id, action_type, status);

-- The append-only record of everything that happens (Module 03). No update, no delete.
CREATE TABLE timeline_entries (
    id          UUID                     NOT NULL PRIMARY KEY,
    incident_id UUID                     NOT NULL REFERENCES incidents (id),
    occurred_at TIMESTAMP WITH TIME ZONE NOT NULL,
    actor_id    UUID REFERENCES users (id),
    entry_type  VARCHAR(40)              NOT NULL,
    message     VARCHAR(1000)            NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL
);
CREATE INDEX ix_timeline_incident ON timeline_entries (incident_id, occurred_at);

-- Keeps the original text whenever something is edited, so "the original stays viewable".
CREATE TABLE entry_revisions (
    id          UUID                     NOT NULL PRIMARY KEY,
    entity_type VARCHAR(20)              NOT NULL,
    entity_id   UUID                     NOT NULL,
    body        VARCHAR(3000)            NOT NULL,
    edited_by   UUID                     NOT NULL REFERENCES users (id),
    edited_at   TIMESTAMP WITH TIME ZONE NOT NULL
);
CREATE INDEX ix_revisions_entity ON entry_revisions (entity_type, entity_id, edited_at);

CREATE TABLE writeups (
    id                UUID                     NOT NULL PRIMARY KEY,
    incident_id       UUID                     NOT NULL REFERENCES incidents (id),
    summary           VARCHAR(3000),
    root_cause        VARCHAR(3000),
    customer_impact   VARCHAR(3000),
    went_well         VARCHAR(3000),
    could_be_better   VARCHAR(3000),
    status            VARCHAR(10)              NOT NULL,
    updated_by        UUID                     NOT NULL REFERENCES users (id),
    updated_at        TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT uq_writeups_incident UNIQUE (incident_id),
    CONSTRAINT ck_writeups_status CHECK (status IN ('DRAFT', 'FINAL'))
);

-- One row per use of an assistant skill, accepted or not (Module 15).
CREATE TABLE skill_use_records (
    id          UUID                     NOT NULL PRIMARY KEY,
    incident_id UUID REFERENCES incidents (id),
    user_id     UUID                     NOT NULL REFERENCES users (id),
    skill       VARCHAR(40)              NOT NULL,
    variant     VARCHAR(30),
    accepted    BOOLEAN                  NOT NULL DEFAULT FALSE,
    used_at     TIMESTAMP WITH TIME ZONE NOT NULL
);
CREATE INDEX ix_skill_use_incident ON skill_use_records (incident_id, used_at);
