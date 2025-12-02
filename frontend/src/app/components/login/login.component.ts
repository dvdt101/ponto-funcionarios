import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { LoginResponse } from '../../models/login-response.model';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.component.html'
})
export class LoginComponent implements OnInit {
  email: string = '';
  password: string = '';

  constructor(private apiService: ApiService, private router: Router) {}

  ngOnInit() {
    localStorage.removeItem('user');
  }

  onSubmit() {
    if (this.email && this.password) {
      this.apiService.login(this.email, this.password).subscribe({
        next: (response) => {
          localStorage.setItem('user', JSON.stringify(response));
          if (response.role === 'ADMIN') {
            this.router.navigate(['/selection']);
          } else {
            this.router.navigate(['/dashboard']);
          }
        },
        error: (err) => {
            console.error('Login failed', err);
            alert('Falha no login: Credenciais inválidas');
        }
      });
    }
  }
}
