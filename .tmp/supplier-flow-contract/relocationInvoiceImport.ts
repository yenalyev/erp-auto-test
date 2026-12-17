import api from '@/services/api';

export type InvoiceLineStatus = 'MATCHED' | 'SUGGESTED' | 'UNMATCHED';

export interface InvoiceResourceCandidate {
  resourceId: number;
  name: string;
  unit: string | null;
}

export interface InvoiceParsedLine {
  rowIndex: number;
  rawName: string | null;
  articleCode: string | null;
  accResourceId: string | null;
  unit: string | null;
  unitId: number | null;
  quantity: number | null;
  unitPrice: number | null;
  lineTotal: number | null;
  status: InvoiceLineStatus;
  /** Only for MATCHED. */
  resourceId: number | null;
  resourceCandidates: InvoiceResourceCandidate[] | null;
  accountingName: string | null;
  serialNumbers: string[];
  inventoryNumbers: string[];
  category: string | null;
  categoryId: number | null;
  noSerial: boolean;
  equipmentModelId: number | null;
  equipmentModelName: string | null;
  kit: boolean;
}

export interface InvoiceParseResponse {
  number: string | null;
  date: string | null;
  /** Ready-made note for the relocation. */
  description: string | null;
  columns: Record<string, number> | null;
  lines: InvoiceParsedLine[];
  unrecognizedRows: (string | null)[][] | null;
  sender?: string | null;
  supplierId: number | null;
}

export const relocationInvoiceImportApi = {
  parse: (recipientId: number, file: File) => {
    const body = new FormData();
    body.append('file', file);
    return api
      .post<InvoiceParseResponse>('/relocations/invoice-parse', body, {
        params: { recipientId },
        headers: { 'Content-Type': 'multipart/form-data' },
      })
      .then((res) => res.data);
  },
};
