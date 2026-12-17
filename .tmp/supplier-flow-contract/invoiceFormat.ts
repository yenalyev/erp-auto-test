import type {
  ReceiptDocumentStatus,
  SupplierInvoiceAttention,
  SupplierInvoiceLine,
  SupplierInvoiceListItem,
  SupplierInvoiceStatus,
} from '@/api/supplierInvoices';
import { STATUS_BADGE } from '@/lib/statusBadge';

export const INVOICE_STATUS_LABELS: Record<SupplierInvoiceStatus, string> = {
  DRAFT: 'Чернетка',
  ENTERED: 'Внесено',
  CLOSED: 'Закрито',
  CANCELLED: 'Скасовано',
};

export const INVOICE_STATUS_CLASSES: Record<SupplierInvoiceStatus, string> = {
  DRAFT: STATUS_BADGE.gray,
  ENTERED: STATUS_BADGE.blue,
  CLOSED: STATUS_BADGE.green,
  CANCELLED: STATUS_BADGE.slate,
};

export const ATTENTION_LABELS: Record<SupplierInvoiceAttention, string> = {
  NEEDS_IDENTIFICATION: 'Потрібна ідентифікація',
  AWAITING_MATCH: 'Очікує зіставлення',
  KIT_INCOMPLETE: 'Неповна комплектація',
  AWAITING_GOODS: 'Очікує товар',
  READY: 'Готова до закриття',
};

export const ATTENTION_CLASSES: Record<SupplierInvoiceAttention, string> = {
  NEEDS_IDENTIFICATION: STATUS_BADGE.amber,
  AWAITING_MATCH: STATUS_BADGE.sky,
  KIT_INCOMPLETE: STATUS_BADGE.amber,
  AWAITING_GOODS: STATUS_BADGE.sky,
  READY: STATUS_BADGE.green,
};

export const RECEIPT_DOCUMENT_STATUS_LABELS: Record<ReceiptDocumentStatus, string> = {
  NONE: 'Без документів',
  PARTIAL: 'Частково покрито',
  COVERED: 'Закрито за документами',
  OPTIONAL: 'Опційні',
};

export const LINE_KIND_LABELS: Record<SupplierInvoiceLine['kind'], string> = {
  RESOURCE: 'Ресурс',
  EQUIPMENT: 'Майно',
  UNKNOWN: 'Потрібна ідентифікація',
};

export const outstandingOf = (line: Pick<SupplierInvoiceLine, 'amount' | 'matched'>) =>
  Math.max(0, Math.round((line.amount - line.matched) * 100000) / 100000);

export const formatAmount = (value: number | null | undefined) =>
  value == null ? '—' : Number(value).toLocaleString('uk-UA', { maximumFractionDigits: 5 });

export const withUnit = (value: number | null | undefined, unit: string | null | undefined) =>
  unit ? `${formatAmount(value)} ${unit}` : formatAmount(value);

export const receiptLabel = (relocationId: number) => `П-${relocationId}`;

export function matchedLabel(
  item: Pick<
    SupplierInvoiceListItem,
    'declared' | 'matched' | 'unit' | 'lineCount' | 'matchedLineCount'
  >
) {
  if (item.unit) {
    return `${formatAmount(item.matched)} із ${withUnit(item.declared, item.unit)}`;
  }
  if (item.lineCount > 0 && item.matchedLineCount === item.lineCount) {
    return 'Усі позиції';
  }
  return `${item.matchedLineCount} із ${item.lineCount} позицій`;
}
