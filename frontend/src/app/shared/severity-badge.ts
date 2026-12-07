import { ChangeDetectionStrategy, Component, computed, input } from '@angular/core';
import { SEVERITIES, Severity } from '../core/models';

/** "🔴 SEV1 · Critical": always colour and text together, never colour alone (requirements Section 9). */
@Component({
  selector: 'app-severity-badge',
  changeDetection: ChangeDetectionStrategy.OnPush,
  template: `<span class="badge" [class]="'badge sev-' + severity().toLowerCase()">
    <span aria-hidden="true">{{ info().mark }}</span>
    {{ info().code }} · {{ info().label }}
  </span>`,
  styles: `
    .badge {
      display: inline-flex;
      align-items: center;
      gap: 0.4rem;
      padding: 0.2rem 0.65rem;
      border-radius: 999px;
      border: 2px solid currentColor;
      font-weight: 700;
      font-size: 0.9rem;
      white-space: nowrap;
      color: var(--ink);
    }
    .sev-sev1 { background: var(--sev1-bg); border-color: var(--sev1); }
    .sev-sev2 { background: var(--sev2-bg); border-color: var(--sev2); }
    .sev-sev3 { background: var(--sev3-bg); border-color: var(--sev3); }
    .sev-sev4 { background: var(--sev4-bg); border-color: var(--sev4); }
  `,
})
export class SeverityBadge {
  readonly severity = input.required<Severity>();
  protected readonly info = computed(() => SEVERITIES[this.severity()]);
}
