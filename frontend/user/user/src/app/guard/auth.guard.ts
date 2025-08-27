import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';

export const authGuard: CanActivateFn = (route, state) => {
  if (typeof window === 'undefined' || typeof localStorage === 'undefined') return false;
  let userId: string | null = null;
  try {
    userId = localStorage.getItem('userId');
  } catch (e) {
    userId = null;
  }
  if (userId) {
    return true;
  } else {
    const router = inject(Router);
    return router.createUrlTree(['/signin']);
  }
};
