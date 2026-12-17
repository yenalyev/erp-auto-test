import { useEffect, useState } from 'react';
import { Loader2, Plus, Trash2 } from 'lucide-react';
import { toast } from 'sonner';

import {
  supplierInvoicesApi,
  type SupplierInvoiceLine,
  type SupplierInvoiceResponse,
} from '@/api/supplierInvoices';
import { Alert, AlertDescription, AlertTitle } from '@/components/ui/alert';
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
import { InvoiceLineFields } from './InvoiceLineFields';
import { emptyLine, linesError, toLineRequest, type LineDraft } from './invoiceLines';
import { formatAmount, withUnit } from './invoiceFormat';

interface Props {
  invoice: SupplierInvoiceResponse;
  mode: 'edit' | 'add' | null;
  onOpenChange: (open: boolean) => void;
  onSaved: (invoice: SupplierInvoiceResponse) => void;
}

export function InvoicePositionsDialog({ invoice, mode, onOpenChange, onSaved }: Props) {
  const [kept, setKept] = useState<SupplierInvoiceLine[]>([]);
  const [added, setAdded] = useState<LineDraft[]>([]);
  const [error, setError] = useState<string | null>(null);
  const [saving, setSaving] = useState(false);

  useEffect(() => {
    if (!mode) return;
    setKept(invoice.lines);
    setAdded(mode === 'add' ? [emptyLine()] : []);
    setError(null);
  }, [mode, invoice]);

  const removed = invoice.lines.filter((line) => !kept.some((k) => k.id === line.id));
  const released = removed.filter((line) => line.matched > 0);

  const submit = async () => {
    if (kept.length + added.length === 0) {
      setError('Додайте хоча б одну позицію.');
      return;
    }
    const problem = added.length ? linesError(added) : null;
    if (problem) {
      setError(problem);
      return;
    }
    setSaving(true);
    setError(null);
    try {
      const saved = await supplierInvoicesApi.positions(invoice.id, invoice.version, [
        ...kept.map((line) => ({ id: line.id, kind: line.kind, amount: line.amount })),
        ...added.map((line) => ({ ...toLineRequest(line), id: null })),
      ]);
      toast.success('Позиції накладної збережено');
      onSaved(saved);
      onOpenChange(false);
    } catch (err) {
      setError(getServerErrorMessage(err, 'Не вдалося зберегти позиції'));
    } finally {
      setSaving(false);
    }
  };

  return (
    <Dialog open={!!mode} onOpenChange={onOpenChange}>
      <DialogContent
        data-testid="supplier-invoice-positions-dialog"
        className="max-h-[92vh] max-w-4xl overflow-y-auto"
      >
        <DialogHeader>
          <DialogTitle>{mode === 'add' ? 'Додати позицію' : 'Редагувати позиції'}</DialogTitle>
          <DialogDescription>Накладна {invoice.number}</DialogDescription>
        </DialogHeader>

        {error && (
          <Alert variant="destructive">
            <AlertTitle>Не збережено</AlertTitle>
            <AlertDescription>{error}</AlertDescription>
          </Alert>
        )}

        <div className="space-y-2">
          {kept.map((line) => (
            <div
              key={line.id}
              data-testid={`supplier-invoice-positions-line-${line.id}`}
              className="flex items-start justify-between gap-3 rounded-lg border p-3"
            >
              <div className="min-w-0 text-sm">
                <div className="font-medium">{line.itemName}</div>
                {line.accResourceId && line.accResourceId !== line.itemName && (
                  <div className="text-xs text-muted-foreground">{line.accResourceId}</div>
                )}
                <div className="text-xs text-muted-foreground">
                  Зіставлено {formatAmount(line.matched)} з {withUnit(line.amount, line.unit)}
                </div>
              </div>
              <Button
                data-testid={`supplier-invoice-positions-line-${line.id}-remove`}
                variant="ghost"
                size="icon"
                title="Видалити позицію"
                onClick={() => setKept((prev) => prev.filter((k) => k.id !== line.id))}
              >
                <Trash2 className="h-4 w-4 text-gray-500" />
              </Button>
            </div>
          ))}
          {added.map((line, index) => (
            <InvoiceLineFields
              key={line.key}
              line={line}
              testId={`supplier-invoice-positions-new-${index}`}
              onChange={(patch) =>
                setAdded((prev) => prev.map((l) => (l.key === line.key ? { ...l, ...patch } : l)))
              }
              onRemove={() => setAdded((prev) => prev.filter((l) => l.key !== line.key))}
            />
          ))}
          <Button
            data-testid="supplier-invoice-positions-add"
            variant="outline"
            size="sm"
            onClick={() => setAdded((prev) => [...prev, emptyLine()])}
          >
            <Plus className="mr-1 h-4 w-4" />
            {mode === 'add' ? 'Додати ще позицію' : 'Додати позицію'}
          </Button>
        </div>

        {released.length > 0 && (
          <Alert data-testid="supplier-invoice-positions-released">
            <AlertDescription>
              <p>
                Після збереження кількості з видалених позицій знову будуть доступні для
                зіставлення.
              </p>
              <ul className="mt-1 list-disc pl-5">
                {released.map((line) => (
                  <li key={line.id}>
                    {line.itemName} · {withUnit(line.matched, line.unit)}
                  </li>
                ))}
              </ul>
            </AlertDescription>
          </Alert>
        )}

        <DialogFooter className="border-t pt-3">
          <Button
            data-testid="supplier-invoice-positions-cancel"
            variant="outline"
            onClick={() => onOpenChange(false)}
          >
            Скасувати
          </Button>
          <Button data-testid="supplier-invoice-positions-save" disabled={saving} onClick={submit}>
            {saving && <Loader2 className="mr-2 h-4 w-4 animate-spin" />}
            Зберегти
          </Button>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}
