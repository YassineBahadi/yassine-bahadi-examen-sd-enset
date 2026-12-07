import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { BankApiService } from './services/bank-api.service';
import { Beneficiary } from './models/beneficiary';
import { Transfer } from './models/transfer';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class AppComponent implements OnInit {

  activeTab = 'beneficiaries';

  beneficiaries: Beneficiary[] = [];
  transfers: Transfer[] = [];

  message = '';
  chatResponse = '';

  beneficiaryForm = {
    firstName: '',
    lastName: '',
    rib: '',
    personType: 'PHYSICAL' as 'PHYSICAL' | 'LEGAL'
  };

  transferForm = {
    beneficiaryId: '',
    sourceRib: '',
    amount: 0,
    description: '',
    type: 'NORMAL' as 'NORMAL' | 'INSTANT'
  };

  errorMessage = '';
  successMessage = '';

  constructor(private bankApi: BankApiService) {}

  ngOnInit(): void {
    this.loadBeneficiaries();
    this.loadTransfers();
  }

  loadBeneficiaries(): void {
    this.bankApi.getBeneficiaries().subscribe({
      next: data => this.beneficiaries = data,
      error: () => this.showError('Impossible de charger les bénéficiaires.')
    });
  }

  loadTransfers(): void {
    this.bankApi.getTransfers().subscribe({
      next: data => this.transfers = data,
      error: () => this.showError('Impossible de charger les virements.')
    });
  }

  addBeneficiary(): void {
    this.clearMessages();

    this.bankApi.createBeneficiary(this.beneficiaryForm).subscribe({
      next: () => {
        this.showSuccess('Bénéficiaire ajouté avec succès.');
        this.beneficiaryForm = {
          firstName: '',
          lastName: '',
          rib: '',
          personType: 'PHYSICAL'
        };
        this.loadBeneficiaries();
      },
      error: err => this.showError(
        err.error?.message || 'Erreur lors de la création.'
      )
    });
  }

  addTransfer(): void {
    this.clearMessages();

    this.bankApi.createTransfer(this.transferForm).subscribe({
      next: () => {
        this.showSuccess('Virement créé avec succès.');
        this.transferForm = {
          beneficiaryId: '',
          sourceRib: '',
          amount: 0,
          description: '',
          type: 'NORMAL'
        };
        this.loadTransfers();
      },
      error: err => this.showError(
        err.error?.message || 'Erreur lors de la création du virement.'
      )
    });
  }

  changeStatus(transfer: Transfer, status: string): void {
    this.clearMessages();

    this.bankApi.updateTransferStatus(transfer.id, status).subscribe({
      next: () => {
        this.showSuccess('Statut du virement mis à jour.');
        this.loadTransfers();
      },
      error: err => this.showError(
        err.error?.message || 'Impossible de modifier le statut.'
      )
    });
  }

  sendChatMessage(): void {
    if (!this.message.trim()) return;

    const currentMessage = this.message;
    this.message = '';
    this.chatResponse = 'Chargement...';

    this.bankApi.sendMessage(currentMessage).subscribe({
      next: response => {
        this.chatResponse =
          response.response || response.message || JSON.stringify(response);
      },
      error: () => {
        this.chatResponse = 'Impossible de contacter le chatbot.';
      }
    });
  }

  showSuccess(message: string): void {
    this.errorMessage = '';
    this.successMessage = message;
  }

  showError(message: string): void {
    this.successMessage = '';
    this.errorMessage = message;
  }

  clearMessages(): void {
    this.successMessage = '';
    this.errorMessage = '';
  }
}
