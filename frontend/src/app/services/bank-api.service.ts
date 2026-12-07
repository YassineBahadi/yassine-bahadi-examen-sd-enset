import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import {
  Beneficiary,
  BeneficiaryRequest
} from '../models/beneficiary';

import {
  Transfer,
  TransferRequest
} from '../models/transfer';

@Injectable({
  providedIn: 'root'
})
export class BankApiService {

  private readonly API_URL = 'http://localhost:8888/api';

  constructor(private http: HttpClient) {}

  // Beneficiaries

  getBeneficiaries(): Observable<Beneficiary[]> {
    return this.http.get<Beneficiary[]>(
      `${this.API_URL}/beneficiaries`
    );
  }

  createBeneficiary(
    beneficiary: BeneficiaryRequest
  ): Observable<Beneficiary> {
    return this.http.post<Beneficiary>(
      `${this.API_URL}/beneficiaries`,
      beneficiary
    );
  }

  // Transfers

  getTransfers(): Observable<Transfer[]> {
    return this.http.get<Transfer[]>(
      `${this.API_URL}/transfers`
    );
  }

  createTransfer(
    transfer: TransferRequest
  ): Observable<Transfer> {
    return this.http.post<Transfer>(
      `${this.API_URL}/transfers`,
      transfer
    );
  }

  updateTransferStatus(
    id: string,
    status: string
  ): Observable<Transfer> {
    return this.http.put<Transfer>(
      `${this.API_URL}/transfers/${id}/status?status=${status}`,
      {}
    );
  }

  // Chatbot

  sendMessage(message: string): Observable<any> {
    return this.http.post(
      `${this.API_URL}/chat`,
      { message }
    );
  }
}
