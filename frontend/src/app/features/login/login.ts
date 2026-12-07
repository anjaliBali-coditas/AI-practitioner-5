import { ChangeDetectionStrategy, Component, inject, input, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environment';
import { AuthService } from '../../core/auth/auth.service';
import { problemMessage } from '../../core/problem';

@Component({
  selector: 'app-login',
  imports: [ReactiveFormsModule],
  changeDetection: ChangeDetectionStrategy.OnPush,
  template: `
    <main class="login">
      <h1>Incident Response</h1>
      <p class="lead">Sign in to coordinate, communicate and document an incident.</p>

      @if (reason() === 'expired') {
        <p class="notice" role="status">Your sign-in has ended. Please sign in again.</p>
      }

      <form [formGroup]="form" (ngSubmit)="submit()" novalidate class="card">
        <div class="field">
          <label for="username">User name</label>
          <input id="username" formControlName="username" autocomplete="username" autofocus />
          @if (showError('username')) {
            <p class="error" role="alert">Please enter your user name.</p>
          }
        </div>
        <div class="field">
          <label for="password">Password</label>
          <input id="password" type="password" formControlName="password" autocomplete="current-password" />
          @if (showError('password')) {
            <p class="error" role="alert">Please enter your password.</p>
          }
        </div>

        @if (failure(); as message) {
          <p class="error" role="alert">{{ message }}</p>
        }

        <button type="submit" class="btn btn-primary" [disabled]="busy()">
          {{ busy() ? 'Signing in…' : 'Sign in' }}
        </button>
      </form>

      @if (showDemo) {
        <aside class="card demo" aria-label="Demo sign-ins">
          <h2>Demo sign-ins</h2>
          <p>For demonstration only. Password for all: <code>demo1234</code></p>
          <ul>
            <li><code>priya</code> or <code>arjun</code>: Incident Commander</li>
            <li><code>meera</code> or <code>karan</code>: Responder</li>
            <li><code>neha</code>: Viewer (read-only)</li>
          </ul>
        </aside>
      }
    </main>
  `,
  styles: `
    .login { max-width: 26rem; margin: 3rem auto; padding: 0 1rem; }
    h1 { margin-bottom: 0.25rem; }
    .lead { margin-top: 0; color: var(--ink-soft); }
    .demo h2 { font-size: 1rem; margin-top: 0; }
    .demo ul { padding-left: 1.2rem; margin-bottom: 0; }
    .notice { background: var(--sev4-bg); border: 2px solid var(--sev4); padding: 0.6rem 0.8rem; border-radius: 0.5rem; }
  `,
})
export class Login {
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);

  /** Bound from the `?reason=` address parameter. */
  readonly reason = input<string>();

  protected readonly showDemo = environment.showDemoLogins;
  protected readonly busy = signal(false);
  protected readonly failure = signal<string | null>(null);
  protected readonly form = inject(FormBuilder).nonNullable.group({
    username: ['', [Validators.required, Validators.maxLength(50)]],
    password: ['', [Validators.required, Validators.maxLength(200)]],
  });

  protected showError(name: 'username' | 'password'): boolean {
    const control = this.form.controls[name];
    return control.invalid && (control.touched || control.dirty);
  }

  protected submit(): void {
    this.failure.set(null);
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.busy.set(true);
    const { username, password } = this.form.getRawValue();
    this.auth.login(username.trim(), password).subscribe({
      next: () => void this.router.navigateByUrl('/'),
      error: (error: unknown) => {
        this.busy.set(false);
        this.failure.set(problemMessage(error));
      },
    });
  }
}
