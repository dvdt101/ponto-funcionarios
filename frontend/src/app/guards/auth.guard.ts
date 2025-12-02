import { inject } from '@angular/core';
import { Router, CanActivateFn } from '@angular/router';
import { LoginResponse } from '../models/login-response.model';

export const authGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);
  const userStr = localStorage.getItem('user');

  if (userStr) {
    const user: LoginResponse = JSON.parse(userStr);
    const expectedRoles = route.data['roles'] as Array<string>;

    if (expectedRoles && expectedRoles.length > 0) {
      if (expectedRoles.includes(user.role)) {
        return true;
      } else {
        // Role not authorized, redirect to home based on role
        if (user.role === 'EMPLOYEE') {
            return router.createUrlTree(['/dashboard']);
        } else {
            return router.createUrlTree(['/selection']);
        }
      }
    }
    return true;
  }

  // Redirect to login page
  return router.createUrlTree(['/login']);
};
