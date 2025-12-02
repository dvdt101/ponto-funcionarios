import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { EmployeeDashboardComponent } from './components/employee-dashboard/employee-dashboard.component';
import { AdminDashboardComponent } from './components/admin-dashboard/admin-dashboard.component';
import { SelectionComponent } from './components/selection/selection.component';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'selection', component: SelectionComponent, canActivate: [authGuard], data: { roles: ['ADMIN'] } },
  { path: 'dashboard', component: EmployeeDashboardComponent, canActivate: [authGuard], data: { roles: ['ADMIN', 'EMPLOYEE'] } },
  { path: 'admin', component: AdminDashboardComponent, canActivate: [authGuard], data: { roles: ['ADMIN'] } }
];
