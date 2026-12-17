import { useEffect, useMemo, useState } from 'react';
import { Loader2 } from 'lucide-react';
import { toast } from 'sonner';

import {
  supplierInvoicesApi,
  type SupplierInvoiceCandidate,
  type SupplierInvoiceLine,
  type SupplierInvoiceMatchEntry,
} from '@/api/supplierInvoices';
import { Button } from '@/components/ui/button';
import { Checkbox } from '@/components/ui/checkbox';
import { DateRangePicker } from '@/components/ui/date-range-picker';
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from '@/components/ui/dialog';
import { Input } from '@/components/ui/input';
import { Label } from '@/components/ui/label';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { AccountingReconciliationSelect } from '@/pages/relocation/components/AccountingReconciliationSelect';
import { getServerErrorMessage } from '@/utils/apiError';
import { formatDateToUI } from '@/utils/dateTimeUtil';
import { formatAmount, receiptLabel, withUnit } from './invoiceFormat';
import { BasisBadge } from './InvoiceSuggestionList';
import { numberKey } from './parsedLines';

interface Props {
  open: boolean;
  onOpenChange: (open: boolean) => void;
  invoiceId: number;
  invoiceTitle: string;
  line: SupplierInvoiceLine | null;
  focusRelocationId?: number | null;
  draft?: boolean;
  needsScan?: boolean;
  onMatched: () => void;
}

const candidateKey = (candidate: SupplierInvoiceCandidate) =>
  `${candidate.relocationId}:${candidate.batchId ?? ''}:${candidate.equipmentId ?? ''}`;

const toNumber = (value: string) => Number(value.replace(',', '.'));

export function SupplierInvoiceMatchDialog({
  open,
  onOpenChange,
  invoiceId,
  invoiceTitle,
  line,
  focusRelocationId,
  draft = false,
  needsScan = false,
  onMatched,
}: Props) {
  const [candidates, setCandidates] = useState<SupplierInvoiceCandidate[] | null>(null);
  const [from, setFrom] = useState<string | undefined>();
  const [to, setTo] = useState<string | undefined>();
  const [amounts, setAmounts] = useState<Record<string, string>>({});
  const [picked, setPicked] = useState<Set<string>>(new Set());
  const [accResourceId, setAccResourceId] = useState('');
  const [accResourceName, setAccResourceName] = useState('');
  const [saving, setSaving] = useState(false);
  const [scan, setScan] = useState<File | null>(null);
  const equipment = line?.kind === 'EQUIPMENT';
  const unit = line?.unit ?? null;
  const named = useMemo(
    () =>
      new Set(
        (line?.units ?? [])
          .flatMap((unit) => [unit.serialNumber, unit.inventoryNumber])
          .filter(Boolean)
          .map(numberKey)
      ),
    [line]
  );
  const isNamed = (candidate: SupplierInvoiceCandidate) =>
    named.has(numberKey(candidate.serialNumber)) || named.has(numberKey(candidate.inventoryNumber));

  useEffect(() => {
    if (!open || !line) return;
    setCandidates(null);
    setAmounts({});
    setPicked(new Set());
    setAccResourceId(line.accResourceId ?? '');
    setAccResourceName('');
    setScan(null);
    supplierInvoicesApi
      .candidates(invoiceId, line.id, { from, to })
      .then((list) => {
        setCandidates(list);
        if (focusRelocationId) {
          const focused = list.filter(
            (candidate) => candidate.relocationId === focusRelocationId && candidate.available > 0
          );
          if (equipment) {
            setPicked(new Set(focused.map(candidateKey)));
          } else if (focused.length === 1) {
            setAmounts({ [candidateKey(focused[0])]: String(focused[0].available) });
          }
        }
      })
      .catch((error) =>
        toast.error(getServerErrorMessage(error, 'Не вдалося завантажити надходження'))
      );
  }, [open, line, invoiceId, from, to, focusRelocationId, equipment]);

  const entries = useMemo<SupplierInvoiceMatchEntry[]>(() => {
    if (!candidates) return [];
    if (equipment) {
      return candidates
        .filter((candidate) => picked.has(candidateKey(candidate)))
        .map((candidate) => ({
          relocationId: candidate.relocationId,
          equipmentId: candidate.equipmentId,
          amount: 1,
        }));
    }
    return candidates
      .map((candidate) => ({ candidate, value: toNumber(amounts[candidateKey(candidate)] ?? '') }))
      .filter(({ value }) => value > 0)
      .map(({ candidate, value }) => ({
        relocationId: candidate.relocationId,
        batchId: candidate.batchId,
        amount: value,
      }));
  }, [candidates, amounts, picked, equipment]);

  if (!line) return null;

  const remainder = Math.max(line.amount - line.matched, 0);
  const total = entries.reduce((sum, entry) => sum + entry.amount, 0);
  const overDeclared = total > remainder + 1e-9;
  const overAvailable =
    !equipment &&
    (candidates ?? []).some(
      (candidate) => toNumber(amounts[candidateKey(candidate)] ?? '') > candidate.available + 1e-9
    );

  const submit = async () => {
    if (draft && needsScan && !scan) {
      toast.error('Додайте скан або фото накладної.');
      return;
    }
    setSaving(true);
    try {
      if (draft && scan) await supplierInvoicesApi.addFiles(invoiceId, [scan]);
      await supplierInvoicesApi.match(invoiceId, line.id, {
        matches: entries,
        accResourceId: equipment ? null : accResourceId || null,
        enter: draft,
      });
      toast.success(draft ? 'Накладну внесено, позицію зіставлено' : 'Зіставлення збережено');
      onOpenChange(false);
      onMatched();
    } catch (error) {
      toast.error(getServerErrorMessage(error, 'Не вдалося зіставити'));
    } finally {
      setSaving(false);
    }
  };

  const split = !equipment && entries.length > 1;

  return (
    <Dialog open={open} onOpenChange={onOpenChange}>
      <DialogContent
        data-testid="supplier-invoice-match-dialog"
        className="max-h-[90vh] max-w-5xl overflow-y-auto"
      >
        <DialogHeader>
          <DialogTitle>
            {split ? 'Розподіл між поставками' : `Зіставлення ${invoiceTitle}`}
          </DialogTitle>
          <DialogDescription>
            {line.itemName} · {equipment ? 'Майно' : 'Ресурс'} · Зіставлено{' '}
            {formatAmount(line.matched)} із {withUnit(line.amount, unit)}
          </DialogDescription>
        </DialogHeader>

        <div className="flex flex-wrap items-end gap-3">
          <div className="w-64 space-y-1.5">
            <Label>Надходження для зіставлення</Label>
            <DateRangePicker
              data-testid="supplier-invoice-match-dates"
              from={from}
              to={to}
              placeholder="Усі дати"
              onChange={(nextFrom, nextTo) => {
                setFrom(nextFrom);
                setTo(nextTo);
              }}
              className="w-full"
            />
          </div>
          {(from || to) && (
            <Button
              data-testid="supplier-invoice-match-all-dates"
              variant="outline"
              size="sm"
              onClick={() => {
                setFrom(undefined);
                setTo(undefined);
              }}
            >
              Усі дати
            </Button>
          )}
          {!equipment && (
            <div className="min-w-64 flex-1 space-y-1.5">
              <Label>Бухгалтерська назва</Label>
              <AccountingReconciliationSelect
                resourceId={line.resourceId}
                externalId={accResourceId}
                externalName={accResourceName}
                testId="supplier-invoice-match-accounting"
                onChange={(externalId, externalName) => {
                  setAccResourceId(externalId);
                  setAccResourceName(externalName);
                }}
              />
            </div>
          )}
        </div>

        {candidates === null ? (
          <div className="flex justify-center p-8">
            <Loader2 className="h-6 w-6 animate-spin text-muted-foreground" />
          </div>
        ) : candidates.length === 0 ? (
          <p className="p-6 text-center text-sm text-muted-foreground">
            Немає надходжень від цього постачальника з цим товаром, які можна зіставити.
          </p>
        ) : (
          <div className="overflow-x-auto">
            <Table>
              <TableHeader>
                <TableRow>
                  {equipment && <TableHead className="w-10" />}
                  <TableHead>Надходження</TableHead>
                  <TableHead>Локація</TableHead>
                  {equipment ? (
                    <TableHead>Інв. № / серійний №</TableHead>
                  ) : (
                    <>
                      <TableHead className="text-right">Отримано</TableHead>
                      <TableHead className="text-right">Без документів</TableHead>
                      <TableHead className="text-right">Доступно до зіставлення</TableHead>
                      <TableHead className="w-32 min-w-32">
                        Зіставити{unit ? `, ${unit}` : ''}
                      </TableHead>
                    </>
                  )}
                </TableRow>
              </TableHeader>
              <TableBody>
                {candidates.map((candidate) => {
                  const key = candidateKey(candidate);
                  const linked = candidate.onLine > 0;
                  return (
                    <TableRow
                      key={key}
                      data-testid={`supplier-invoice-match-row-${candidate.relocationId}-${candidate.equipmentId ?? candidate.batchId}`}
                      className={
                        candidate.relocationId === focusRelocationId ? 'bg-blue-50/50' : ''
                      }
                    >
                      {equipment && (
                        <TableCell>
                          <Checkbox
                            data-testid={`supplier-invoice-match-unit-${candidate.equipmentId}`}
                            checked={linked || picked.has(key)}
                            disabled={linked || candidate.available <= 0}
                            onCheckedChange={(checked) =>
                              setPicked((prev) => {
                                const next = new Set(prev);
                                if (checked === true) next.add(key);
                                else next.delete(key);
                                return next;
                              })
                            }
                          />
                        </TableCell>
                      )}
                      <TableCell>
                        <div className="font-medium">{receiptLabel(candidate.relocationId)}</div>
                        <div className="text-xs text-muted-foreground">
                          {candidate.date ? formatDateToUI(candidate.date) : '—'}
                          {candidate.batchName ? ` · ${candidate.batchName}` : ''}
                          {candidate.invoiceNumber ? ` · № ${candidate.invoiceNumber}` : ''}
                        </div>
                      </TableCell>
                      <TableCell className="text-sm">{candidate.recipient.name}</TableCell>
                      {equipment ? (
                        <TableCell className="text-sm">
                          Інв. № {candidate.inventoryNumber ?? '—'}
                          {candidate.serialNumber ? ` · ${candidate.serialNumber}` : ''}
                          {isNamed(candidate) && (
                            <span className="ml-2">
                              <BasisBadge basis="SERIAL" />
                            </span>
                          )}
                          {linked && (
                            <span className="ml-2 text-xs text-green-700">зіставлено</span>
                          )}
                        </TableCell>
                      ) : (
                        <>
                          <TableCell className="text-right text-sm">
                            {withUnit(candidate.received, unit)}
                          </TableCell>
                          <TableCell className="text-right text-sm">
                            {withUnit(candidate.received - candidate.covered, unit)}
                          </TableCell>
                          <TableCell className="text-right text-sm">
                            {withUnit(candidate.available, unit)}
                          </TableCell>
                          <TableCell>
                            <Input
                              data-testid={`supplier-invoice-match-amount-${candidate.relocationId}-${candidate.batchId}`}
                              inputMode="decimal"
                              disabled={candidate.available <= 0}
                              value={amounts[key] ?? ''}
                              onChange={(event) =>
                                setAmounts((prev) => ({ ...prev, [key]: event.target.value }))
                              }
                            />
                          </TableCell>
                        </>
                      )}
                    </TableRow>
                  );
                })}
              </TableBody>
            </Table>
          </div>
        )}

        <p className="text-sm text-muted-foreground">
          Для закриття треба зіставити {withUnit(line.amount, unit)} із{' '}
          {withUnit(line.amount, unit)} накладної. Залишок позиції: {withUnit(remainder, unit)}.
        </p>
        {draft && (
          <div
            className="space-y-2 rounded-md border bg-muted/40 p-3 text-sm"
            data-testid="supplier-invoice-match-draft"
          >
            <p>Підтвердження внесе накладну та збереже вибране зіставлення.</p>
            {needsScan && (
              <div className="space-y-1.5">
                <Label>
                  Скан або фото накладної<span className="ml-1 text-destructive">*</span>
                </Label>
                <Input
                  data-testid="supplier-invoice-match-scan"
                  type="file"
                  accept="image/jpeg,image/png,application/pdf"
                  onChange={(event) => setScan(event.target.files?.[0] ?? null)}
                />
              </div>
            )}
          </div>
        )}
        {(overDeclared || overAvailable) && (
          <p className="text-sm text-destructive" data-testid="supplier-invoice-match-error">
            {overDeclared
              ? `Перевищено кількість за накладною: залишилось ${withUnit(remainder, unit)}`
              : 'Кількість перевищує доступну до зіставлення'}
          </p>
        )}

        <DialogFooter className="border-t pt-3">
          <Button
            data-testid="supplier-invoice-match-cancel"
            variant="outline"
            onClick={() => onOpenChange(false)}
          >
            Скасувати
          </Button>
          <Button
            data-testid="supplier-invoice-match-submit"
            disabled={saving || entries.length === 0 || overDeclared || overAvailable}
            onClick={submit}
          >
            {saving && <Loader2 className="mr-2 h-4 w-4 animate-spin" />}
            {draft
              ? 'Внести й зіставити'
              : equipment
                ? 'Зіставити обрані одиниці'
                : split
                  ? 'Підтвердити розподіл'
                  : 'Підтвердити зіставлення'}
          </Button>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}
