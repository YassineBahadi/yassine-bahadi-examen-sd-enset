export interface Beneficiary {
  id: string;
  firstName: string;
  lastName: string;
  rib: string;
  personType: 'PHYSICAL' | 'LEGAL';
}

export interface BeneficiaryRequest {
  firstName: string;
  lastName: string;
  rib: string;
  personType: 'PHYSICAL' | 'LEGAL';
}
