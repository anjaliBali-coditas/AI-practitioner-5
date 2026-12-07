import { ChangeDetectionStrategy, Component } from '@angular/core';
import { RouterLink } from '@angular/router';

/** Placeholder for Module 05 (Declare Incident). Already guarded: Viewers cannot reach it (E6). */
@Component({
  selector: 'app-declare-placeholder',
  imports: [RouterLink],
  changeDetection: ChangeDetectionStrategy.OnPush,
  template: `
    <h1>Declare incident</h1>
    <p class="card">This screen is built in Module 05. <a routerLink="/">Back to incidents</a></p>
  `,
})
export class DeclarePlaceholder {}
