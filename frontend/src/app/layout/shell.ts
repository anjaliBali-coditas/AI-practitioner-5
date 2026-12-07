import { ChangeDetectionStrategy, Component, inject } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
import { AuthService } from '../core/auth/auth.service';

/** The frame around every signed-in screen: who you are, your role, and a one-click sign-out (FR-3). */
@Component({
  selector: 'app-shell',
  imports: [RouterOutlet, RouterLink],
  changeDetection: ChangeDetectionStrategy.OnPush,
  template: `
    <a class="skip-link" href="#main">Skip to content</a>
    <header class="topbar">
      <a routerLink="/" class="brand">Incident Response</a>
      @if (auth.user(); as user) {
        <div class="who">
          <span class="who-text"
            ><strong>{{ user.displayName }}</strong> · {{ user.roleLabel }}</span
          >
          <button type="button" class="btn btn-quiet" (click)="auth.logout()">Sign out</button>
        </div>
      }
    </header>
    <main id="main" class="page" tabindex="-1">
      <router-outlet />
    </main>
  `,
  styles: `
    .topbar {
      display: flex;
      align-items: center;
      justify-content: space-between;
      gap: 1rem;
      padding: 0.75rem 1.25rem;
      background: var(--ink);
      color: #fff;
    }
    .brand { color: #fff; font-weight: 700; font-size: 1.1rem; text-decoration: none; }
    .who { display: flex; align-items: center; gap: 0.75rem; flex-wrap: wrap; justify-content: flex-end; }
    .who .btn-quiet { color: #fff; border-color: #fff; }
    .skip-link { position: absolute; left: -999px; }
    .skip-link:focus { left: 0.5rem; top: 0.5rem; background: #fff; padding: 0.5rem; z-index: 10; }
    .page { max-width: 72rem; margin: 0 auto; padding: 1.25rem; outline: none; }
  `,
})
export class Shell {
  protected readonly auth = inject(AuthService);
}
