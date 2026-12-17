import { useEffect, useMemo, useRef, useState } from 'react';
import { Link } from 'react-router';
import { FileSpreadsheet, Loader2, Paperclip, Plus, Search, XCircle } from 'lucide-react';
import { toast } from 'sonner';

import {
  supplierInvoicesApi,
  type SupplierInvoiceDuplicate,
  type SupplierInvoiceLineKind,
  type SupplierInvoiceRequest,
  type SupplierInvoiceResponse,
  type SupplierInvoiceSuggestionReceipt,
} from '@/api/supplierInvoices';
import { Alert, AlertDescription, AlertTitle } from '@/components/ui/alert';
import { Button } from '@/components/ui/button';
import { Checkbox } from '@/components/ui/checkbox';
import {
  Combobox,
  ComboboxContent,
  ComboboxEmpty,
  ComboboxInput,
  ComboboxItem,
  ComboboxList,
} from '@/components/ui/combobox';
import { DatePicker } from '@/components/ui/date-picker';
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
import { useDebounce } from '@/hooks/use-debounce';
import type { SimpleResponse } from '@/types/api';
import { getServerErrorMessage } from '@/utils/apiError';
import { formatDateToUI, getTodayStr } from '@/utils/dateTimeUtil';
import { InvoiceLineFields } from './InvoiceLineFields';
import {
  emptyLine,
  lineFromInvoice,
  lineFromParsed,
  linesError,
  toLineRequest,
  toNumber,
  type LineDraft,
} from './invoiceLines';
import { isInvoiceRow } from './parsedLines';
import { InvoicePreviewDialog } from './InvoicePreviewDialog';
import { InvoiceStatusBadge } from './InvoiceStatusBadge';
import { InvoiceSuggestionList } from './InvoiceSuggestionList';
import { receiptLabel } from './invoiceFormat';

export interface InvoicePrefill {
  supplier: SimpleResponse;
  number?: string | null;
  sourceRelocationId?: number | null;
  lines?: {
    kind: SupplierInvoiceLineKind;
    item: SimpleResponse | null;
    amount: number;
    serials?: string[];
    documentName?: string | null;
    accResourceId?: string | null;
  }[];
}

interface Props {
  open: boolean;
  onOpenChange: (open: boolean) => void;
  invoice?: SupplierInvoiceResponse | null;
  prefill?: InvoicePrefill | null;
  onSaved: (invoice: SupplierInvoiceResponse) => void;
}

const ACCEPT = 'image/jpeg,image/png,application/pdf';
const HEADER_REQUIRED = 'Вкажіть постачальника, номер і дату.';

export function SupplierInvoiceFormDialog({
  open,
  onOpenChange,
  invoice,
  prefill,
  onSaved,
}: Props) {
  const editing = !!invoice;
  const fromReceipt = !editing && !!prefill?.sourceRelocationId;
  const [suppliers, setSuppliers] = useState<SimpleResponse[]>([]);
  const [services, setServices] = useState<SimpleResponse[]>([]);
  const [supplier, setSupplier] = useState<SimpleResponse | null>(null);
  const [number, setNumber] = useState('');
  const [documentDate, setDocumentDate] = useState(getTodayStr());
  const [serviceIds, setServiceIds] = useState<number[]>([]);
  const [comment, setComment] = useState('');
  const [lines, setLines] = useState<LineDraft[]>([]);
  const [files, setFiles] = useState<File[]>([]);
  const [duplicate, setDuplicate] = useState<SupplierInvoiceDuplicate | null>(null);
  const [previewId, setPreviewId] = useState<number | null>(null);
  const [importInfo, setImportInfo] = useState<string | null>(null);
  const [importing, setImporting] = useState(false);
  const [suggestions, setSuggestions] = useState<SupplierInvoiceSuggestionReceipt[] | null>(null);
  const [searching, setSearching] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [saving, setSaving] = useState(false);
  const fileInputRef = useRef<HTMLInputElement>(null);
  const excelInputRef = useRef<HTMLInputElement>(null);
  const contentRef = useRef<HTMLDivElement>(null);
  const errorRef = useRef<HTMLDivElement>(null);

  useEffect(() => {
    if (!open) return;
    setSupplier(invoice?.supplier ?? prefill?.supplier ?? null);
    setNumber(invoice?.number ?? prefill?.number ?? '');
    setDocumentDate(invoice?.documentDate ?? getTodayStr());
    setServiceIds(invoice?.services.map((service) => service.id) ?? []);
    setComment(invoice?.comment ?? '');
    setLines(
      invoice
        ? invoice.lines.map(lineFromInvoice)
        : prefill?.lines?.length
          ? prefill.lines.map((line) => ({
              ...emptyLine(),
              kind: line.kind,
              item: line.item,
              amount: String(line.amount),
              serials: (line.serials ?? []).join('; '),
              documentName: line.documentName ?? '',
              accResourceId: line.kind === 'RESOURCE' ? (line.accResourceId ?? '') : '',
              accResourceName: line.kind === 'RESOURCE' ? (line.documentName ?? '') : '',
            }))
          : [emptyLine()]
    );
    setFiles([]);
    setDuplicate(null);
    setPreviewId(null);
    setImportInfo(null);
    setSuggestions(null);
    setError(null);
    Promise.all([supplierInvoicesApi.suppliers(), supplierInvoicesApi.services()])
      .then(([supplierList, serviceList]) => {
        setSuppliers(supplierList);
        setServices(serviceList);
        if (!invoice && serviceList.length > 0) setServiceIds([serviceList[0].id]);
      })
      .catch((err) => toast.error(getServerErrorMessage(err, 'Не вдалося завантажити дані')));
  }, [open, invoice, prefill]);

  const dupKey = useDebounce(
    `${supplier?.id ?? ''}|${number.trim()}|${fromReceipt ? '' : documentDate}`,
    400
  );
  useEffect(() => {
    const [supplierId, value, date] = dupKey.split('|');
    if (!open || !supplierId || !value || (!fromReceipt && !date)) {
      setDuplicate(null);
      return;
    }
    let cancelled = false;
    supplierInvoicesApi
      .duplicate(Number(supplierId), value, fromReceipt ? null : date, invoice?.id)
      .then((result) => !cancelled && setDuplicate(result.exists ? result : null))
      .catch(() => !cancelled && setDuplicate(null));
    return () => {
      cancelled = true;
    };
  }, [dupKey, open, invoice?.id, fromReceipt]);

  useEffect(() => {
    if (error) errorRef.current?.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
  }, [error]);

  const supplierLocked = fromReceipt;
  const supplierOptions = useMemo(() => {
    if (supplier && !suppliers.some((s) => s.id === supplier.id)) return [supplier, ...suppliers];
    return suppliers;
  }, [suppliers, supplier]);
  const serviceOptions = useMemo(() => {
    const extra = (invoice?.services ?? []).filter((s) => !services.some((o) => o.id === s.id));
    return [...services, ...extra];
  }, [services, invoice]);
  const lineNames = useMemo(
    () =>
      Object.fromEntries(
        lines.map((line) => [line.key, line.item?.name ?? line.documentName ?? ''])
      ) as Record<string, string>,
    [lines]
  );

  const updateLine = (key: string, patch: Partial<LineDraft>) =>
    setLines((prev) => prev.map((line) => (line.key === key ? { ...line, ...patch } : line)));

  const toggleService = (id: number, checked: boolean) =>
    setServiceIds((prev) => (checked ? [...prev, id] : prev.filter((value) => value !== id)));

  const searchReceipts = async () => {
    if (!supplier) {
      setSuggestions([]);
      return;
    }
    setSearching(true);
    try {
      setSuggestions(
        await supplierInvoicesApi.suggestions(
          supplier.id,
          lines
            .filter((line) => toNumber(line.amount) > 0)
            .map((line) => {
              const request = toLineRequest(line);
              return {
                key: line.key,
                lineId: line.id,
                kind: line.kind,
                resourceId: request.resourceId,
                equipmentModelId: request.equipmentModelId,
                accResourceId: request.accResourceId,
                outstanding: Math.max(0, toNumber(line.amount) - line.matched),
                units: request.units,
              };
            })
        )
      );
    } catch (err) {
      toast.error(getServerErrorMessage(err, 'Не вдалося знайти надходження'));
    } finally {
      setSearching(false);
    }
  };

  const importExcel = async (file: File) => {
    setImporting(true);
    setError(null);
    setImportInfo(`Зчитуємо «${file.name}»…`);
    try {
      const parsed = await supplierInvoicesApi.parse(file);
      const imported = parsed.lines.filter(isInvoiceRow).map(lineFromParsed);
      if (imported.length === 0) {
        setImportInfo(null);
        setError('У файлі немає позицій для імпорту.');
        return;
      }
      setLines((prev) =>
        fromReceipt
          ? imported
          : [...prev.filter((line) => line.item || line.documentName.trim()), ...imported]
      );
      if (parsed.number && (fromReceipt || !number.trim())) setNumber(parsed.number);
      if (parsed.date) setDocumentDate(parsed.date);
      if (parsed.supplierId && !supplierLocked && !supplier) {
        const found = suppliers.find((s) => s.id === parsed.supplierId);
        if (found) setSupplier(found);
      }
      const serials = parsed.lines.reduce((sum, line) => sum + line.serialNumbers.length, 0);
      const unknown = imported.filter((line) => line.kind === 'UNKNOWN').length;
      setImportInfo(
        `Розібрано «${file.name}». ${fromReceipt ? 'Рядків із накладної' : 'Додано позицій'}: ${imported.length}. Зчитано серійних номерів: ${serials}.${unknown ? ` Потребують ідентифікації: ${unknown}.` : ''}`
      );
      setSuggestions(null);
    } catch (err) {
      setImportInfo(null);
      setError(getServerErrorMessage(err, 'Не вдалося прочитати Excel.'));
    } finally {
      setImporting(false);
    }
  };

  const buildRequest = (enter: boolean): SupplierInvoiceRequest => ({
    supplierId: supplier?.id ?? null,
    number: number.trim(),
    documentDate,
    comment: comment.trim() || null,
    serviceIds,
    lines: lines.map(toLineRequest),
    sourceRelocationId: editing ? null : (prefill?.sourceRelocationId ?? null),
    enter,
    version: invoice?.version ?? null,
  });

  const submit = async (enter: boolean) => {
    if (!supplier || !number.trim() || !documentDate) {
      setError(HEADER_REQUIRED);
      return;
    }
    if (fromReceipt && prefill?.supplier && supplier.id !== prefill.supplier.id) {
      setError(`Для цього надходження вкажіть постачальника ${prefill.supplier.name}.`);
      return;
    }
    if (fromReceipt && duplicate) {
      setError('Накладна з цим номером і постачальником уже існує.');
      return;
    }
    const entering = enter || invoice?.status === 'ENTERED';
    if (entering && serviceIds.length === 0) {
      setError('Оберіть щонайменше одну службу.');
      return;
    }
    const lineProblem = linesError(lines);
    if (lineProblem && (entering || lines.some((line) => !(toNumber(line.amount) > 0)))) {
      setError(lineProblem);
      return;
    }
    if (enter && !editing && !fromReceipt && files.length === 0) {
      setError('Додайте скан або фото накладної.');
      return;
    }
    setSaving(true);
    setError(null);
    try {
      const saved = editing
        ? await supplierInvoicesApi.update(invoice.id, buildRequest(false))
        : await supplierInvoicesApi.create(buildRequest(enter), files);
      toast.success(resultMessage(saved, editing, enter, fromReceipt));
      onSaved(saved);
      onOpenChange(false);
    } catch (err) {
      setError(getServerErrorMessage(err, 'Не вдалося зберегти накладну'));
    } finally {
      setSaving(false);
    }
  };

  const title = editing
    ? invoice.status === 'ENTERED'
      ? 'Редагувати накладну'
      : 'Редагувати чернетку'
    : fromReceipt
      ? 'Внести накладну'
      : 'Нова накладна';

  return (
    <Dialog open={open} onOpenChange={onOpenChange}>
      <DialogContent
        ref={contentRef}
        data-testid="supplier-invoice-form-dialog"
        className="max-h-[92vh] max-w-4xl overflow-y-auto"
      >
        <DialogHeader>
          <DialogTitle>{title}</DialogTitle>
          <DialogDescription>
            {fromReceipt && prefill?.sourceRelocationId
              ? `Надходження ${receiptLabel(prefill.sourceRelocationId)} · Відповідні позиції зіставляться під час внесення.`
              : 'Виберіть служби, яким документ має бути доступний.'}
          </DialogDescription>
        </DialogHeader>

        {error && (
          <Alert variant="destructive" ref={errorRef}>
            <AlertTitle>Не збережено</AlertTitle>
            <AlertDescription>{error}</AlertDescription>
          </Alert>
        )}

        {!editing && (
          <div className="space-y-2">
            <div className="flex flex-wrap items-center gap-2">
              <input
                ref={excelInputRef}
                data-testid="supplier-invoice-form-excel-input"
                type="file"
                accept=".xlsx,.xls"
                className="hidden"
                onChange={(event) => {
                  const file = event.target.files?.[0];
                  event.target.value = '';
                  if (file) importExcel(file);
                }}
              />
              <Button
                data-testid="supplier-invoice-form-excel"
                variant="outline"
                size="sm"
                disabled={importing}
                onClick={() => excelInputRef.current?.click()}
              >
                {importing ? (
                  <Loader2 className="mr-1 h-4 w-4 animate-spin" />
                ) : (
                  <FileSpreadsheet className="mr-1 h-4 w-4" />
                )}
                Завантажити й розібрати Excel
              </Button>
              <Button asChild variant="link" size="sm" data-testid="supplier-invoice-form-sample">
                <a href={`${import.meta.env.BASE_URL}samples/pryklad-nakladnoi.xlsx`} download>
                  Зразок накладної
                </a>
              </Button>
              <Button
                asChild
                variant="link"
                size="sm"
                data-testid="supplier-invoice-form-sample-equipment"
              >
                <a href={`${import.meta.env.BASE_URL}samples/pryklad-obladnannia.xlsx`} download>
                  Зразок майна із серійними номерами
                </a>
              </Button>
            </div>
            {importInfo && (
              <p
                className="rounded-md bg-blue-50 px-3 py-2 text-sm text-blue-800"
                data-testid="supplier-invoice-form-import-info"
              >
                {importInfo}
              </p>
            )}
          </div>
        )}

        <div className="grid gap-4 sm:grid-cols-2">
          <div className="space-y-1.5 sm:col-span-2">
            <Label>
              Постачальник<span className="ml-1 text-destructive">*</span>
            </Label>
            <Combobox
              items={supplierOptions}
              itemToStringLabel={(s) => s.name}
              value={supplierOptions.find((option) => option.id === supplier?.id) ?? null}
              onValueChange={(value) => !supplierLocked && setSupplier(value)}
              disabled={supplierLocked}
            >
              <ComboboxInput
                data-testid="supplier-invoice-form-supplier"
                className="w-full"
                placeholder="Пошук постачальника..."
              />
              <ComboboxContent side="bottom" className="max-h-72" container={contentRef}>
                <ComboboxEmpty>Не знайдено</ComboboxEmpty>
                <ComboboxList>
                  {(s: SimpleResponse) => (
                    <ComboboxItem
                      key={s.id}
                      value={s}
                      data-testid={`supplier-invoice-form-supplier-${s.id}`}
                    >
                      {s.name}
                    </ComboboxItem>
                  )}
                </ComboboxList>
              </ComboboxContent>
            </Combobox>
          </div>
          <div className="space-y-1.5">
            <Label>
              Номер накладної<span className="ml-1 text-destructive">*</span>
            </Label>
            <Input
              data-testid="supplier-invoice-form-number"
              value={number}
              onChange={(event) => setNumber(event.target.value)}
            />
          </div>
          <div className="space-y-1.5">
            <Label>
              Дата документа<span className="ml-1 text-destructive">*</span>
            </Label>
            <DatePicker
              data-testid="supplier-invoice-form-date"
              value={documentDate}
              onChange={setDocumentDate}
              max={getTodayStr()}
              className="w-full"
            />
          </div>
          {duplicate && !fromReceipt && (
            <Alert className="sm:col-span-2" data-testid="supplier-invoice-form-duplicate">
              <AlertDescription>
                Накладна з цим номером, датою й постачальником уже існує:{' '}
                <Link
                  to={`/supplier-invoices/${duplicate.id}`}
                  data-testid="supplier-invoice-form-duplicate-link"
                  className="font-medium text-blue-600 hover:underline"
                  onClick={() => onOpenChange(false)}
                >
                  {duplicate.number}
                </Link>
              </AlertDescription>
            </Alert>
          )}
          <div className="space-y-1.5 sm:col-span-2">
            <Label>Служби</Label>
            <div className="flex flex-wrap gap-4">
              {serviceOptions.length === 0 && (
                <span className="text-sm text-muted-foreground">Служб ще немає</span>
              )}
              {serviceOptions.map((service) => (
                <label key={service.id} className="flex items-center gap-2 text-sm">
                  <Checkbox
                    data-testid={`supplier-invoice-form-service-${service.id}`}
                    checked={serviceIds.includes(service.id)}
                    onCheckedChange={(checked) => toggleService(service.id, checked === true)}
                  />
                  {service.name}
                </label>
              ))}
            </div>
          </div>
          <div className="space-y-1.5 sm:col-span-2">
            <Label>Коментар (за потреби)</Label>
            <Input
              data-testid="supplier-invoice-form-comment"
              value={comment}
              onChange={(event) => setComment(event.target.value)}
            />
          </div>
          {!editing && (
            <div className="flex flex-wrap items-center gap-2 sm:col-span-2">
              <input
                ref={fileInputRef}
                data-testid="supplier-invoice-form-file-input"
                type="file"
                multiple
                accept={ACCEPT}
                className="hidden"
                onChange={(event) => {
                  const picked = Array.from(event.target.files ?? []);
                  setFiles((prev) => [...prev, ...picked]);
                  event.target.value = '';
                }}
              />
              <Button
                data-testid="supplier-invoice-form-add-files"
                variant="outline"
                size="sm"
                onClick={() => fileInputRef.current?.click()}
              >
                <Paperclip className="mr-1 h-4 w-4" />
                {fromReceipt ? 'Додати скан або фото (за наявності)' : 'Скан або фото'}
              </Button>
              {files.map((file, index) => (
                <span
                  key={`${file.name}-${index}`}
                  className="flex items-center gap-1 rounded-full bg-gray-100 px-2 py-0.5 text-xs"
                >
                  {file.name}
                  <button
                    type="button"
                    data-testid={`supplier-invoice-form-file-remove-${index}`}
                    onClick={() => setFiles((prev) => prev.filter((_, i) => i !== index))}
                  >
                    <XCircle className="h-3.5 w-3.5 text-gray-500" />
                  </button>
                </span>
              ))}
            </div>
          )}
        </div>

        <div className="space-y-3">
          <div className="flex items-center justify-between">
            <Label>Позиції накладної</Label>
            <Button
              data-testid="supplier-invoice-form-add-line"
              variant="outline"
              size="sm"
              onClick={() => setLines((prev) => [...prev, emptyLine()])}
            >
              <Plus className="mr-1 h-4 w-4" />
              Додати позицію
            </Button>
          </div>
          {lines.map((line, index) => (
            <InvoiceLineFields
              key={line.key}
              line={line}
              testId={`supplier-invoice-form-line-${index}`}
              removeDisabled={lines.length === 1}
              onChange={(patch) => updateLine(line.key, patch)}
              onRemove={() => setLines((prev) => prev.filter((l) => l.key !== line.key))}
            />
          ))}
        </div>

        {!editing && (
          <section className="space-y-2">
            <Button
              data-testid="supplier-invoice-form-search-receipts"
              variant="outline"
              size="sm"
              disabled={searching}
              onClick={searchReceipts}
            >
              {searching ? (
                <Loader2 className="mr-1 h-4 w-4 animate-spin" />
              ) : (
                <Search className="mr-1 h-4 w-4" />
              )}
              Знайти надходження
            </Button>
            {suggestions &&
              (supplier ? (
                <InvoiceSuggestionList
                  receipts={suggestions}
                  lineNames={lineNames}
                  testId="supplier-invoice-form-suggestions"
                  intro={
                    fromReceipt && prefill?.sourceRelocationId
                      ? `Під час внесення зіставляться відповідні позиції з ${receiptLabel(prefill.sourceRelocationId)} та одиниці майна з точним збігом номера.`
                      : 'Зіставлення підтверджується окремо.'
                  }
                />
              ) : (
                <p className="text-sm text-muted-foreground">
                  Оберіть постачальника, щоб знайти його надходження.
                </p>
              ))}
          </section>
        )}

        {fromReceipt && duplicate && (
          <div
            className="space-y-2 rounded-md border border-amber-200 bg-amber-50 p-3 text-sm"
            data-testid="supplier-invoice-form-receipt-duplicates"
          >
            <p>Накладна з цим номером і постачальником уже існує.</p>
            {duplicate.invoices.map((found) => (
              <div key={found.id} className="flex flex-wrap items-center gap-2">
                <Button
                  data-testid={`supplier-invoice-form-duplicate-preview-${found.id}`}
                  variant="outline"
                  size="sm"
                  onClick={() => setPreviewId(found.id)}
                >
                  Переглянути {found.number}
                </Button>
                <span className="text-muted-foreground">{formatDateToUI(found.documentDate)}</span>
                <InvoiceStatusBadge status={found.status} />
              </div>
            ))}
          </div>
        )}

        <DialogFooter className="border-t pt-3">
          <Button
            data-testid="supplier-invoice-form-cancel"
            variant="outline"
            onClick={() => onOpenChange(false)}
          >
            Скасувати
          </Button>
          {editing ? (
            <Button
              data-testid="supplier-invoice-form-save"
              disabled={saving}
              onClick={() => submit(false)}
            >
              {saving && <Loader2 className="mr-2 h-4 w-4 animate-spin" />}
              {invoice.status === 'ENTERED' ? 'Зберегти зміни' : 'Зберегти'}
            </Button>
          ) : (
            <>
              <Button
                data-testid="supplier-invoice-form-save-draft"
                variant="outline"
                disabled={saving}
                onClick={() => submit(false)}
              >
                Зберегти чернетку
              </Button>
              <Button
                data-testid="supplier-invoice-form-enter"
                disabled={saving || (fromReceipt && !!duplicate)}
                onClick={() => submit(true)}
              >
                {saving && <Loader2 className="mr-2 h-4 w-4 animate-spin" />}
                {fromReceipt ? 'Внести й зіставити' : 'Внести накладну'}
              </Button>
            </>
          )}
        </DialogFooter>
      </DialogContent>
      <InvoicePreviewDialog
        invoiceId={previewId}
        onOpenChange={(next) => !next && setPreviewId(null)}
      />
    </Dialog>
  );
}

function resultMessage(
  saved: SupplierInvoiceResponse,
  editing: boolean,
  enter: boolean,
  fromReceipt: boolean
) {
  if (editing) return 'Зміни накладної збережено';
  if (!enter) return 'Чернетку збережено';
  if (!fromReceipt) return 'Накладну внесено';
  if (saved.status === 'CLOSED') return 'Накладну внесено й закрито';
  return saved.matched > 0 ? 'Накладну внесено. Зіставлення збережено' : 'Накладну внесено';
}
