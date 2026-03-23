import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { JsonPipe } from '@angular/common';
import { CashoutService } from './services/cashout';

@Component({
  selector: 'app-root',
  imports: [FormsModule, JsonPipe],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  private cashoutService = inject(CashoutService);

  consultaData = {
    strIdentificador01: '',
    strIdentificador02: '',
    strIdentificador03: '',
    dblCashAmount: 10,
    strCurrency: '320'
  };

  pagoData = {
    strIdentificador01: '',
    strIdentificador02: '',
    strIdentificador03: '',
    dblCashAmount: 10,
    strCurrency: '320',
    strPin: '',
    strAutorizationCode: ''
  };

  consultaResponse: any = null;
  pagoResponse: any = null;
  transacciones: any[] = [];

  hacerConsulta() {
    this.cashoutService.consulta(this.consultaData).subscribe((response: any) => {
      this.consultaResponse = response;
      this.pagoData.strAutorizationCode = response.strAutorizationCode || '';
    });
  }

  hacerPago() {
    this.cashoutService.pago(this.pagoData).subscribe((response: any) => {
      this.pagoResponse = response;
    });
  }

  cargarTransacciones() {
    this.cashoutService.transacciones().subscribe((response: any) => {
      this.transacciones = response;
    });
  }
}