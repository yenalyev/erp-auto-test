import { ProviderPicker } from './ProviderPicker';
import { getTodayStr } from '@/utils/dateTimeUtil';
import { ReceiptDocsPolicy } from '@/pages/supplier-invoices/ReceiptDocsPolicy';
import { useRef, type RefObject } from 'react';
import { ImageUp, UploadCloud, X, XCircle } from 'lucide-react';
import { toast } from 'sonner';
import { Button } from '@/components/ui/button';
import { Checkbox } from '@/components/ui/checkbox';
import { Input } from '@/components/ui/input';
import { Label } from '@/components/ui/label';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import {
  Combobox,
  ComboboxContent,
  ComboboxEmpty,
  ComboboxInput,
  ComboboxItem,
  ComboboxList,
} from '@/components/ui/combobox';
import { Textarea } from '@/components/ui/textarea';
import { Tooltip, TooltipContent, TooltipTrigger } from '@/components/ui/tooltip';
import { LocationPersonPicker } from '@/components/LocationPersonPicker';
import { usePermissions } from '@/contexts/PermissionsContext';
import { ENTITIES, OPTIONS } from '@/constants/constants';
import { EquipmentCategoryParameterType } from '@/types/api';
import type { EquipmentFormState } from '../hooks/useEquipmentForm';
import { EquipmentNameAutocomplete } from './EquipmentNameAutocomplete';
import { EquipmentServiceField } from './EquipmentServiceField';
import { SerialNumberMatchHint } from './SerialNumberMatchHint';

const INVOICE_FILE_ALLOWED_TYPES = [
  'image/jpeg',
  'image/png',
  'image/webp',
  'image/heic',
  'application/pdf',
];
const INVOICE_FILE_ACCEPT = '.jpg,.jpeg,.png,.webp,.heic,.pdf';
const INVOICE_FILE_MAX_BYTES = 25 * 1024 * 1024;

type Option = { value: string; label: string };

interface Props {
  form: EquipmentFormState;
  onCancel: () => void;
  container?: RefObject<HTMLDivElement | null>;
  onReceivedBack?: () => void;
}

export function EquipmentForm({ form, onCancel, container, onReceivedBack }: Props) {
  const {
    formData,
    categories,
    selectedCategory,
    senderStorages,
    submitting,
    error,
    isUpdate,
    withSupplier,
    inventoryEnabled,
    setWithSupplier,
    updateField,
    setAssigneeId,
    setServiceId,
    setProvider,
    setCategory,
    setParameter,
    applySuggestion,
    submit,
    fileInputRef,
    previewUrl,
    handleFileChange,
    handleRemoveImage,
    setInvoiceFile,
  } = form;
  const { hasPermission } = usePermissions();
  const canAssign =
    !isUpdate &&
    !!formData.storageId &&
    hasPermission(ENTITIES.EQUIPMENT_ASSIGNMENT, formData.storageId, OPTIONS.UPDATE);
  const invoiceInputRef = useRef<HTMLInputElement>(null);
  const senderStorageOptions: Option[] = senderStorages.map((s) => ({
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
    setInvoiceFile(file);
  };

  return (
    <>
      {error && (
        <div className="mb-4 p-4 bg-red-50 border border-red-200 rounded-lg text-red-700">
          {error}
        </div>
      )}
      <form
        onSubmit={(e) => {
          e.preventDefault();
          submit();
        }}
        className="space-y-6"
      >
        <div className="space-y-2">
          <Label>Фото</Label>
          <div className="flex items-center gap-6">
            <button
              type="button"
              className="relative group w-32 h-32 border-2 border-dashed border-border rounded-xl flex items-center justify-center bg-muted hover:bg-muted/80 transition-all overflow-hidden"
              onClick={() => fileInputRef.current?.click()}
            >
              {previewUrl ? (
                <img src={previewUrl} alt="Preview" className="w-full h-full object-cover" />
              ) : (
                <div className="text-center p-2">
                  <UploadCloud className="w-8 h-8 text-muted-foreground mx-auto" />
                  <span className="text-[10px] text-muted-foreground font-medium">Завантажити</span>
                </div>
              )}
            </button>
            {previewUrl && (
              <Button
                type="button"
                variant="outline"
                size="sm"
                className="text-red-600 border-red-200 hover:bg-red-50"
                onClick={handleRemoveImage}
              >
                <X className="w-4 h-4 mr-1" /> Видалити фото
              </Button>
            )}
            <input
              type="file"
              ref={fileInputRef}
              className="hidden"
              accept=".jpg,.jpeg,.png,image/jpeg,image/png"
              onChange={handleFileChange}
            />
          </div>
        </div>

        <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
          <div>
            <Label required className="mb-1">
              Назва
            </Label>
            <EquipmentNameAutocomplete
              value={formData.name}
              onChange={(value) => updateField('name', value)}
              onSelect={applySuggestion}
            />
          </div>
          <div>
            <Label className="mb-1">Інвентарний номер</Label>
            <Input
              value={formData.inventoryNumber}
              onChange={(e) => updateField('inventoryNumber', e.target.value)}
              placeholder="Згенерується автоматично"
            />
          </div>
          <ProviderPicker
            className="sm:col-span-2"
            value={formData.provider}
            testIdPrefix="equipment-form"
            onChange={setProvider}
          />
          <div>
            <Label required={!formData.noSerialNumber} className="mb-1">
              Серійний номер
            </Label>
            {!formData.noSerialNumber && (
              <Input
                value={formData.serialNumber}
                onChange={(e) => updateField('serialNumber', e.target.value)}
              />
            )}
            {!isUpdate && !formData.noSerialNumber && onReceivedBack && (
              <SerialNumberMatchHint
                serialNumber={formData.serialNumber}
                storageId={formData.storageId ? Number(formData.storageId) : null}
                onReceivedBack={onReceivedBack}
              />
            )}
            <div className="mt-2 flex items-center space-x-2">
              <Checkbox
                id="equipment-no-serial-number"
                checked={formData.noSerialNumber}
                onCheckedChange={(checked) => {
                  const next = !!checked;
                  updateField('noSerialNumber', next);
                  if (next) updateField('serialNumber', '');
                }}
              />
              <Label htmlFor="equipment-no-serial-number">Без серійного номера</Label>
            </div>
          </div>
          <div>
            <Label required className="mb-1">
              Категорія
            </Label>
            <Select value={formData.categoryId} onValueChange={setCategory} required>
              <SelectTrigger className="w-full">
                <SelectValue placeholder="Оберіть категорію" />
              </SelectTrigger>
              <SelectContent>
                {categories.map((c) => (
                  <SelectItem key={c.id} value={String(c.id)}>
                    {c.name}
                  </SelectItem>
                ))}
              </SelectContent>
            </Select>
          </div>
          {isUpdate && formData.storageId && (
            <EquipmentServiceField
              storageId={Number(formData.storageId)}
              stored={formData.storedService}
              value={formData.serviceId}
              onChange={setServiceId}
            />
          )}
        </div>

        {!isUpdate && (
          <div className="space-y-4 border-t pt-4">
            {inventoryEnabled ? (
              <div className="flex items-center space-x-2">
                <Checkbox
                  id="equipment-with-supplier"
                  checked={withSupplier}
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
              <>
                <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                  <div>
                    <Label required className="mb-1">
                      Звідки
                    </Label>
                    <Combobox
                      virtualized
                      items={senderStorageOptions}
                      itemToStringValue={(s) => s.label}
                      value={
                        senderStorageOptions.find((s) => s.value === formData.senderStorageId) ??
                        null
                      }
                      onValueChange={(val) =>
                        updateField('senderStorageId', (val as Option)?.value ?? '')
                      }
                    >
                      <ComboboxInput placeholder="Оберіть постачальника" showClear />
                      <ComboboxContent container={container}>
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
                    <ReceiptDocsPolicy
                      supplier={senderStorages.find(
                        (s) => String(s.id) === formData.senderStorageId
                      )}
                      date={getTodayStr()}
                      testId="equipment-form-docs-policy"
                    />
                  </div>
                  <div>
                    <Label className="mb-1">№ накладної</Label>
                    <Input
                      value={formData.invoiceNumber}
                      onChange={(e) => updateField('invoiceNumber', e.target.value)}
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
                        {!formData.invoiceFile ? (
                          <>
                            <ImageUp className="w-4 h-4 text-muted-foreground" />
                            <span className="text-xs text-muted-foreground truncate">
                              Вибрати файл...
                            </span>
                          </>
                        ) : (
                          <>
                            <span className="text-xs text-blue-600 font-medium truncate flex-1 pr-6">
                              {formData.invoiceFile.name}
                            </span>
                            <button
                              type="button"
                              className="z-20 p-1 text-red-500 hover:bg-red-50 rounded-full transition-colors absolute right-1"
                              onClick={(e) => {
                                e.preventDefault();
                                e.stopPropagation();
                                setInvoiceFile(null);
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

                <div className="flex flex-wrap items-end gap-6">
                  <div className="flex items-center space-x-2">
                    <Checkbox
                      id="equipment-is-paid-by-cash"
                      checked={formData.isPaidByCash}
                      onCheckedChange={(checked) => {
                        const next = !!checked;
                        updateField('isPaidByCash', next);
                        if (!next) updateField('paidAmount', '');
                      }}
                    />
                    <Label htmlFor="equipment-is-paid-by-cash">Оплата готівкою</Label>
                  </div>
                  {formData.isPaidByCash && (
                    <div className="w-44">
                      <Label required htmlFor="equipment-paid-amount" className="mb-1">
                        Сплачена сума, ₴
                      </Label>
                      <Input
                        id="equipment-paid-amount"
                        type="number"
                        min="0"
                        step="0.01"
                        value={formData.paidAmount}
                        onChange={(e) => updateField('paidAmount', e.target.value)}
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
                    data-testid="equipment-form-receipt-note"
                    value={formData.receiptNote}
                    onChange={(e) => updateField('receiptNote', e.target.value)}
                  />
                </div>
              </>
            )}
          </div>
        )}

        {selectedCategory && selectedCategory.parameters.length > 0 && (
          <div className="space-y-3 border-t pt-4">
            <div className="text-sm font-semibold text-foreground">
              Характеристики категорії «{selectedCategory.name}»
            </div>
            <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
              {selectedCategory.parameters.map((param) => {
                const value = formData.parameters[param.name] ?? '';
                if (param.type === EquipmentCategoryParameterType.ENUM) {
                  return (
                    <div key={param.name}>
                      <Label className="mb-1">{param.name}</Label>
                      <Select value={value} onValueChange={(v) => setParameter(param.name, v)}>
                        <SelectTrigger className="w-full">
                          <SelectValue placeholder="Оберіть значення" />
                        </SelectTrigger>
                        <SelectContent>
                          {(param.options ?? []).map((opt) => (
                            <SelectItem key={opt} value={opt}>
                              {opt}
                            </SelectItem>
                          ))}
                        </SelectContent>
                      </Select>
                    </div>
                  );
                }
                return (
                  <div key={param.name}>
                    <Label className="mb-1">{param.name}</Label>
                    <Input
                      value={value}
                      onChange={(e) => setParameter(param.name, e.target.value)}
                    />
                  </div>
                );
              })}
            </div>
          </div>
        )}

        <div>
          <Label className="mb-1">Опис</Label>
          <Textarea
            value={formData.description}
            onChange={(e) => updateField('description', e.target.value)}
            rows={2}
          />
        </div>

        {canAssign && (
          <div className="space-y-3 border-t pt-4">
            <div className="text-sm font-semibold text-foreground">Закріплення</div>
            <p className="text-xs text-muted-foreground">
              Необовʼязково. Оберіть співробітника, щоб одразу закріпити майно за ним.
            </p>
            <LocationPersonPicker
              storageId={Number(formData.storageId)}
              selectedId={formData.assigneeId}
              onSelect={setAssigneeId}
              data-testid="equipment-form-assignee"
            />
          </div>
        )}

        <div className="pt-4 flex items-center justify-end gap-4">
          <Button type="button" variant="outline" onClick={onCancel}>
            Скасувати
          </Button>
          <Button type="submit" disabled={submitting}>
            Зберегти
          </Button>
        </div>
      </form>
    </>
  );
}
