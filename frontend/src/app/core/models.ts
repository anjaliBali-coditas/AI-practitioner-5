/**
 * The shared vocabulary of the app (requirements Section 4 and Module 01).
 * Every screen takes severity wording, colours and role names from here, never re-types them.
 */

export type Role = 'COMMANDER' | 'RESPONDER' | 'VIEWER';

export interface User {
  id: string;
  username: string;
  displayName: string;
  role: Role;
  roleLabel: string;
}

export interface LoginResponse {
  token: string;
  tokenType: string;
  expiresAt: string;
  user: User;
}

export type Severity = 'SEV1' | 'SEV2' | 'SEV3' | 'SEV4';

export interface SeverityInfo {
  code: Severity;
  label: string;
  /** Colour mark that is always shown together with the text label, never on its own. */
  mark: string;
  definition: string;
}

export const SEVERITIES: Readonly<Record<Severity, SeverityInfo>> = {
  SEV1: {
    code: 'SEV1',
    label: 'Critical',
    mark: '🔴',
    definition: 'Whole service or most customers down, data loss or a security breach. All hands.',
  },
  SEV2: {
    code: 'SEV2',
    label: 'Major',
    mark: '🟠',
    definition: 'An important feature is down or badly degraded for many customers.',
  },
  SEV3: {
    code: 'SEV3',
    label: 'Minor',
    mark: '🟡',
    definition: 'Limited impact, or a workaround exists.',
  },
  SEV4: {
    code: 'SEV4',
    label: 'Low',
    mark: '🔵',
    definition: 'Little or no customer impact (cosmetic, internal only).',
  },
};

export type IncidentStatus = 'INVESTIGATING' | 'IDENTIFIED' | 'MONITORING' | 'RESOLVED';

/** In the order an incident normally moves through them. */
export const STATUS_STEPS: ReadonlyArray<{ code: IncidentStatus; label: string; meaning: string }> = [
  { code: 'INVESTIGATING', label: 'Investigating', meaning: "Something is wrong; we're finding out what." },
  { code: 'IDENTIFIED', label: 'Identified', meaning: 'We know the cause and are fixing it.' },
  { code: 'MONITORING', label: 'Monitoring', meaning: 'Fix applied; watching to make sure it holds.' },
  { code: 'RESOLVED', label: 'Resolved', meaning: 'Confirmed fixed.' },
];

/** Plain-language error body returned by the API (RFC 7807). */
export interface Problem {
  title?: string;
  detail?: string;
  status?: number;
  requestId?: string;
  fields?: Array<{ field: string; message: string }>;
}
