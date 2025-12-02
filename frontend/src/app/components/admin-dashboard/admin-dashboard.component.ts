
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { WorkRecord } from '../../models/work-record.model';
import { Page } from '../../models/page.model';
import { FormsModule } from '@angular/forms';

import { Router } from '@angular/router';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-dashboard.component.html'
})
export class AdminDashboardComponent implements OnInit {
  records: WorkRecord[] = [];
  page = 0;
  size = 10;
  filterName = '';
  last = false;

  constructor(private apiService: ApiService, private router: Router) {}

  ngOnInit() {
    this.loadRecords();
  }

  logout() {
    localStorage.removeItem('user');
    this.router.navigate(['/login']);
  }

  loadRecords() {
    this.apiService.getRecords(this.page, this.size, this.filterName).subscribe({
      next: (data: Page<WorkRecord>) => {
        this.records = data.content;
        this.last = data.last;
      },
      error: (err) => console.error('Failed to load records', err)
    });
  }

  nextPage() {
    if (!this.last) {
      this.page++;
      this.loadRecords();
    }
  }

  prevPage() {
    if (this.page > 0) {
      this.page--;
      this.loadRecords();
    }
  }

  formatDuration(minutes: number | undefined): string {
    if (!minutes) return '-';
    const h = Math.floor(minutes / 60);
    const m = minutes % 60;
    if (h > 0) {
      return `${h}h ${m}m`;
    }
    return `${m}m`;
  }
}
