import { useEffect, useRef } from 'react';
import { Download, FileSpreadsheet, ImageUp, Loader2, PlusIcon, XCircle } from 'lucide-react';
import { toast } from 'sonner';
import { Alert, AlertDescription } from '@/components/ui/alert';
import { Button } from '@/components/ui/button';
import { Checkbox } from '@/components/ui/checkbox';
import { DatePicker } from '@/components/ui/date-picker';
import { Input } from '@/components/ui/input';
import { Label } from '@/components/ui/label';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import { Textarea } from '@/components/ui/textarea';
import { Tooltip, TooltipContent, TooltipTrigger } from '@/components/ui/tooltip';
import {
  Combobox,
  ComboboxContent,
  ComboboxEmpty,
  ComboboxInput,
  ComboboxItem,
  ComboboxList,
} from '@/components/ui/combobox';
import { useStorage } from '@/contexts/StorageContext';
import { usePermissions } from '@/contexts/PermissionsContext';
import { ENTITIES, OPTIONS } from '@/constants/constants';
import { LocationFeature } from '@/types/api';
import { getTodayStr } from '@/utils/dateTimeUtil';
import { useEquipmentCreate } from '../hooks/useEquipmentCreate';
import { FormCounter, FormFooter, FormHeader } from '../components/EquipmentFormChrome';
import { ADD_ROW_CLASS, ADD_ROW_ICON_CLASS, submitClass } from '../components/formClasses';
import { EquipmentItemCard } from '../components/EquipmentItemCard';

const INVOICE_FILE_ALLOWED_TYPES = [
  'image/jpeg',
  'image/png',
  'image/webp',
  'image/heic',
  'application/pdf',
];
const INVOICE_FILE_ACCEPT = '.jpg,.jpeg,.png,.webp,.heic,.pdf';
const INVOICE_FILE_MAX_BYTES = 25 * 1024 * 1024;
const EXCEL_MAX_BYTES = 25 * 1024 * 1024;

type StorageOption = { value: string; label: string };

export function EquipmentCreatePage() {
  const { selectedStorageId, storages } = useStorage();
  const selectedStorage = storages.find((s) => s.id === selectedStorageId);
  const isService = !!selectedStorage?.features.includes(LocationFeature.SERVICE);
  const { hasPermission } = usePermissions();
  const canAssign =
    !!selectedStorageId &&
    hasPermission(ENTITIES.EQUIPMENT_ASSIGNMENT, String(selectedStorageId), OPTIONS.UPDATE);

  const invoiceInputRef = useRef<HTMLInputElement>(null);
  const excelInputRef = useRef<HTMLInputElement>(null);

  const {
    items,
    common,
    categories,
    senderStorages,
    loading,
    submitting,
    error,
    withSupplier,
    inventoryEnabled,
    expandedIds,
    scrollToId,
    setWithSupplier,
    updateCommon,
    addItem,
    cloneItem,
    clearScrollTarget,
    removeItem,
    receivedBack,
    updateItem,
    toggleExpand,
    applySuggestion,
    setItemCategory,
    handleSubmit,
    kitsEnabled,
    canChangeTemplates,
    templates,
    repeated,
    taken,
    setKit,
    setIsKit,
    convertToKit,
    templateChanged,
    checkInventory,
    reloadTemplates,
    errorsOf,
    saveProblems,
    canReconcile,
    receiptDocument,
    importNotice,
    importing,
    canImport,
    services,
    importExcel,
  } = useEquipmentCreate();
  const byInvoice = receiptDocument?.kind === 'invoice';
  const linking = canReconcile && receiptDocument != null;

  useEffect(() => {
    if (!scrollToId) return;
    document
      .getElementById(`equipment-item-${scrollToId}`)
      ?.scrollIntoView({ behavior: 'smooth', block: 'start' });
    clearScrollTarget();
  }, [scrollToId, clearScrollTarget]);

  const senderStorageOptions: StorageOption[] = senderStorages.map((s) => ({
    value: String(s.id),
    label: s.name,
  }));

  const handleInvoiceFileChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0] ?? null;
    if (file) {
      if (!INVOICE_FILE_ALLOWED_TYPES.includes(file.type)) {
        e.target.value = '';
        toast.error('Допустимі формати: JPG, PNG, WEBP, HEIC, PDF.');
        return;
      }
      if (file.size > INVOICE_FILE_MAX_BYTES) {
        e.target.value = '';
        toast.error('Максимальний розмір файлу — 25 МБ.');
        return;
      }
    }
    updateCommon('invoiceFile', file);
  };

  const handleExcelChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0];
    e.target.value = '';
    if (!file) return;
    if (!/\.xlsx?$/i.test(file.name)) {
      toast.error('Оберіть файл Excel (.xlsx або .xls)');
      return;
    }
    if (file.size > EXCEL_MAX_BYTES) {
      toast.error('Максимальний розмір файлу — 25 МБ.');
      return;
    }
    void importExcel(file);
  };

  const isFormInvalid = loading || submitting || importing || saveProblems.length > 0;

  if (loading) return null;

  return (
    <div className="max-w-5xl mx-auto w-full">
      <FormHeader
        backTestId="equipment-create-back"
        title="Нове майно"
        subtitle="Введіть дані про майно, що надходить"
        aside={
          <div className="flex flex-wrap items-center gap-2">
            {canImport && (
              <>
                <input
                  ref={excelInputRef}
                  type="file"
                  accept=".xlsx,.xls"
                  className="hidden"
                  data-testid="equipment-create-import-file"
                  onChange={handleExcelChange}
                />
                <Button
                  type="button"
                  variant="outline"
                  disabled={importing}
                  data-testid="equipment-create-import"
                  onClick={() => excelInputRef.current?.click()}
                >
                  {importing ? <Loader2 className="animate-spin" /> : <FileSpreadsheet />}
                  Імпорт з Excel накладної
                </Button>
                <Button variant="outline" asChild>
                  <a
                    href={`${import.meta.env.BASE_URL}samples/pryklad-obladnannia.xlsx`}
                    download
                    data-testid="equipment-create-import-sample"
                  >
                    <Download />
                    Зразок Excel
                  </a>
                </Button>
              </>
            )}
            <FormCounter value={items.length} label="Позицій" />
          </div>
        }
      />

      {importNotice && (
        <Alert
          role="status"
          className={`mb-6 ${importNotice.warn ? 'border-amber-300 bg-amber-50 text-amber-900' : 'border-blue-200 bg-blue-50 text-blue-900'}`}
          data-testid="equipment-create-import-notice"
        >
          <AlertDescription>{importNotice.text}</AlertDescription>
        </Alert>
      )}

      {error && (
        <div className="mb-6 p-4 bg-red-50 border border-red-200 rounded-xl text-red-700 flex items-center">
          <i className="fas fa-exclamation-triangle mr-2" /> {error}
        </div>
      )}

      <form onSubmit={handleSubmit} className="space-y-6">
        <div className="space-y-4 border rounded-xl p-4 bg-card">
          <div className="text-sm font-semibold">Загальні дані</div>

          {inventoryEnabled ? (
            <div className="flex items-center space-x-2">
              <Checkbox
                id="equipment-with-supplier"
                checked={withSupplier}
                disabled={receiptDocument != null}
                onCheckedChange={(checked) => setWithSupplier(!!checked)}
              />
              <Label htmlFor="equipment-with-supplier">Обрати постачальника</Label>
            </div>
          ) : (
            <Tooltip>
              <TooltipTrigger asChild>
                <span className="flex w-fit items-center space-x-2 cursor-help">
                  <Checkbox id="equipment-with-supplier" checked disabled />
                  <Label htmlFor="equipment-with-supplier" className="opacity-70">
                    Обрати постачальника
                  </Label>
                </span>
              </TooltipTrigger>
              <TooltipContent>
                Зверніться до адміністратора, щоб додати майно без постачальника
              </TooltipContent>
            </Tooltip>
          )}

          {withSupplier && (
            <div className="space-y-4">
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <Label required className="mb-1">
                    Звідки
                  </Label>
                  <Combobox
                    virtualized
                    disabled={byInvoice}
                    items={senderStorageOptions}
                    itemToStringValue={(s) => s.label}
                    value={
                      senderStorageOptions.find((s) => s.value === common.senderStorageId) ?? null
                    }
                    onValueChange={(val) =>
                      updateCommon('senderStorageId', (val as StorageOption)?.value ?? '')
                    }
                  >
                    <ComboboxInput
                      placeholder="Оберіть постачальника"
                      showClear={!byInvoice}
                      disabled={byInvoice}
                      data-testid="equipment-create-supplier"
                    />
                    <ComboboxContent>
                      <ComboboxEmpty>Не знайдено</ComboboxEmpty>
                      <ComboboxList>
                        {(opt) => (
                          <ComboboxItem key={opt.value} value={opt}>
                            {opt.label}
                          </ComboboxItem>
                        )}
                      </ComboboxList>
                    </ComboboxContent>
                  </Combobox>
                </div>
                <div>
                  <Label required={linking && !byInvoice} className="mb-1">
                    № накладної
                  </Label>
                  <Input
                    value={common.invoiceNumber}
                    readOnly={byInvoice}
                    data-testid="equipment-create-invoice-number"
                    onChange={(e) => updateCommon('invoiceNumber', e.target.value)}
                  />
                </div>
                <div>
                  <Label className="mb-1">Фото накладної</Label>
                  <div className="relative flex items-center h-9 w-full bg-background border rounded-md px-2 overflow-hidden">
                    <input
                      ref={invoiceInputRef}
                      type="file"
                      accept={INVOICE_FILE_ACCEPT}
                      className="absolute inset-0 opacity-0 cursor-pointer z-10"
                      onChange={handleInvoiceFileChange}
                    />
                    <div className="flex items-center gap-2 w-full">
                      {!common.invoiceFile ? (
                        <>
                          <ImageUp className="w-4 h-4 text-muted-foreground" />
                          <span className="text-xs text-muted-foreground truncate">
                            Вибрати файл...
                          </span>
                        </>
                      ) : (
                        <>
                          <span className="text-xs text-blue-600 font-medium truncate flex-1 pr-6">
                            {common.invoiceFile.name}
                          </span>
                          <button
                            type="button"
                            className="z-20 p-1 text-red-500 hover:bg-red-50 rounded-full transition-colors absolute right-1"
                            onClick={(e) => {
                              e.preventDefault();
                              e.stopPropagation();
                              updateCommon('invoiceFile', null);
                              if (invoiceInputRef.current) invoiceInputRef.current.value = '';
                            }}
                          >
                            <XCircle className="w-4 h-4" />
                          </button>
                        </>
                      )}
                    </div>
                  </div>
                </div>
              </div>

              {linking && (
                <div
                  className="grid grid-cols-1 sm:grid-cols-2 gap-4 rounded-lg border bg-muted/30 p-3"
                  data-testid="equipment-create-invoice-block"
                >
                  <div>
                    <Label required className="mb-1">
                      Дата накладної
                    </Label>
                    <DatePicker
                      value={common.documentDate}
                      max={getTodayStr()}
                      disabled={byInvoice}
                      className="w-full"
                      data-testid="equipment-create-invoice-date"
                      onChange={(value) => updateCommon('documentDate', value)}
                    />
                  </div>
                  {!byInvoice && (
                    <div>
                      <Label required className="mb-1">
                        Служба
                      </Label>
                      <Select
                        value={common.serviceId}
                        onValueChange={(value) => updateCommon('serviceId', value)}
                      >
                        <SelectTrigger
                          className="w-full"
                          data-testid="equipment-create-invoice-service"
                        >
                          <SelectValue placeholder="Оберіть службу" />
                        </SelectTrigger>
                        <SelectContent>
                          {services.map((service) => (
                            <SelectItem
                              key={service.id}
                              value={String(service.id)}
                              data-testid={`equipment-create-invoice-service-${service.id}`}
                            >
                              {service.name}
                            </SelectItem>
                          ))}
                        </SelectContent>
                      </Select>
                    </div>
                  )}
                  <p className="text-sm text-muted-foreground sm:col-span-2">
                    {receiptDocument.kind === 'import'
                      ? `Документ · ${receiptDocument.fileName}. `
                      : `Накладна ${receiptDocument.invoice.number}. `}
                    Під час збереження буде зіставлено прийняте майно, дані якого збігаються з
                    накладною.
                  </p>
                </div>
              )}

              <div className="flex flex-wrap items-end gap-6">
                <div className="flex items-center space-x-2">
                  <Checkbox
                    id="equipment-is-paid-by-cash"
                    checked={common.isPaidByCash}
                    onCheckedChange={(checked) => {
                      const next = !!checked;
                      updateCommon('isPaidByCash', next);
                      if (!next) updateCommon('paidAmount', '');
                    }}
                  />
                  <Label htmlFor="equipment-is-paid-by-cash">Оплата готівкою</Label>
                </div>
                {common.isPaidByCash && (
                  <div className="w-44">
                    <Label required htmlFor="equipment-paid-amount" className="mb-1">
                      Сплачена сума, ₴
                    </Label>
                    <Input
                      id="equipment-paid-amount"
                      type="number"
                      min="0"
                      step="0.01"
                      value={common.paidAmount}
                      onChange={(e) => updateCommon('paidAmount', e.target.value)}
                      required
                    />
                  </div>
                )}
              </div>
              <div>
                <Label htmlFor="equipment-receipt-note" className="mb-1">
                  Примітки до надходження
                </Label>
                <Textarea
                  id="equipment-receipt-note"
                  data-testid="equipment-create-receipt-note"
                  value={common.receiptNote}
                  onChange={(e) => updateCommon('receiptNote', e.target.value)}
                />
              </div>
            </div>
          )}
        </div>

        <div className="space-y-4">
          {items.map((item, index) => (
            <EquipmentItemCard
              key={item.id}
              item={item}
              index={index}
              isExpanded={expandedIds.includes(item.id)}
              categories={categories}
              canAssign={canAssign}
              storageId={selectedStorageId!}
              serviceName={isService ? selectedStorage!.name : null}
              onToggle={() => toggleExpand(item.id)}
              onClone={() => cloneItem(item.id)}
              onRemove={() => removeItem(item.id)}
              onUpdate={(updates) => updateItem(item.id, updates)}
              onApplySuggestion={(suggestion) => applySuggestion(item.id, suggestion, categories)}
              onSetCategory={(categoryId) => setItemCategory(item.id, categoryId, categories)}
              onReceivedBack={() => receivedBack(item.id)}
              kitsEnabled={kitsEnabled}
              canChangeTemplates={canChangeTemplates}
              templates={templates}
              repeatedSerials={repeated.serials}
              repeatedInventory={repeated.inventory}
              takenInventory={taken}
              errors={errorsOf(item.id)}
              onSetIsKit={(isKit) => setIsKit(item.id, isKit)}
              onSetKit={(kit) => setKit(item.id, kit)}
              onConvertToKit={(template, name) => convertToKit(item.id, template, name)}
              onInventoryCheck={checkInventory}
              onTemplatesChanged={() => void reloadTemplates()}
              onTemplateChanged={templateChanged}
            />
          ))}
        </div>

        <button
          type="button"
          onClick={addItem}
          data-testid="equipment-create-add"
          className={ADD_ROW_CLASS}
        >
          <PlusIcon className={ADD_ROW_ICON_CLASS} />
          Додати ще одне майно
        </button>

        <FormFooter cancelTestId="equipment-create-cancel">
          <Tooltip>
            {/* A disabled button gets no pointer events, so the tooltip hangs on a wrapper. */}
            <TooltipTrigger asChild>
              <span className="inline-flex" tabIndex={saveProblems.length > 0 ? 0 : undefined}>
                <button
                  type="submit"
                  data-testid="equipment-create-submit"
                  disabled={isFormInvalid}
                  className={submitClass(isFormInvalid)}
                >
                  {submitting && 'Збереження...'}
                  {!submitting && linking && 'Зберегти й зіставити'}
                  {!submitting &&
                    !linking &&
                    `Зберегти${items.length > 1 ? ` всі ${items.length}` : ''}`}
                </button>
              </span>
            </TooltipTrigger>
            {saveProblems.length > 0 && (
              <TooltipContent className="max-w-sm" data-testid="equipment-create-submit-problems">
                <ul className="space-y-0.5">
                  {saveProblems.slice(0, 6).map((problem) => (
                    <li key={problem}>{problem}</li>
                  ))}
                  {saveProblems.length > 6 && <li>і ще {saveProblems.length - 6}</li>}
                </ul>
              </TooltipContent>
            )}
          </Tooltip>
        </FormFooter>
      </form>
    </div>
  );
}
