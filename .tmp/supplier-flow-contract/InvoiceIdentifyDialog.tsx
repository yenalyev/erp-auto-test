import { useEffect, useState } from 'react';
import { Loader2 } from 'lucide-react';
import { toast } from 'sonner';

import { equipmentModelApi } from '@/api/equipmentModel';
import {
  supplierInvoicesApi,
  type SupplierInvoiceLine,
  type SupplierInvoiceLineKind,
  type SupplierInvoiceResponse,
  type SupplierInvoiceSuggestionEntry,
} from '@/api/supplierInvoices';
import { Alert, AlertDescription } from '@/components/ui/alert';
import { Autocomplete } from '@/components/ui/autocomplete';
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
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import { ResourceAutocomplete } from '@/components/resource-autocomplete';
import type { SimpleResponse } from '@/types/api';
import { getServerErrorMessage } from '@/utils/apiError';
import { receiptLabel, withUnit } from './invoiceFormat';

interface Props {
  invoice: SupplierInvoiceResponse;
  line: SupplierInvoiceLine | null;
  onOpenChange: (open: boolean) => void;
  onDone: (invoice: SupplierInvoiceResponse) => void;
}

interface Suggested {
  relocationId: number;
  entry: SupplierInvoiceSuggestionEntry;
}

export function InvoiceIdentifyDialog({ invoice, line, onOpenChange, onDone }: Props) {
  const changing = !!line && line.kind !== 'UNKNOWN';
  const [kind, setKind] = useState<SupplierInvoiceLineKind>('RESOURCE');
  const [item, setItem] = useState<SimpleResponse | null>(null);
  const [suggested, setSuggested] = useState<Suggested | null>(null);
  const [saving, setSaving] = useState(false);

  useEffect(() => {
    if (!line) return;
    setKind(line.kind === 'UNKNOWN' ? 'RESOURCE' : line.kind);
    setItem(null);
    setSuggested(null);
    if (line.kind !== 'UNKNOWN') return;
    let cancelled = false;
    supplierInvoicesApi
      .suggestions(invoice.supplier.id, [
        {
          key: String(line.id),
          lineId: line.id,
          kind: 'UNKNOWN',
          accResourceId: line.accResourceId,
          outstanding: line.amount,
          units: line.units,
        },
      ])
      .then((receipts) => {
        if (cancelled) return;
        const entries = receipts.flatMap((receipt) =>
          receipt.entries.map((entry) => ({ relocationId: receipt.relocationId, entry }))
        );
        const items = new Set(
          entries.map(({ entry }) => entry.resourceId ?? entry.equipmentModelId)
        );
        if (entries.length > 0 && items.size === 1) {
          const first = entries[0];
          setSuggested(first);
          setKind(first.entry.kind);
          setItem({
            id: (first.entry.resourceId ?? first.entry.equipmentModelId) as number,
            name: first.entry.itemName,
          });
        }
      })
      .catch(() => undefined);
    return () => {
      cancelled = true;
    };
  }, [line, invoice.supplier.id]);

  if (!line) return null;

  const sourceName = line.accResourceId || line.itemName;
  const backToIdentification = kind === 'UNKNOWN';
  const same =
    !backToIdentification &&
    item != null &&
    kind === line.kind &&
    item.id === (kind === 'RESOURCE' ? line.resourceId : line.equipmentModelId);

  const submit = async () => {
    if (!backToIdentification && !item) {
      toast.error('Оберіть позицію в довіднику.');
      return;
    }
    if (same) {
      toast.error('Оберіть іншу позицію або поверніть рядок на ідентифікацію.');
      return;
    }
    setSaving(true);
    try {
      const saved = await supplierInvoicesApi.identify(invoice.id, line.id, {
        kind,
        resourceId: kind === 'RESOURCE' ? item?.id : null,
        equipmentModelId: kind === 'EQUIPMENT' ? item?.id : null,
      });
      toast.success(
        changing
          ? backToIdentification
            ? 'Позицію повернуто на ідентифікацію'
            : 'Позицію змінено'
          : 'Позицію визначено'
      );
      onDone(saved);
      onOpenChange(false);
    } catch (error) {
      toast.error(getServerErrorMessage(error, 'Не вдалося змінити позицію'));
    } finally {
      setSaving(false);
    }
  };

  return (
    <Dialog open={!!line} onOpenChange={onOpenChange}>
      <DialogContent data-testid="supplier-invoice-identify-dialog" className="max-w-xl">
        <DialogHeader>
          <DialogTitle>{changing ? 'Змінити позицію' : 'Визначити позицію'}</DialogTitle>
          <DialogDescription>
            {invoice.number} · {withUnit(line.amount, line.unit)}
          </DialogDescription>
        </DialogHeader>
        <div className="space-y-4">
          <div className="space-y-1 text-sm">
            <p>
              Назва за документом · <strong>{sourceName}</strong>
            </p>
            {changing && (
              <p>
                Поточна позиція · <strong>{line.itemName}</strong>
              </p>
            )}
          </div>
          {suggested && (
            <p
              className="rounded-md bg-blue-50 px-3 py-2 text-sm text-blue-800"
              data-testid="supplier-invoice-identify-suggestion"
            >
              Пропозиція за надходженням {receiptLabel(suggested.relocationId)} ·{' '}
              {suggested.entry.itemName}.
            </p>
          )}
          <div className="grid gap-4 sm:grid-cols-[11rem_1fr]">
            <div className="space-y-1.5">
              <Label>Вид</Label>
              <Select
                value={kind}
                onValueChange={(value) => {
                  setKind(value as SupplierInvoiceLineKind);
                  setItem(null);
                }}
              >
                <SelectTrigger className="w-full" data-testid="supplier-invoice-identify-kind">
                  <SelectValue />
                </SelectTrigger>
                <SelectContent>
                  <SelectItem
                    value="RESOURCE"
                    data-testid="supplier-invoice-identify-kind-resource"
                  >
                    Ресурс
                  </SelectItem>
                  <SelectItem
                    value="EQUIPMENT"
                    data-testid="supplier-invoice-identify-kind-equipment"
                  >
                    Майно
                  </SelectItem>
                  {changing && (
                    <SelectItem
                      value="UNKNOWN"
                      data-testid="supplier-invoice-identify-kind-unknown"
                    >
                      Позначити для ідентифікації
                    </SelectItem>
                  )}
                </SelectContent>
              </Select>
            </div>
            {!backToIdentification && (
              <div className="space-y-1.5" data-testid="supplier-invoice-identify-item">
                <Label>
                  Позиція в довіднику<span className="ml-1 text-destructive">*</span>
                </Label>
                {kind === 'RESOURCE' ? (
                  <ResourceAutocomplete
                    value={item}
                    onChange={(resource) => setItem({ id: resource.id, name: resource.name })}
                  />
                ) : (
                  <Autocomplete<SimpleResponse>
                    value={item ?? { id: 0, name: '' }}
                    placeholder="Оберіть модель або комплект..."
                    minChars={0}
                    onChange={setItem}
                    onSearch={(query) =>
                      equipmentModelApi
                        .getPage({
                          page: 0,
                          size: 50,
                          modelName: query || undefined,
                          status: 'ACTIVE',
                        })
                        .then((page) => page.content.map((m) => ({ id: m.id, name: m.name })))
                    }
                  />
                )}
              </div>
            )}
          </div>
          {line.matches.length > 0 && (
            <Alert data-testid="supplier-invoice-identify-warning">
              <AlertDescription>
                <p>Після зміни позиції ці зіставлення буде знято.</p>
                <ul className="mt-1 list-disc pl-5">
                  {line.matches.map((match) => (
                    <li key={match.id}>
                      {receiptLabel(match.relocationId)} ·{' '}
                      {match.inventoryNumber
                        ? `Інв. № ${match.inventoryNumber}`
                        : withUnit(match.amount, line.unit)}
                    </li>
                  ))}
                </ul>
              </AlertDescription>
            </Alert>
          )}
        </div>
        <DialogFooter className="border-t pt-3">
          <Button
            data-testid="supplier-invoice-identify-cancel"
            variant="outline"
            onClick={() => onOpenChange(false)}
          >
            Скасувати
          </Button>
          <Button data-testid="supplier-invoice-identify-submit" disabled={saving} onClick={submit}>
            {saving && <Loader2 className="mr-2 h-4 w-4 animate-spin" />}
            {line.matches.length > 0 ? 'Зберегти й зняти зіставлення' : 'Зберегти'}
          </Button>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}
