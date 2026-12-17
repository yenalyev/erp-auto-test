import { useEffect, useMemo, useState } from 'react';
import { Link2, Loader2 } from 'lucide-react';
import { toast } from 'sonner';

import {
  supplierInvoicesApi,
  type SupplierInvoiceLine,
  type SupplierInvoiceResponse,
  type SupplierInvoiceSuggestionReceipt,
} from '@/api/supplierInvoices';
import { Button } from '@/components/ui/button';
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from '@/components/ui/dialog';
import { getServerErrorMessage } from '@/utils/apiError';
import { InvoiceSuggestionList } from './InvoiceSuggestionList';
import { outstandingOf, receiptLabel } from './invoiceFormat';

interface Props {
  invoice: SupplierInvoiceResponse;
  open: boolean;
  onOpenChange: (open: boolean) => void;
  onMatch: (line: SupplierInvoiceLine, relocationId: number) => void;
  onIdentify: (line: SupplierInvoiceLine) => void;
  onOpenReceipt: (relocationId: number) => void;
}

export function InvoiceCandidatesDialog({
  invoice,
  open,
  onOpenChange,
  onMatch,
  onIdentify,
  onOpenReceipt,
}: Props) {
  const [loaded, setLoaded] = useState<{
    invoice: SupplierInvoiceResponse;
    receipts: SupplierInvoiceSuggestionReceipt[];
  } | null>(null);
  const receipts = loaded && loaded.invoice === invoice ? loaded.receipts : null;
  const canMatch = invoice.operations.includes('MATCH');
  const canIdentify = invoice.operations.includes('IDENTIFY');
  const lines = useMemo(
    () => Object.fromEntries(invoice.lines.map((line) => [String(line.id), line])),
    [invoice.lines]
  );
  const lineNames = useMemo(
    () => Object.fromEntries(invoice.lines.map((line) => [String(line.id), line.itemName])),
    [invoice.lines]
  );

  useEffect(() => {
    if (!open) return;
    let cancelled = false;
    supplierInvoicesApi
      .suggestions(
        invoice.supplier.id,
        invoice.lines
          .filter((line) => outstandingOf(line) > 0)
          .map((line) => ({
            key: String(line.id),
            lineId: line.id,
            kind: line.kind,
            resourceId: line.resourceId,
            equipmentModelId: line.equipmentModelId,
            accResourceId: line.accResourceId,
            outstanding: outstandingOf(line),
            units: line.units,
          }))
      )
      .then((found) => !cancelled && setLoaded({ invoice, receipts: found }))
      .catch((error) => {
        if (cancelled) return;
        setLoaded({ invoice, receipts: [] });
        toast.error(getServerErrorMessage(error, 'Не вдалося знайти надходження'));
      });
    return () => {
      cancelled = true;
    };
  }, [open, invoice]);

  return (
    <Dialog open={open} onOpenChange={onOpenChange}>
      <DialogContent
        data-testid="supplier-invoice-candidates-dialog"
        className="max-h-[90vh] max-w-3xl overflow-y-auto"
      >
        <DialogHeader>
          <DialogTitle>Кандидати на зіставлення</DialogTitle>
          <DialogDescription>
            {invoice.number} · {invoice.supplier.name}
          </DialogDescription>
        </DialogHeader>
        {receipts === null ? (
          <div className="flex justify-center p-6">
            <Loader2 className="h-6 w-6 animate-spin text-muted-foreground" />
          </div>
        ) : (
          <InvoiceSuggestionList
            receipts={receipts}
            lineNames={lineNames}
            testId="supplier-invoice-candidates"
            intro="Зіставлення підтверджується окремо."
            renderReceipt={(receipt) => (
              <button
                type="button"
                data-testid={`supplier-invoice-candidates-receipt-${receipt.relocationId}-open`}
                className="text-blue-600 hover:underline"
                onClick={() => onOpenReceipt(receipt.relocationId)}
              >
                {receiptLabel(receipt.relocationId)}
              </button>
            )}
            renderAction={(entry, receipt) => {
              const line = lines[entry.lineKey];
              const first =
                receipt.entries.find((other) => other.lineKey === entry.lineKey) === entry;
              if (!line || !first || entry.basis === 'CONFLICT') return null;
              if (line.kind === 'UNKNOWN') {
                return canIdentify ? (
                  <Button
                    size="sm"
                    variant="outline"
                    data-testid={`supplier-invoice-candidates-identify-${line.id}-${receipt.relocationId}`}
                    onClick={() => onIdentify(line)}
                  >
                    Визначити позицію
                  </Button>
                ) : null;
              }
              return canMatch ? (
                <Button
                  size="sm"
                  variant="outline"
                  data-testid={`supplier-invoice-candidates-match-${line.id}-${receipt.relocationId}`}
                  onClick={() => onMatch(line, receipt.relocationId)}
                >
                  <Link2 className="mr-1 h-4 w-4" />
                  Зіставити
                </Button>
              ) : null;
            }}
          />
        )}
        <DialogFooter className="border-t pt-3">
          <Button
            data-testid="supplier-invoice-candidates-close"
            variant="outline"
            onClick={() => onOpenChange(false)}
          >
            Закрити
          </Button>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}
