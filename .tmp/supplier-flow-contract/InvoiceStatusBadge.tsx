import type { SupplierInvoiceAttention, SupplierInvoiceStatus } from '@/api/supplierInvoices';
import { Badge } from '@/components/ui/badge';
import { cn } from '@/lib/utils';
import {
  ATTENTION_CLASSES,
  ATTENTION_LABELS,
  INVOICE_STATUS_CLASSES,
  INVOICE_STATUS_LABELS,
} from './invoiceFormat';

export function InvoiceStatusBadge({ status }: { status: SupplierInvoiceStatus }) {
  return (
    <Badge className={cn('whitespace-nowrap', INVOICE_STATUS_CLASSES[status])}>
      {INVOICE_STATUS_LABELS[status]}
    </Badge>
  );
}

export function InvoiceAttentionBadge({ attention }: { attention: SupplierInvoiceAttention }) {
  return (
    <Badge className={cn('whitespace-nowrap', ATTENTION_CLASSES[attention])}>
      {ATTENTION_LABELS[attention]}
    </Badge>
  );
}
