import { HttpClient } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import { Observable, tap } from 'rxjs';
import { environment } from '../../../environments/environment';
import { LoginResponse, Role, User } from '../models';

const STORAGE_KEY = 'incident-app.session';

interface StoredSession {
  token: string;
  expiresAt: string;
  user: User;
}

/**
 * Who is signed in and what role they have (FR-1 to FR-4).
 * The session lives in sessionStorage, so each browser tab is its own sign-in; two people can be
 * signed in side by side in two windows, and closing the tab signs the person out.
 */
@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly http = inject(HttpClient);
  private readonly router = inject(Router);

  private readonly session = signal<StoredSession | null>(this.read());

  readonly user = computed(() => this.session()?.user ?? null);
  readonly role = computed<Role | null>(() => this.session()?.user.role ?? null);
  readonly isAuthenticated = computed(() => this.session() !== null);

  get token(): string | null {
    return this.session()?.token ?? null;
  }

  login(username: string, password: string): Observable<LoginResponse> {
    return this.http
      .post<LoginResponse>(`${environment.apiBaseUrl}/auth/login`, { username, password })
      .pipe(
        tap((response) => {
          const session: StoredSession = {
            token: response.token,
            expiresAt: response.expiresAt,
            user: response.user,
          };
          sessionStorage.setItem(STORAGE_KEY, JSON.stringify(session));
          this.session.set(session);
        }),
      );
  }

  /** One click (FR-3). `expired` shows a friendly note on the sign-in page (E20). */
  logout(reason?: 'expired'): void {
    sessionStorage.removeItem(STORAGE_KEY);
    this.session.set(null);
    void this.router.navigate(['/login'], { queryParams: reason ? { reason } : {} });
  }

  hasRole(...roles: Role[]): boolean {
    const current = this.role();
    return current !== null && roles.includes(current);
  }

  private read(): StoredSession | null {
    try {
      const raw = sessionStorage.getItem(STORAGE_KEY);
      if (!raw) {
        return null;
      }
      const stored = JSON.parse(raw) as StoredSession;
      if (!stored.token || !stored.user || Date.parse(stored.expiresAt) <= Date.now()) {
        sessionStorage.removeItem(STORAGE_KEY);
        return null;
      }
      return stored;
    } catch {
      sessionStorage.removeItem(STORAGE_KEY);
      return null;
    }
  }
}
