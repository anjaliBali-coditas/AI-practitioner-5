import { HttpErrorResponse } from '@angular/common/http';
import { Problem } from './models';

/** Turns any failed request into a calm, plain sentence the person can act on (E21, E31). */
export function problemMessage(error: unknown): string {
  if (error instanceof HttpErrorResponse) {
    if (error.status === 0) {
      return 'Not sent. We could not reach the server. Check your connection and try again.';
    }
    const problem = error.error as Problem | null;
    if (problem?.detail) {
      return problem.detail;
    }
  }
  return 'Something went wrong. Please try again.';
}
