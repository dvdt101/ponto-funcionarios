import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { LoginResponse } from '../models/login-response.model';
import { WorkRecord } from '../models/work-record.model';
import { Page } from '../models/page.model';

@Injectable({
  providedIn: 'root'
})
export class ApiService {
  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  login(email: string, password?: string): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.apiUrl}/auth/login`, { email, password });
  }

  checkIn(employeeId: string): Observable<WorkRecord> {
    return this.http.post<WorkRecord>(`${this.apiUrl}/work/checkin`, { employeeId });
  }

  checkOut(employeeId: string): Observable<WorkRecord> {
    return this.http.post<WorkRecord>(`${this.apiUrl}/work/checkout`, { employeeId });
  }

  getStatus(employeeId: string): Observable<WorkRecord> {
    return this.http.get<WorkRecord>(`${this.apiUrl}/work/status/${employeeId}`);
  }

  getRecords(page: number, size: number, employeeName?: string): Observable<Page<WorkRecord>> {
    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());

    if (employeeName) {
      params = params.set('employeeName', employeeName);
    }

    return this.http.get<Page<WorkRecord>>(`${this.apiUrl}/work/list`, { params });
  }
}
