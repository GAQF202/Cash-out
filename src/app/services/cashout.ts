import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class CashoutService {
  private http = inject(HttpClient);
  private apiUrl = 'http://localhost:8080/api';

  consulta(data: any) {
    return this.http.post(`${this.apiUrl}/consulta`, data);
  }

  pago(data: any) {
    return this.http.post(`${this.apiUrl}/pago`, data);
  }

  transacciones() {
    return this.http.get(`${this.apiUrl}/transacciones`);
  }
}