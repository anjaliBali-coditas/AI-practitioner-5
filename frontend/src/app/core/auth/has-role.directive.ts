import { Directive, TemplateRef, ViewContainerRef, effect, inject, input } from '@angular/core';
import { Role } from '../models';
import { AuthService } from './auth.service';

/**
 * Shows an element only to some roles: `<button *appHasRole="['COMMANDER', 'RESPONDER']">`.
 * Controls a person may not use are never shown (FR-4). The server enforces the same rules.
 */
@Directive({ selector: '[appHasRole]' })
export class HasRoleDirective {
  private readonly auth = inject(AuthService);
  private readonly template = inject(TemplateRef<unknown>);
  private readonly container = inject(ViewContainerRef);

  readonly appHasRole = input.required<Role[]>();

  constructor() {
    effect(() => {
      const allowed = this.auth.hasRole(...this.appHasRole());
      this.container.clear();
      if (allowed) {
        this.container.createEmbeddedView(this.template);
      }
    });
  }
}
