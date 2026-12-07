import { ChangeDetectionStrategy, Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { HasRoleDirective } from '../../core/auth/has-role.directive';

/**
 * Module 04 (Incident Dashboard) starts here. For now it shows the friendly empty state (E36)
 * and the role-aware "Declare incident" button (FR-10); the incident lists arrive with that module.
 */
@Component({
  selector: 'app-dashboard',
  imports: [RouterLink, HasRoleDirective],
  changeDetection: ChangeDetectionStrategy.OnPush,
  template: `
    <div class="row">
      <h1>Incidents</h1>
      <a *appHasRole="['COMMANDER', 'RESPONDER']" routerLink="/incidents/new" class="btn btn-primary">
        Declare incident
      </a>
    </div>

    <section aria-labelledby="active-heading" class="card empty">
      <h2 id="active-heading">Active incidents</h2>
      <p>No active incidents 🎉</p>
    </section>

    <section aria-labelledby="past-heading" class="card empty">
      <h2 id="past-heading">Past incidents</h2>
      <p>Resolved incidents will appear here.</p>
    </section>
  `,
  styles: `
    .row { display: flex; align-items: center; justify-content: space-between; gap: 1rem; flex-wrap: wrap; }
    .empty h2 { margin-top: 0; font-size: 1.1rem; }
    .empty p { margin-bottom: 0; color: var(--ink-soft); }
  `,
})
export class Dashboard {}
