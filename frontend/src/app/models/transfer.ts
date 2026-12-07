export interface Transfer {
  id: string;
  beneficiaryId: string;
  sourceRib: string;
  amount: number;
  description: string;
  date: string;
  type: 'NORMAL' | 'INSTANT';
  status: 'PENDING' | 'EXECUTED' | 'REJECTED' | 'CANCELED';
}

export interface TransferRequest {
  beneficiaryId: string;
  sourceRib: string;
  amount: number;
  description: string;
  type: 'NORMAL' | 'INSTANT';
}
