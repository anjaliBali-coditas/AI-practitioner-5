import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { Role } from '../models';
import { AuthService } from './auth.service';

/** Only signed-in people may open a screen; everyone else goes to sign-in. */
export const authGuard: CanActivateFn = () => {
  const auth = inject(AuthService);
  return auth.isAuthenticated() ? true : inject(Router).createUrlTree(['/login']);
};

/**
 * Restricts a screen to some roles, for example `canActivate: [roleGuard('COMMANDER', 'RESPONDER')]`.
 * This only improves the experience: the server refuses forbidden actions on its own (FR-4, E6).
 */
export function roleGuard(...roles: Role[]): CanActivateFn {
  return () => {
    const auth = inject(AuthService);
    if (!auth.isAuthenticated()) {
      return inject(Router).createUrlTree(['/login']);
    }
    return auth.hasRole(...roles) ? true : inject(Router).createUrlTree(['/not-allowed']);
  };
}

/** The sign-in page is skipped when someone is already signed in. */
export const guestGuard: CanActivateFn = () => {
  const auth = inject(AuthService);
  return auth.isAuthenticated() ? inject(Router).createUrlTree(['/']) : true;
};
