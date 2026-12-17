import { type ResourceResponse } from '@/types/api';
import { type RelocationItem } from '@/types/app.types';
import { type InvoiceParsedLine } from '@/api/relocationInvoiceImport';
import {
  type SupplierInvoiceLine,
  type SupplierInvoiceResponse,
  type SupplierInvoiceStatus,
} from '@/api/supplierInvoices';
import { invoiceLineOf, isInvoiceRow } from '@/pages/supplier-invoices/parsedLines';
import { type ImportedLine } from './components/InvoiceImportDialog';

export interface ReceiptItem extends RelocationItem {
  importRowIndex?: number;
  invoiceLineId?: number;
  invoiceLineResourceId?: number | null;
}

export type ReceiptDocument =
  | { kind: 'import'; lines: InvoiceParsedLine[] }
  | { kind: 'invoice'; invoice: SupplierInvoiceResponse };

export const RECEIVABLE_INVOICE_STATUSES: SupplierInvoiceStatus[] = ['DRAFT', 'ENTERED'];

export const outstandingOf = (line: SupplierInvoiceLine) =>
  Math.round((line.amount - line.matched) * 1e6) / 1e6;

export function importedInvoiceLines(
  parsed: InvoiceParsedLine[],
  imported: ImportedLine[]
): InvoiceParsedLine[] {
  return parsed.map((line) => {
    const picked = imported.find((l) => l.rowIndex === line.rowIndex);
    return {
      ...line,
      quantity: line.quantity ?? (picked ? Number(picked.quantity) : null),
      resourceId: picked?.resource.id ?? null,
    };
  });
}

export function newInvoiceLines(lines: InvoiceParsedLine[], items: ReceiptItem[]) {
  const rows = lines.filter(isInvoiceRow);
  return {
    lines: rows.map((line) => {
      const item = items.find((i) => i.importRowIndex === line.rowIndex && i.resourceId);
      return invoiceLineOf(item ? { ...line, resourceId: Number(item.resourceId) } : line);
    }),
    indexByRow: new Map(rows.map((line, index) => [line.rowIndex, index])),
  };
}

export function invoiceItems(invoice: SupplierInvoiceResponse): ReceiptItem[] {
  return invoice.lines
    .filter((l) => (l.kind === 'RESOURCE' || l.kind === 'UNKNOWN') && outstandingOf(l) > 0)
    .map((line) => {
      const outstanding = outstandingOf(line);
      const resourceId = line.kind === 'RESOURCE' ? line.resourceId : null;
      const unit = line.unit ?? '';
      return {
        id: '',
        resourceId: resourceId ? String(resourceId) : '',
        resource: resourceId
          ? ({
              id: resourceId,
              name: line.itemName,
              unit: { id: 0, name: unit, shortName: unit },
            } as ResourceResponse)
          : undefined,
        amount: String(outstanding),
        paidAmount:
          line.unitPrice != null
            ? String(Math.round(line.unitPrice * outstanding * 100) / 100)
            : undefined,
        accResourceId: line.accResourceId ?? '',
        accResourceName: line.accResourceId ?? '',
        hasError: 'false',
        batches: [],
        invoiceLineId: line.id,
        invoiceLineResourceId: resourceId,
      };
    });
}

export const invoiceLineIdOf = (item: ReceiptItem) =>
  item.invoiceLineId != null &&
  (item.invoiceLineResourceId == null || item.invoiceLineResourceId === Number(item.resourceId))
    ? item.invoiceLineId
    : null;
