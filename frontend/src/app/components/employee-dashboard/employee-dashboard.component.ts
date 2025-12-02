import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { WorkRecord } from '../../models/work-record.model';
import { LoginResponse } from '../../models/login-response.model';
import { Router } from '@angular/router';

@Component({
  selector: 'app-employee-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './employee-dashboard.component.html'
})
export class EmployeeDashboardComponent implements OnInit {
  user: LoginResponse | null = null;
  currentStatus: WorkRecord | null = null;
  lastRecord: WorkRecord | null = null;

  constructor(private apiService: ApiService, private router: Router) {}

  ngOnInit() {
    const userStr = localStorage.getItem('user');
    if (userStr) {
      this.user = JSON.parse(userStr);
      if (this.user) {
        this.loadStatus();
      }
    } else {
      this.router.navigate(['/login']);
    }
  }

  loadStatus() {
    if (!this.user) return;
    this.apiService.getStatus(this.user.id).subscribe({
      next: (status) => {
        this.currentStatus = status;
      },
      error: (err) => {
        if (err.status !== 404) {
          console.error('Failed to load status', err);
        }
      }
    });
  }

  checkIn() {
    if (!this.user) return;
    this.apiService.checkIn(this.user.id).subscribe({
      next: (record) => {
        this.currentStatus = record;
      },
      error: (err) => console.error('Failed to check in', err)
    });
  }

  checkOut() {
    if (!this.user) return;
    this.apiService.checkOut(this.user.id).subscribe({
      next: (record) => {
        this.currentStatus = null;
        this.lastRecord = record;
      },
      error: (err) => console.error('Failed to check out', err)
    });
  }

  formatDuration(minutes: number | undefined): string {
    if (!minutes) return '0m';
    const h = Math.floor(minutes / 60);
    const m = minutes % 60;
    if (h > 0) {
      return `${h}h ${m}m`;
    }
    return `${m}m`;
  }

  logout() {
    localStorage.removeItem('user');
    this.router.navigate(['/login']);
  }
}
