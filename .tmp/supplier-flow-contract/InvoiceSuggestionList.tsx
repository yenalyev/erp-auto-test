import type { ReactNode } from 'react';

import type {
  SupplierInvoiceSuggestionBasis,
  SupplierInvoiceSuggestionEntry,
  SupplierInvoiceSuggestionReceipt,
} from '@/api/supplierInvoices';
import { Badge } from '@/components/ui/badge';
import { cn } from '@/lib/utils';
import { formatDateToUI } from '@/utils/dateTimeUtil';
import { receiptLabel, withUnit } from './invoiceFormat';

const BASIS: Record<SupplierInvoiceSuggestionBasis, { label: string; className: string }> = {
  SERIAL: {
    label: 'Збіг за серійним номером',
    className: 'border-green-200 bg-green-50 text-green-700',
  },
  RESOURCE: { label: 'Збіг за ресурсом', className: 'border-blue-200 bg-blue-50 text-blue-700' },
  MODEL: { label: 'Збіг за моделлю', className: 'border-blue-200 bg-blue-50 text-blue-700' },
  NAME: { label: 'Збіг за назвою', className: 'border-blue-200 bg-blue-50 text-blue-700' },
  CONFLICT: {
    label: 'Серійний номер збігається, модель відрізняється',
    className: 'border-amber-200 bg-amber-50 text-amber-800',
  },
};

export function BasisBadge({ basis }: { basis: SupplierInvoiceSuggestionBasis }) {
  return (
    <Badge variant="outline" className={cn('whitespace-nowrap', BASIS[basis].className)}>
      {BASIS[basis].label}
    </Badge>
  );
}

interface Props {
  receipts: SupplierInvoiceSuggestionReceipt[];
  lineNames: Record<string, string>;
  intro: string;
  testId: string;
  renderReceipt?: (receipt: SupplierInvoiceSuggestionReceipt) => ReactNode;
  renderAction?: (
    entry: SupplierInvoiceSuggestionEntry,
    receipt: SupplierInvoiceSuggestionReceipt
  ) => ReactNode;
}

export function InvoiceSuggestionList({
  receipts,
  lineNames,
  intro,
  testId,
  renderReceipt,
  renderAction,
}: Props) {
  if (receipts.length === 0) {
    return (
      <p className="rounded-md bg-muted px-3 py-2 text-sm text-muted-foreground">
        Немає доступних надходжень за заповненими позиціями й серійними номерами цього
        постачальника.
      </p>
    );
  }
  return (
    <div className="space-y-2" data-testid={testId}>
      <p className="text-sm text-muted-foreground">
        Знайдено надходжень: {receipts.length}. {intro}
      </p>
      {receipts.map((receipt) => (
        <section
          key={receipt.relocationId}
          data-testid={`${testId}-receipt-${receipt.relocationId}`}
          className="space-y-2 rounded-lg border p-3"
        >
          <div className="flex flex-wrap items-baseline justify-between gap-2">
            <div className="text-sm font-medium">
              {renderReceipt ? renderReceipt(receipt) : receiptLabel(receipt.relocationId)}
              {' · '}
              {receipt.date ? formatDateToUI(receipt.date) : '—'}
            </div>
            <span className="text-xs text-muted-foreground">{receipt.recipient.name}</span>
          </div>
          {receipt.entries.map((entry) => (
            <div
              key={`${entry.lineKey}-${entry.batchId ?? entry.equipmentId}`}
              className="flex flex-wrap items-center justify-between gap-2 border-t pt-2 text-sm"
            >
              <div className="min-w-0">
                <div className="font-medium">
                  {entry.itemName}
                  {entry.serialNumber ? ` · ${entry.serialNumber}` : ''}
                </div>
                {lineNames[entry.lineKey] && lineNames[entry.lineKey] !== entry.itemName && (
                  <div className="text-xs text-muted-foreground">
                    У накладній · {lineNames[entry.lineKey]}
                  </div>
                )}
              </div>
              <div className="flex flex-wrap items-center gap-2">
                <BasisBadge basis={entry.basis} />
                <span className="text-xs text-muted-foreground">
                  Доступно {withUnit(entry.available, entry.unit)}
                </span>
                {renderAction?.(entry, receipt)}
              </div>
            </div>
          ))}
        </section>
      ))}
    </div>
  );
}
