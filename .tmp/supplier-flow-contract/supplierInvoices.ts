import api from '@/services/api';
import { type PageResponse, type SimpleResponse } from '@/types/api';
import { type InvoiceParseResponse } from '@/api/relocationInvoiceImport';

export type SupplierInvoiceStatus = 'DRAFT' | 'ENTERED' | 'CLOSED' | 'CANCELLED';
export type SupplierInvoiceLineKind = 'RESOURCE' | 'EQUIPMENT' | 'UNKNOWN';
export type SupplierInvoiceOperation =
  | 'EDIT'
  | 'EDIT_LINES'
  | 'IDENTIFY'
  | 'DELETE'
  | 'ENTER'
  | 'MATCH'
  | 'CLOSE'
  | 'REOPEN'
  | 'CANCEL';
export type SupplierInvoiceCloseBlock = 'FORBIDDEN' | 'NOT_READY' | 'RECEIPT_ACCESS';
export type SupplierInvoiceAction =
  | 'CREATED'
  | 'ENTERED'
  | 'UPDATED'
  | 'FILE_ADDED'
  | 'FILE_REMOVED'
  | 'MATCH_ADDED'
  | 'MATCH_REMOVED'
  | 'CLOSED'
  | 'REOPENED'
  | 'CANCELLED'
  | 'LINE_ITEM_CHANGED'
  | 'LINE_ADDED'
  | 'LINE_REMOVED'
  | 'PART_RECEIVED'
  | 'PART_CANCELLED';
export type SupplierInvoiceAttention =
  | 'NEEDS_IDENTIFICATION'
  | 'AWAITING_MATCH'
  | 'KIT_INCOMPLETE'
  | 'AWAITING_GOODS'
  | 'READY';
export type SupplierInvoiceSuggestionBasis = 'SERIAL' | 'RESOURCE' | 'MODEL' | 'NAME' | 'CONFLICT';
export type ReceiptDocumentStatus = 'NONE' | 'PARTIAL' | 'COVERED' | 'OPTIONAL';

export interface SupplierInvoiceUnitNumbers {
  serialNumber: string | null;
  inventoryNumber: string | null;
}

export interface SupplierInvoiceLineRequest {
  id?: number | null;
  kind: SupplierInvoiceLineKind;
  resourceId?: number | null;
  equipmentModelId?: number | null;
  accResourceId?: string | null;
  amount: number;
  unitPrice?: number | null;
  units?: SupplierInvoiceUnitNumbers[];
}

export interface SupplierInvoiceRequest {
  supplierId: number | null;
  number: string;
  documentDate: string | null;
  comment?: string | null;
  serviceIds: number[];
  lines: SupplierInvoiceLineRequest[];
  sourceRelocationId?: number | null;
  enter?: boolean;
  version?: number | null;
}

export interface SupplierInvoiceMatch {
  id: number;
  lineId: number;
  relocationId: number;
  recipient: SimpleResponse;
  date: string | null;
  batchId: string | null;
  batchName: string | null;
  equipmentId: number | null;
  inventoryNumber: string | null;
  amount: number;
  receiptReceived: number | null;
  receiptCovered: number | null;
}

export interface SupplierInvoiceLine {
  id: number;
  position: number;
  kind: SupplierInvoiceLineKind;
  resourceId: number | null;
  equipmentModelId: number | null;
  itemName: string;
  unit: string | null;
  accResourceId: string | null;
  amount: number;
  unitPrice: number | null;
  matched: number;
  matches: SupplierInvoiceMatch[];
  units: SupplierInvoiceLineUnit[];
}

export interface SupplierInvoiceLineUnit extends SupplierInvoiceUnitNumbers {
  matchedEquipmentId: number | null;
}

export interface SupplierInvoiceAttentionEntry {
  kind: SupplierInvoiceAttention;
  lineIds: number[];
}

export interface SupplierInvoiceKitIssue {
  relocationId: number;
  kitId: number;
  inventoryNumber: string | null;
  serialNumber: string | null;
  missingParts: string[];
}

export interface SupplierInvoiceReview {
  ready: boolean;
  attention: SupplierInvoiceAttentionEntry[];
  incompleteKits: SupplierInvoiceKitIssue[];
}

export interface SupplierInvoiceSourceReceipt {
  relocationId: number;
  date: string | null;
  documentStatus: ReceiptDocumentStatus | null;
}

export interface SupplierInvoiceFile {
  id: number;
  name: string;
  contentType: string | null;
  createdAt: string | null;
  createdBy: string | null;
}

export interface SupplierInvoiceResponse {
  id: number;
  supplier: SimpleResponse;
  number: string;
  documentDate: string;
  status: SupplierInvoiceStatus;
  comment: string | null;
  services: SimpleResponse[];
  lines: SupplierInvoiceLine[];
  files: SupplierInvoiceFile[];
  declared: number;
  matched: number;
  unit: string | null;
  awaitingGoods: boolean;
  closedAt: string | null;
  closedBy: string | null;
  cancelledAt: string | null;
  cancelledBy: string | null;
  createdAt: string | null;
  createdBy: string | null;
  version: number;
  operations: SupplierInvoiceOperation[];
  closeBlockedBy: SupplierInvoiceCloseBlock | null;
  reopened: boolean;
  sourceReceipt: SupplierInvoiceSourceReceipt | null;
  review: SupplierInvoiceReview;
}

export interface SupplierInvoiceListItem {
  id: number;
  number: string;
  documentDate: string;
  supplier: SimpleResponse;
  services: SimpleResponse[];
  status: SupplierInvoiceStatus;
  lineCount: number;
  matchedLineCount: number;
  declared: number;
  matched: number;
  unit: string | null;
  awaitingGoods: boolean;
  attention: SupplierInvoiceAttention | null;
}

export interface SupplierInvoicePage {
  content: SupplierInvoiceListItem[];
  page: PageResponse;
}

export interface SupplierInvoiceListParams {
  page: number;
  size: number;
  sort?: string[];
  search?: string;
  statuses?: SupplierInvoiceStatus[];
  supplierIds?: number[];
  serviceIds?: number[];
  dateFrom?: string;
  dateTo?: string;
}

export interface SupplierInvoiceDuplicateFound {
  id: number;
  number: string;
  documentDate: string;
  status: SupplierInvoiceStatus;
}

export interface SupplierInvoiceDuplicate {
  exists: boolean;
  id: number | null;
  number: string | null;
  invoices: SupplierInvoiceDuplicateFound[];
}

export interface SupplierInvoiceSuggestionLine {
  key: string;
  lineId?: number | null;
  kind: SupplierInvoiceLineKind;
  resourceId?: number | null;
  equipmentModelId?: number | null;
  accResourceId?: string | null;
  outstanding: number;
  units?: SupplierInvoiceUnitNumbers[];
}

export interface SupplierInvoiceSuggestionEntry {
  lineKey: string;
  basis: SupplierInvoiceSuggestionBasis;
  kind: SupplierInvoiceLineKind;
  resourceId: number | null;
  equipmentModelId: number | null;
  itemName: string;
  unit: string | null;
  batchId: string | null;
  batchName: string | null;
  accResourceId: string | null;
  equipmentId: number | null;
  serialNumber: string | null;
  inventoryNumber: string | null;
  kit: boolean;
  available: number;
}

export interface SupplierInvoiceSuggestionReceipt {
  relocationId: number;
  date: string | null;
  recipient: SimpleResponse;
  invoiceNumber: string | null;
  entries: SupplierInvoiceSuggestionEntry[];
}

export interface SupplierInvoiceLineItemRequest {
  kind: SupplierInvoiceLineKind;
  resourceId?: number | null;
  equipmentModelId?: number | null;
}

export interface ReceiptInvoiceRequest {
  invoiceId?: number | null;
  number?: string | null;
  documentDate?: string | null;
  serviceIds?: number[];
  lines?: SupplierInvoiceLineRequest[];
}

export interface SupplierInvoiceEvent {
  id: number;
  at: string;
  by: string | null;
  action: SupplierInvoiceAction;
  details: Record<string, unknown> | null;
  reason: string | null;
}

export interface SupplierInvoiceCandidate {
  relocationId: number;
  batchId: string | null;
  batchName: string | null;
  equipmentId: number | null;
  inventoryNumber: string | null;
  serialNumber: string | null;
  recipient: SimpleResponse;
  date: string | null;
  invoiceNumber: string | null;
  docsRequired: boolean;
  received: number;
  covered: number;
  onLine: number;
  available: number;
}

export interface SupplierInvoiceMatchEntry {
  relocationId: number;
  batchId?: string | null;
  equipmentId?: number | null;
  amount: number;
}

export interface SupplierInvoiceMatchRequest {
  matches: SupplierInvoiceMatchEntry[];
  accResourceId?: string | null;
  enter?: boolean;
}

export interface SupplierInvoiceLineMatches {
  invoiceId: number;
  lineId: number;
  declared: number;
  matched: number;
  matches: SupplierInvoiceMatch[];
}

export interface ReceiptDocumentsLink {
  invoiceId: number;
  number: string;
  status: SupplierInvoiceStatus;
  amount: number;
}

export interface ReceiptDocuments {
  status: ReceiptDocumentStatus;
  docsRequired: boolean;
  covered: number;
  received: number;
  links: ReceiptDocumentsLink[];
}

export interface ReceiptDocumentsLineLink {
  matchId: number;
  invoiceId: number;
  invoiceLineId: number;
  number: string;
  status: SupplierInvoiceStatus;
  amount: number;
}

export interface ReceiptDocumentsLine {
  kind: SupplierInvoiceLineKind;
  batchId: string | null;
  batchName: string | null;
  equipmentId: number | null;
  inventoryNumber: string | null;
  resourceId: number | null;
  equipmentModelId: number | null;
  itemName: string;
  unit: string | null;
  received: number;
  covered: number;
  links: ReceiptDocumentsLineLink[];
  serialNumber: string | null;
  accResourceId: string | null;
  kit: ReceiptDocumentsKit | null;
}

export interface ReceiptDocumentsKitPart {
  role: string | null;
  name: string;
  equipmentId: number | null;
  inventoryNumber: string | null;
  serialNumber: string | null;
  pendingPartId: number | null;
  received: boolean;
  receivedAt: string | null;
  cancelled: boolean;
}

export interface ReceiptDocumentsKit {
  templateName: string | null;
  templateVersion: number | null;
  parts: ReceiptDocumentsKitPart[];
}

export interface ReceiptOpenInvoiceLine {
  lineId: number;
  kind: SupplierInvoiceLineKind;
  resourceId: number | null;
  equipmentModelId: number | null;
  itemName: string;
  declared: number;
  matched: number;
}

export interface ReceiptOpenInvoice {
  invoiceId: number;
  number: string;
  documentDate: string;
  lines: ReceiptOpenInvoiceLine[];
}

export interface ReceiptDocumentsDetail {
  relocationId: number;
  supplier: SimpleResponse;
  recipient: SimpleResponse;
  date: string | null;
  invoiceNumber: string | null;
  summary: ReceiptDocuments;
  lines: ReceiptDocumentsLine[];
  openInvoices: ReceiptOpenInvoice[];
}

const base = '/supplier-invoices';
const MULTIPART = { headers: { 'Content-Type': 'multipart/form-data' } };

const multipart = (data?: SupplierInvoiceRequest, files: File[] = []) => {
  const formData = new FormData();
  if (data) {
    formData.append('request', new Blob([JSON.stringify(data)], { type: 'application/json' }));
  }
  files.forEach((file) => formData.append('files', file));
  return formData;
};

export const supplierInvoicesApi = {
  list: (params: SupplierInvoiceListParams) =>
    api.get<SupplierInvoicePage>(base, { params }).then((res) => res.data),
  get: (id: number) => api.get<SupplierInvoiceResponse>(`${base}/${id}`).then((res) => res.data),
  duplicate: (supplierId: number, number: string, date: string | null, excludeId?: number | null) =>
    api
      .get<SupplierInvoiceDuplicate>(`${base}/duplicate`, {
        params: { supplierId, number, date: date ?? undefined, excludeId: excludeId ?? undefined },
      })
      .then((res) => res.data),
  suggestions: (supplierId: number, lines: SupplierInvoiceSuggestionLine[]) =>
    api
      .post<{
        receipts: SupplierInvoiceSuggestionReceipt[];
      }>(`${base}/suggestions`, { supplierId, lines })
      .then((res) => res.data.receipts),
  identify: (id: number, lineId: number, data: SupplierInvoiceLineItemRequest) =>
    api
      .put<SupplierInvoiceResponse>(`${base}/${id}/lines/${lineId}/item`, data)
      .then((res) => res.data),
  positions: (id: number, version: number, lines: SupplierInvoiceLineRequest[]) =>
    api
      .put<SupplierInvoiceResponse>(`${base}/${id}/positions`, { version, lines })
      .then((res) => res.data),
  parse: (file: File) => {
    const formData = new FormData();
    formData.append('file', file);
    return api
      .post<InvoiceParseResponse>(`${base}/parse`, formData, MULTIPART)
      .then((res) => res.data);
  },
  create: (data: SupplierInvoiceRequest, files: File[]) =>
    api
      .post<SupplierInvoiceResponse>(base, multipart(data, files), MULTIPART)
      .then((res) => res.data),
  update: (id: number, data: SupplierInvoiceRequest) =>
    api.put<SupplierInvoiceResponse>(`${base}/${id}`, data).then((res) => res.data),
  remove: (id: number) => api.delete(`${base}/${id}`),
  enter: (id: number) =>
    api.post<SupplierInvoiceResponse>(`${base}/${id}/enter`).then((res) => res.data),
  close: (id: number) =>
    api.post<SupplierInvoiceResponse>(`${base}/${id}/close`).then((res) => res.data),
  reopen: (id: number, reason: string) =>
    api.post<SupplierInvoiceResponse>(`${base}/${id}/reopen`, { reason }).then((res) => res.data),
  cancel: (id: number) =>
    api.post<SupplierInvoiceResponse>(`${base}/${id}/cancel`).then((res) => res.data),
  addFiles: (id: number, files: File[]) =>
    api
      .post<SupplierInvoiceResponse>(`${base}/${id}/files`, multipart(undefined, files), MULTIPART)
      .then((res) => res.data),
  deleteFile: (id: number, fileId: number) =>
    api.delete<SupplierInvoiceResponse>(`${base}/${id}/files/${fileId}`).then((res) => res.data),
  getFile: (id: number, fileId: number) =>
    api
      .get<Blob>(`${base}/${id}/files/${fileId}`, { responseType: 'blob' })
      .then((res) => res.data),
  history: (id: number) =>
    api.get<SupplierInvoiceEvent[]>(`${base}/${id}/history`).then((res) => res.data),
  candidates: (id: number, lineId: number, params: { from?: string; to?: string } = {}) =>
    api
      .get<SupplierInvoiceCandidate[]>(`${base}/${id}/lines/${lineId}/candidates`, { params })
      .then((res) => res.data),
  match: (id: number, lineId: number, data: SupplierInvoiceMatchRequest) =>
    api
      .put<SupplierInvoiceLineMatches>(`${base}/${id}/lines/${lineId}/matches`, data)
      .then((res) => res.data),
  unlink: (id: number, matchId: number) =>
    api
      .delete<SupplierInvoiceLineMatches>(`${base}/${id}/matches/${matchId}`)
      .then((res) => res.data),
  receiptDocuments: (relocationId: number) =>
    api
      .get<ReceiptDocumentsDetail>(`/relocations/${relocationId}/documents`)
      .then((res) => res.data),
  services: () => api.get<SimpleResponse[]>('/storages/services').then((res) => res.data),
  suppliers: () => api.get<SimpleResponse[]>('/storages/suppliers').then((res) => res.data),
};
