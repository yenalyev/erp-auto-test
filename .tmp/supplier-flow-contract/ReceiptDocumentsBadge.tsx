import type { ReceiptDocuments } from '@/api/supplierInvoices';
import { Badge } from '@/components/ui/badge';
import { STATUS_BADGE } from '@/lib/statusBadge';
import { cn } from '@/lib/utils';
import { formatAmount } from './invoiceFormat';

const CLASSES: Record<ReceiptDocuments['status'], string> = {
  NONE: STATUS_BADGE.red,
  PARTIAL: STATUS_BADGE.amber,
  COVERED: STATUS_BADGE.green,
  OPTIONAL: STATUS_BADGE.gray,
};

function statusLabel(status: ReceiptDocuments['status']) {
  switch (status) {
    case 'NONE':
      return 'Без документів';
    case 'PARTIAL':
      return 'Частково покрито';
    case 'COVERED':
      return 'Закрито за документами';
    default:
      return 'Опційна';
  }
}

function receiptDocumentsLabel(documents: ReceiptDocuments) {
  return documents.status === 'PARTIAL'
    ? `${statusLabel('PARTIAL')} · ${formatAmount(documents.covered)} із ${formatAmount(documents.received)}`
    : statusLabel(documents.status);
}

export function ReceiptDocumentsBadge({ documents }: { documents: ReceiptDocuments }) {
  return (
    <Badge className={cn('whitespace-nowrap', CLASSES[documents.status])}>
      {receiptDocumentsLabel(documents)}
    </Badge>
  );
}

export function ReceiptDocumentStatusBadge({ status }: { status: ReceiptDocuments['status'] }) {
  return <Badge className={cn('whitespace-nowrap', CLASSES[status])}>{statusLabel(status)}</Badge>;
}
