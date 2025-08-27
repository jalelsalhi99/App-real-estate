import { CanActivateFn } from '@angular/router';

export const noAuthGuard: CanActivateFn = () => {
  if (typeof window !== 'undefined' && window.localStorage.getItem('userId')) {
    window.location.href = '/';
    return false;
  }
  return true;
};
