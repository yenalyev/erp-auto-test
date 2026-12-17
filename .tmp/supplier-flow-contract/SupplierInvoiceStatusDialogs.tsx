import { useEffect, useMemo, useState } from 'react';
import { Loader2 } from 'lucide-react';
import { toast } from 'sonner';

import { supplierInvoicesApi, type SupplierInvoiceResponse } from '@/api/supplierInvoices';
import { Button } from '@/components/ui/button';
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from '@/components/ui/dialog';
import { Label } from '@/components/ui/label';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { Textarea } from '@/components/ui/textarea';
import { getServerErrorMessage } from '@/utils/apiError';
import { InvoiceStatusBadge } from './InvoiceStatusBadge';
import { receiptLabel, withUnit } from './invoiceFormat';

export type InvoiceStatusAction = 'close' | 'reopen' | 'cancel';

interface Props {
  action: InvoiceStatusAction | null;
  invoice: SupplierInvoiceResponse;
  onOpenChange: (open: boolean) => void;
  onDone: (invoice: SupplierInvoiceResponse) => void;
  onBackToMatching?: () => void;
}

interface ReceiptImpact {
  relocationId: number;
  itemName: string;
  unit: string | null;
  covered: number;
  received: number;
  thisInvoice: number;
}

function receiptImpacts(invoice: SupplierInvoiceResponse): ReceiptImpact[] {
  const byReceiptLine = new Map<string, ReceiptImpact>();
  for (const line of invoice.lines) {
    for (const match of line.matches) {
      const key = `${match.relocationId}:${match.batchId ?? match.equipmentId}`;
      const existing = byReceiptLine.get(key);
      if (existing) {
        existing.thisInvoice += match.amount;
      } else {
        byReceiptLine.set(key, {
          relocationId: match.relocationId,
          itemName: line.itemName,
          unit: line.unit,
          covered: match.receiptCovered ?? match.amount,
          received: match.receiptReceived ?? match.amount,
          thisInvoice: match.amount,
        });
      }
    }
  }
  return [...byReceiptLine.values()];
}

export function SupplierInvoiceStatusDialogs({
  action,
  invoice,
  onOpenChange,
  onDone,
  onBackToMatching,
}: Props) {
  const [reason, setReason] = useState('');
  const [saving, setSaving] = useState(false);
  const impacts = useMemo(() => receiptImpacts(invoice), [invoice]);

  useEffect(() => {
    if (action) setReason('');
  }, [action]);

  const run = async () => {
    if (!action) return;
    setSaving(true);
    try {
      const updated =
        action === 'close'
          ? await supplierInvoicesApi.close(invoice.id)
          : action === 'reopen'
            ? await supplierInvoicesApi.reopen(invoice.id, reason.trim())
            : await supplierInvoicesApi.cancel(invoice.id);
      toast.success(
        action === 'close'
          ? 'Накладну закрито'
          : action === 'reopen'
            ? 'Накладну перевідкрито'
            : 'Накладну скасовано'
      );
      onOpenChange(false);
      onDone(updated);
    } catch (error) {
      toast.error(getServerErrorMessage(error, 'Не вдалося змінити статус накладної'));
    } finally {
      setSaving(false);
    }
  };

  const heading = `${invoice.number} · ${invoice.supplier.name}`;
  const uncoveredAfterClose = impacts.filter((impact) => impact.received > impact.covered);

  return (
    <Dialog open={!!action} onOpenChange={onOpenChange}>
      <DialogContent
        data-testid={`supplier-invoice-${action ?? 'status'}-dialog`}
        className="max-w-2xl"
      >
        <DialogHeader>
          <DialogTitle>
            {action === 'close'
              ? 'Закрити накладну'
              : action === 'reopen'
                ? 'Перевідкрити накладну'
                : 'Скасувати накладну'}
          </DialogTitle>
          <DialogDescription className="flex items-center gap-2">
            {heading} <InvoiceStatusBadge status={invoice.status} />
          </DialogDescription>
        </DialogHeader>

        {action === 'close' && (
          <div className="space-y-3">
            <Table>
              <TableHeader>
                <TableRow>
                  <TableHead>Позиція</TableHead>
                  <TableHead className="text-right">За накладною</TableHead>
                  <TableHead className="text-right">Зіставлено</TableHead>
                  <TableHead>Стан рядка</TableHead>
                </TableRow>
              </TableHeader>
              <TableBody>
                {invoice.lines.map((line) => (
                  <TableRow key={line.id} data-testid={`supplier-invoice-close-line-${line.id}`}>
                    <TableCell>{line.itemName}</TableCell>
                    <TableCell className="text-right">{withUnit(line.amount, line.unit)}</TableCell>
                    <TableCell className="text-right">
                      {withUnit(line.matched, line.unit)}
                    </TableCell>
                    <TableCell>
                      {line.matched === line.amount ? 'Зійшлося' : 'Не зійшлося'}
                    </TableCell>
                  </TableRow>
                ))}
              </TableBody>
            </Table>
            <p className="text-sm">
              Накладна покриває {withUnit(invoice.declared, invoice.unit)}.
              {uncoveredAfterClose.map((impact) => (
                <span key={`${impact.relocationId}-${impact.itemName}`}>
                  {' '}
                  У надходженні {receiptLabel(impact.relocationId)} залишиться{' '}
                  {withUnit(impact.received - impact.covered, impact.unit)} без документів.
                </span>
              ))}
            </p>
          </div>
        )}

        {action === 'reopen' && (
          <div className="space-y-1.5">
            <Label>
              Причина перевідкриття<span className="ml-1 text-destructive">*</span>
            </Label>
            <Textarea
              data-testid="supplier-invoice-reopen-reason"
              value={reason}
              onChange={(event) => setReason(event.target.value)}
            />
            <p className="text-sm text-muted-foreground">
              Накладна повернеться в статус «Внесено». Чинні зіставлення можна буде скоригувати.
            </p>
          </div>
        )}

        {action === 'cancel' && (
          <div className="space-y-3">
            <p className="text-sm">
              Активні зіставлення цієї накладної буде розірвано. Запис залишиться в журналі.
            </p>
            {impacts.length > 0 && (
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead>Надходження</TableHead>
                    <TableHead className="text-right">Зіставлено зараз</TableHead>
                    <TableHead className="text-right">Без документів після скасування</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {impacts.map((impact) => (
                    <TableRow
                      key={`${impact.relocationId}-${impact.itemName}`}
                      data-testid={`supplier-invoice-cancel-receipt-${impact.relocationId}`}
                    >
                      <TableCell>
                        {receiptLabel(impact.relocationId)} · {impact.itemName}
                      </TableCell>
                      <TableCell className="text-right">
                        {withUnit(impact.covered, impact.unit)}
                      </TableCell>
                      <TableCell className="text-right">
                        {withUnit(
                          impact.received - impact.covered + impact.thisInvoice,
                          impact.unit
                        )}
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            )}
          </div>
        )}

        <DialogFooter className="border-t pt-3">
          {action === 'close' && onBackToMatching ? (
            <Button
              data-testid="supplier-invoice-close-back"
              variant="outline"
              onClick={() => {
                onOpenChange(false);
                onBackToMatching();
              }}
            >
              Повернутися до зіставлення
            </Button>
          ) : (
            <Button
              data-testid="supplier-invoice-status-back"
              variant="outline"
              onClick={() => onOpenChange(false)}
            >
              Назад
            </Button>
          )}
          <Button
            data-testid={`supplier-invoice-${action ?? 'status'}-confirm`}
            variant={action === 'cancel' ? 'destructive' : 'default'}
            disabled={saving || (action === 'reopen' && !reason.trim())}
            onClick={run}
          >
            {saving && <Loader2 className="mr-2 h-4 w-4 animate-spin" />}
            {action === 'close'
              ? 'Закрити накладну'
              : action === 'reopen'
                ? 'Перевідкрити'
                : 'Скасувати накладну'}
          </Button>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}
