import React from 'react';
import { Loader2, Trash2 } from 'lucide-react';
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from '@/components/ui/dialog';
import { Button } from '@/components/ui/button';
import { Checkbox } from '@/components/ui/checkbox';
import { Input } from '@/components/ui/input';
import { Label } from '@/components/ui/label';
import { Badge } from '@/components/ui/badge';
import { STATUS_BADGE } from '@/lib/statusBadge';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { InputField } from '@/components/ui/InputField';
import { Textarea } from '@/components/ui/textarea';
import {
  Combobox,
  ComboboxContent,
  ComboboxEmpty,
  ComboboxInput,
  ComboboxItem,
  ComboboxLabel,
  ComboboxList,
} from '@/components/ui/combobox';
import { type StorageSimpleResponse } from '@/types/api';
import { getTodayStr } from '@/utils/dateTimeUtil';
import { ResourceAutocomplete } from '@/components/resource-autocomplete';
import { cn } from '@/lib/utils';
import {
  type InvoiceLineStatus,
  type InvoiceParseResponse,
  type InvoiceResourceCandidate,
} from '@/api/relocationInvoiceImport';
import { MoneyInput } from '@/components/ui/money-input';
import { isEquipmentLine } from '@/pages/supplier-invoices/parsedLines';

export interface ImportedResource {
  id: number;
  name: string;
  unit: string;
}

export interface ImportedLine {
  rowIndex: number;
  rawName: string;
  accResourceId: string;
  quantity: string;
  lineTotal: string;
  resource: ImportedResource;
  /** Picked by the user, so it is worth remembering for the next invoice. */
  manual: boolean;
}

export interface InvoiceImportResult {
  lines: ImportedLine[];
  number: string;
  date: string;
  description: string;
  fromStorageId: string;
  remember: boolean;
}

type DraftStatus = InvoiceLineStatus | 'MANUAL';

interface DraftLine {
  rowIndex: number;
  rawName: string;
  accResourceId: string;
  invoiceUnit: string;
  unitPrice: number | null;
  quantity: string;
  lineTotal: string;
  status: DraftStatus;
  articleCode: string;
  candidates: InvoiceResourceCandidate[];
  resource: ImportedResource | null;
}

interface Props {
  open: boolean;
  onOpenChange: (open: boolean) => void;
  data: InvoiceParseResponse | null;
  fromStorages: StorageSimpleResponse[];
  /** Form values the header fields start from when the file has none. */
  current: { number: string; date: string; description: string; fromStorageId: string };
  onApply: (result: InvoiceImportResult) => void | Promise<void>;
}

const STATUS_LABEL: Record<DraftStatus, string> = {
  MANUAL: 'Зіставлено вручну',
  MATCHED: 'Знайдено',
  SUGGESTED: 'Є варіанти',
  UNMATCHED: 'Не знайдено',
};

const STATUS_BADGE_STYLES: Record<DraftStatus, string> = {
  MANUAL: STATUS_BADGE.amber,
  MATCHED: STATUS_BADGE.green,
  SUGGESTED: STATUS_BADGE.gray,
  UNMATCHED: STATUS_BADGE.red,
};

const toMoney = (value: number | null) =>
  value == null ? '' : String(Math.round(value * 100) / 100);

function toDrafts(data: InvoiceParseResponse): DraftLine[] {
  const resourceLines = data.lines.filter((l) => !isEquipmentLine(l));
  return resourceLines.map((l) => {
    const candidates = l.resourceCandidates ?? [];
    const matched =
      l.status === 'MATCHED' && l.resourceId != null
        ? candidates.find((c) => c.resourceId === l.resourceId)
        : undefined;
    return {
      rowIndex: l.rowIndex,
      rawName: l.rawName ?? '',
      // The name is the last resort for a line the file gives no code for.
      accResourceId: l.accResourceId || l.articleCode || l.rawName || '',
      articleCode: l.articleCode ?? '',
      invoiceUnit: l.unit ?? '',
      unitPrice: l.unitPrice,
      quantity: l.quantity == null ? '' : String(l.quantity),
      lineTotal: toMoney(l.lineTotal),
      status: l.status,
      candidates,
      resource:
        l.status === 'MATCHED' && l.resourceId != null
          ? {
              id: l.resourceId,
              name: matched?.name ?? l.rawName ?? `#${l.resourceId}`,
              unit: matched?.unit ?? l.unit ?? '',
            }
          : null,
    };
  });
}

export const InvoiceImportDialog: React.FC<Props> = ({
  open,
  onOpenChange,
  data,
  fromStorages,
  current,
  onApply,
}) => {
  const dialogContentRef = React.useRef<HTMLDivElement>(null);
  const [lines, setLines] = React.useState<DraftLine[]>([]);
  const [applying, setApplying] = React.useState(false);
  const [remember, setRemember] = React.useState(true);
  const [number, setNumber] = React.useState('');
  const [date, setDate] = React.useState('');
  const [description, setDescription] = React.useState('');
  const [fromStorageId, setFromStorageId] = React.useState('');

  const storageItems = React.useMemo(
    () => fromStorages.map((s) => ({ label: s.name, value: String(s.id) })),
    [fromStorages]
  );

  React.useEffect(() => {
    if (data) {
      setLines(toDrafts(data));
      setRemember(true);
      setNumber(data.number ?? current.number);
      setDate(data.date && data.date <= getTodayStr() ? data.date : current.date);
      setDescription(data.description ?? current.description);
      const supplierId = data.supplierId == null ? '' : String(data.supplierId);
      setFromStorageId(
        current.fromStorageId ||
          (fromStorages.some((s) => String(s.id) === supplierId) ? supplierId : '')
      );
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [data]);

  const update = (rowIndex: number, patch: Partial<DraftLine>) =>
    setLines((prev) => prev.map((l) => (l.rowIndex === rowIndex ? { ...l, ...patch } : l)));

  const remove = (rowIndex: number) =>
    setLines((prev) => prev.filter((l) => l.rowIndex !== rowIndex));

  const lineErrors = React.useMemo(() => {
    const byResource = new Map<number, number>();
    const byAcc = new Map<string, number>();
    lines.forEach((l) => {
      if (l.resource) byResource.set(l.resource.id, (byResource.get(l.resource.id) ?? 0) + 1);
      if (l.accResourceId) byAcc.set(l.accResourceId, (byAcc.get(l.accResourceId) ?? 0) + 1);
    });
    const errors = new Map<number, string>();
    lines.forEach((l) => {
      if (!l.resource) errors.set(l.rowIndex, 'Оберіть ресурс або видаліть рядок');
      else if (!(Number(l.quantity) > 0)) errors.set(l.rowIndex, 'Вкажіть кількість');
      else if ((byResource.get(l.resource.id) ?? 0) > 1)
        errors.set(l.rowIndex, 'Цей ресурс уже є в іншому рядку');
      else if (l.accResourceId && (byAcc.get(l.accResourceId) ?? 0) > 1)
        errors.set(l.rowIndex, 'Ця бухгалтерська назва повторюється');
    });
    return errors;
  }, [lines]);

  const canApply = lines.length > 0 && lineErrors.size === 0 && !!fromStorageId && !!date;
  const unrecognized = data?.unrecognizedRows ?? [];
  const equipmentCount = data?.lines.filter(isEquipmentLine).length ?? 0;

  const apply = async () => {
    setApplying(true);
    try {
      await onApply({
        number,
        date,
        description,
        fromStorageId,
        remember,
        lines: lines.map((l) => ({
          rowIndex: l.rowIndex,
          rawName: l.rawName,
          accResourceId: l.accResourceId,
          quantity: l.quantity,
          lineTotal: l.lineTotal,
          resource: l.resource as ImportedResource,
          manual: l.status === 'MANUAL',
        })),
      });
    } finally {
      setApplying(false);
    }
  };

  return (
    <Dialog open={open} onOpenChange={onOpenChange}>
      <DialogContent
        ref={dialogContentRef}
        className="w-[96vw] max-w-[96vw] sm:max-w-[1600px] max-h-[92vh] overflow-y-auto"
        data-testid="invoice-import-dialog"
      >
        <DialogHeader>
          <DialogTitle>Імпорт з Excel</DialogTitle>
          <DialogDescription>
            Перевірте розпізнані рядки. Рядки без ресурсу виправте або видаліть.
          </DialogDescription>
        </DialogHeader>

        <div className="flex flex-col md:flex-row gap-2">
          <div className="w-full md:w-1/3">
            <InputField
              label="Дата"
              type="date"
              max={getTodayStr()}
              value={date}
              onChange={(e) => setDate(e.target.value)}
              data-testid="invoice-import-date"
              required
            />
          </div>
          <div className="w-full md:w-1/3">
            <InputField
              label="№ Накладної"
              value={number}
              onChange={(e) => setNumber(e.target.value)}
              data-testid="invoice-import-number"
            />
          </div>
          <div className="space-y-2 w-full md:w-1/3">
            <Combobox
              items={storageItems}
              itemToStringValue={(s) => s.label}
              value={storageItems.find((s) => s.value === fromStorageId) ?? null}
              virtualized
              onValueChange={(s) => setFromStorageId(s?.value ?? '')}
            >
              <ComboboxLabel className="font-medium leading-none" required>
                Зі складу (Джерело)
              </ComboboxLabel>
              <ComboboxInput placeholder="Оберіть склад..." data-testid="invoice-import-from" />
              <ComboboxContent side="bottom" className="max-h-96" container={dialogContentRef}>
                <ComboboxEmpty>Не знайдено</ComboboxEmpty>
                <ComboboxList>
                  {(s) => (
                    <ComboboxItem key={s.value} value={s}>
                      {s.label}
                    </ComboboxItem>
                  )}
                </ComboboxList>
              </ComboboxContent>
            </Combobox>
          </div>
        </div>

        {equipmentCount > 0 && (
          <p className="text-sm text-muted-foreground">
            Позицій майна у файлі: {equipmentCount}. Тут їх не приймають: для них є форма «Нове
            майно».
          </p>
        )}

        <Table>
          <TableHeader>
            <TableRow>
              <TableHead>Назва в накладній</TableHead>
              <TableHead className="w-24">Статус</TableHead>
              <TableHead className="min-w-72">Ресурс</TableHead>
              <TableHead className="w-28">Кількість</TableHead>
              <TableHead className="w-20">Од.</TableHead>
              <TableHead className="w-28">Ціна</TableHead>
              <TableHead className="w-32">Сума</TableHead>
              <TableHead className="w-10" />
            </TableRow>
          </TableHeader>
          <TableBody>
            {lines.map((l) => {
              const error = lineErrors.get(l.rowIndex);
              return (
                <TableRow
                  key={l.rowIndex}
                  data-testid={`invoice-import-row-${l.rowIndex}`}
                  className={cn(!l.resource && 'bg-red-50', error && l.resource && 'bg-amber-50')}
                >
                  <TableCell className="whitespace-normal align-top">
                    <div className="font-medium">{l.rawName || '—'}</div>
                    {l.articleCode && (
                      <div className="text-xs text-muted-foreground">Артикул: {l.articleCode}</div>
                    )}
                  </TableCell>
                  <TableCell className="align-top">
                    <Badge className={STATUS_BADGE_STYLES[l.status]}>
                      {STATUS_LABEL[l.status]}
                    </Badge>
                  </TableCell>
                  <TableCell className="align-top space-y-1">
                    <ResourceAutocomplete
                      value={l.resource ? { id: l.resource.id, name: l.resource.name } : null}
                      error={!l.resource}
                      onChange={(r) =>
                        update(l.rowIndex, {
                          status: 'MANUAL',
                          resource: { id: r.id, name: r.name, unit: r.unit.shortName },
                        })
                      }
                    />
                    {l.candidates.length > 0 && (
                      <div className="flex flex-col items-start gap-1">
                        <span className="text-xs text-muted-foreground">Схожі ресурси:</span>
                        {l.candidates.slice(0, 3).map((c) => (
                          <Button
                            key={c.resourceId}
                            type="button"
                            size="xs"
                            variant={l.resource?.id === c.resourceId ? 'default' : 'outline'}
                            className="h-auto max-w-full whitespace-normal py-1 text-left"
                            data-testid={`invoice-import-row-${l.rowIndex}-candidate-${c.resourceId}`}
                            onClick={() =>
                              update(l.rowIndex, {
                                status: 'MANUAL',
                                resource: { id: c.resourceId, name: c.name, unit: c.unit ?? '' },
                              })
                            }
                          >
                            {c.name}
                          </Button>
                        ))}
                      </div>
                    )}
                    {error && <p className="text-xs text-red-500 font-bold">{error}</p>}
                  </TableCell>
                  <TableCell className="align-top">
                    <Input
                      type="number"
                      step="any"
                      min="0"
                      className="h-8"
                      value={l.quantity}
                      error={!(Number(l.quantity) > 0)}
                      data-testid={`invoice-import-row-${l.rowIndex}-quantity`}
                      onChange={(e) => update(l.rowIndex, { quantity: e.target.value })}
                    />
                  </TableCell>
                  <TableCell className="align-top text-sm pt-4">
                    {l.resource?.unit || l.invoiceUnit}
                  </TableCell>
                  <TableCell className="align-top text-sm pt-4">{toMoney(l.unitPrice)}</TableCell>
                  <TableCell className="align-top">
                    <MoneyInput
                      className="h-8"
                      value={l.lineTotal}
                      data-testid={`invoice-import-row-${l.rowIndex}-total`}
                      onValueChange={(v) => update(l.rowIndex, { lineTotal: v })}
                    />
                  </TableCell>
                  <TableCell className="align-top">
                    <Button
                      type="button"
                      variant="destructive"
                      size="icon"
                      className="size-8"
                      data-testid={`invoice-import-row-${l.rowIndex}-delete`}
                      onClick={() => remove(l.rowIndex)}
                    >
                      <Trash2 />
                    </Button>
                  </TableCell>
                </TableRow>
              );
            })}
            {lines.length === 0 && (
              <TableRow>
                <TableCell colSpan={8} className="text-center text-muted-foreground">
                  Рядків для імпорту немає
                </TableCell>
              </TableRow>
            )}
          </TableBody>
        </Table>

        {unrecognized.length > 0 && (
          <div className="space-y-2" data-testid="invoice-import-unrecognized">
            <div className="text-sm font-medium">Не розпізнано ({unrecognized.length})</div>
            <div className="max-h-48 overflow-auto scrollbar-thin rounded-md border">
              <Table>
                <TableBody>
                  {unrecognized.map((row, i) => (
                    <TableRow key={i} data-testid={`invoice-import-unrecognized-row-${i}`}>
                      {row.map((cell, j) => (
                        <TableCell key={j} className="text-xs whitespace-normal">
                          {cell}
                        </TableCell>
                      ))}
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </div>
          </div>
        )}

        <div className="space-y-2">
          <Label htmlFor="invoice-import-description">Примітки</Label>
          <Textarea
            id="invoice-import-description"
            autoComplete="off"
            value={description}
            data-testid="invoice-import-description"
            onChange={(e) => setDescription(e.target.value)}
          />
        </div>

        <DialogFooter className="items-center sm:justify-between">
          <div className="flex items-center gap-2">
            <Checkbox
              id="invoice-import-remember"
              checked={remember}
              onCheckedChange={(v) => setRemember(!!v)}
              data-testid="invoice-import-remember"
            />
            <Label htmlFor="invoice-import-remember">
              Запам'ятати зіставлення вибраних ресурсів
            </Label>
          </div>
          <div className="flex gap-2">
            <Button
              type="button"
              variant="outline"
              data-testid="invoice-import-cancel"
              onClick={() => onOpenChange(false)}
            >
              Скасувати
            </Button>
            <Button
              type="button"
              disabled={!canApply || applying}
              data-testid="invoice-import-apply"
              onClick={apply}
            >
              {applying && <Loader2 className="animate-spin" />}
              Додати до переміщення
            </Button>
          </div>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
};
