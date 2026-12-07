import { Routes } from '@angular/router';
import { authGuard, guestGuard, roleGuard } from './core/auth/auth.guard';
import { Shell } from './layout/shell';

export const routes: Routes = [
  {
    path: 'login',
    canActivate: [guestGuard],
    title: 'Sign in · Incident Response',
    loadComponent: () => import('./features/login/login').then((m) => m.Login),
  },
  {
    path: '',
    component: Shell,
    canActivate: [authGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        title: 'Incidents · Incident Response',
        loadComponent: () => import('./features/dashboard/dashboard').then((m) => m.Dashboard),
      },
      {
        path: 'incidents/new',
        title: 'Declare incident · Incident Response',
        canActivate: [roleGuard('COMMANDER', 'RESPONDER')],
        loadComponent: () =>
          import('./features/incidents/declare-placeholder').then((m) => m.DeclarePlaceholder),
      },
      {
        path: 'not-allowed',
        title: 'Not available · Incident Response',
        loadComponent: () => import('./features/not-allowed').then((m) => m.NotAllowed),
      },
    ],
  },
  { path: '**', redirectTo: '' },
];
