import { ChangeDetectionStrategy, Component } from '@angular/core';
import { RouterLink } from '@angular/router';

/** The friendly refusal shown when a role may not open a screen (E6). */
@Component({
  selector: 'app-not-allowed',
  imports: [RouterLink],
  changeDetection: ChangeDetectionStrategy.OnPush,
  template: `
    <h1>This isn't available for your role</h1>
    <p class="card">
      Only Commanders and Responders can do this. You can still see everything.
      <a routerLink="/">Back to incidents</a>
    </p>
  `,
})
export class NotAllowed {}
