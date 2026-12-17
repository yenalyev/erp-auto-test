import React from 'react';
import { Link } from 'react-router';
import { useRelocationsReturnTo } from '@/pages/relocation/useRelocationsReturnTo';
import type { StorageSimpleResponse } from '@/types/api';
import {
  Combobox,
  ComboboxLabel,
  ComboboxContent,
  ComboboxEmpty,
  ComboboxInput,
  ComboboxItem,
  ComboboxList,
} from '@/components/ui/combobox';
import { Button } from '@/components/ui/button';
import { Loader2, XCircle, ImageUp } from 'lucide-react';
import { InputField } from '@/components/ui/InputField';
import { Textarea } from '@/components/ui/textarea';
import { Checkbox } from '@/components/ui/checkbox';
import { Label } from '@/components/ui/label';
import { formatPaidTotal } from '../paidAmount';
import { MoneyInput } from '@/components/ui/money-input';
import { getTodayStr } from '@/utils/dateTimeUtil';
import { FieldHint } from '@/components/help';
import { relocationHints } from '@/help/relocation';
import { ReceiptDocsPolicy } from '@/pages/supplier-invoices/ReceiptDocsPolicy';

export interface RelocationInputFormData {
  description: string;
  fromStorageId: string;
  toStorageId: string;
  invoiceNumber: string;
  date: string;
  isPaidByCash: boolean;
  paidAmount: string;
}

interface Props {
  fromStorages: StorageSimpleResponse[];
  formData: RelocationInputFormData;
  setFormData: (v: RelocationInputFormData) => void;
  itemsSection: React.ReactNode;
  isItemsInvalid: boolean;
  /** When set, it is the paid amount and the field is read-only. */
  itemsPaidTotal?: number | null;
  submitting: boolean;
  onSubmit: () => void;
  invoiceFile: File | null;
  setInvoiceFile: (f: File | null) => void;
  hadInvoicePhoto?: boolean;
  removeExistingFile?: boolean;
  onRemoveExisting?: () => void;
  invoiceSection?: React.ReactNode;
  invoiceLocked?: boolean;
  submitLabel?: string;
}

const ALLOWED_TYPES = ['image/jpeg', 'image/png', 'image/webp', 'image/heic', 'application/pdf'];
const ACCEPT_ATTR = '.jpg,.jpeg,.png,.webp,.heic,.pdf';

export const RelocationInputForm: React.FC<Props> = ({
  fromStorages,
  formData,
  setFormData,
  itemsSection,
  isItemsInvalid,
  itemsPaidTotal = null,
  submitting,
  onSubmit,
  invoiceFile,
  setInvoiceFile,
  hadInvoicePhoto = false,
  removeExistingFile = false,
  onRemoveExisting,
  invoiceSection,
  invoiceLocked = false,
  submitLabel = 'Підтвердити',
}) => {
  const returnTo = useRelocationsReturnTo();
  const showExistingFilePill = !invoiceFile && hadInvoicePhoto && !removeExistingFile;
  const storageItems = React.useMemo(
    () => fromStorages.map((s) => ({ label: s.name, value: String(s.id) })),
    [fromStorages]
  );

  const [selectedStorage, setSelectedStorage] = React.useState<{
    label: string;
    value: string;
  } | null>(null);

  React.useEffect(() => {
    if (!formData.fromStorageId) {
      setSelectedStorage(null);
      return;
    }
    if (selectedStorage?.value === formData.fromStorageId) return;
    const match = storageItems.find((s) => s.value === formData.fromStorageId);
    if (match) setSelectedStorage(match);
  }, [formData.fromStorageId, storageItems, selectedStorage]);

  const handleFileChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0] || null;

    if (file) {
      if (!ALLOWED_TYPES.includes(file.type)) {
        alert('Непідтримуваний формат. Оберіть зображення (JPG, PNG, WEBP, HEIC).');
        e.target.value = '';
        return;
      }
      if (file.size > 25 * 1024 * 1024) {
        alert('Файл занадто великий (макс. 25MB)');
        e.target.value = '';
        return;
      }
    }

    setInvoiceFile(file);
  };

  const isInvalid = !formData.fromStorageId || isItemsInvalid;

  return (
    <form
      onSubmit={(e) => {
        e.preventDefault();
        onSubmit();
      }}
      className="space-y-6"
    >
      <div className="flex flex-col md:flex-row gap-2">
        <div className="w-full md:w-1/3">
          <InputField
            label="Дата"
            type="date"
            max={getTodayStr()}
            value={formData.date}
            onChange={(e) => setFormData({ ...formData, date: e.target.value })}
            required
          />
        </div>
        <div className="w-full md:w-1/3">
          <InputField
            label="№ Накладної"
            value={formData.invoiceNumber}
            readOnly={invoiceLocked}
            data-testid="relocation-input-invoice-number"
            onChange={(e) => setFormData({ ...formData, invoiceNumber: e.target.value })}
          />
        </div>
        <div className="space-y-2 w-full md:w-1/3">
          <Combobox
            items={storageItems}
            itemToStringValue={(s) => s.label}
            value={selectedStorage}
            virtualized
            disabled={invoiceLocked}
            onValueChange={(storage) => {
              setSelectedStorage(storage);
              return setFormData({ ...formData, fromStorageId: storage?.value || '' });
            }}
          >
            <ComboboxLabel className="font-medium leading-none" required={true}>
              Зі складу (Джерело)
              <FieldHint
                text={relocationHints.inputSource}
                className="ml-1.5"
                data-testid="relocation-input-hint-source"
              />
            </ComboboxLabel>
            <ComboboxInput placeholder="Оберіть склад..." data-testid="relocation-input-source" />
            <ComboboxContent side="bottom" className="max-h-96">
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

      <ReceiptDocsPolicy
        supplier={fromStorages.find((s) => String(s.id) === formData.fromStorageId)}
        date={formData.date}
        testId="relocation-input-docs-policy"
      />

      {invoiceSection}

      <div className="flex flex-col md:flex-row gap-2 items-end">
        <div className="w-full md:w-1/3 space-y-2">
          <Label htmlFor="invoice-file">Фото накладної</Label>
          <div className="relative flex items-center h-8 w-full bg-white border border-gray-200 rounded-lg px-2 overflow-hidden">
            <input
              id="invoice-file"
              type="file"
              accept={ACCEPT_ATTR}
              className="absolute inset-0 opacity-0 cursor-pointer z-10"
              onChange={handleFileChange}
            />
            <div className="flex items-center gap-2 w-full">
              {invoiceFile ? (
                <>
                  <span className="text-xs text-blue-600 font-medium truncate flex-1 pr-6">
                    {invoiceFile.name}
                  </span>
                  <button
                    type="button"
                    className="z-20 p-1 text-red-500 hover:bg-red-50 rounded-full transition-colors absolute right-1"
                    onClick={(e) => {
                      e.preventDefault();
                      e.stopPropagation();
                      setInvoiceFile(null);
                    }}
                  >
                    <XCircle className="w-4 h-4" />
                  </button>
                </>
              ) : showExistingFilePill ? (
                <>
                  <span className="text-xs text-blue-600 font-medium truncate flex-1 pr-6">
                    Файл вже завантажено
                  </span>
                  {onRemoveExisting && (
                    <button
                      type="button"
                      className="z-20 p-1 text-red-500 hover:bg-red-50 rounded-full transition-colors absolute right-1"
                      onClick={(e) => {
                        e.preventDefault();
                        e.stopPropagation();
                        onRemoveExisting();
                      }}
                    >
                      <XCircle className="w-4 h-4" />
                    </button>
                  )}
                </>
              ) : (
                <>
                  <ImageUp className="w-4 h-4 text-gray-400" />
                  <span className="text-xs text-gray-500 truncate">Вибрати файл...</span>
                </>
              )}
            </div>
          </div>
        </div>

        <div className="w-full md:w-1/3 h-8 flex items-center justify-end pb-1 pr-2">
          <div className="flex items-center space-x-2">
            <Checkbox
              id="isPaidByCash"
              checked={formData.isPaidByCash}
              onCheckedChange={(checked) =>
                setFormData({
                  ...formData,
                  isPaidByCash: !!checked,
                  paidAmount: checked ? formData.paidAmount : '',
                })
              }
            />
            <Label htmlFor="isPaidByCash">Оплата готівкою</Label>
          </div>
        </div>

        <div className="w-full md:w-1/3 min-h-[50px]">
          {(formData.isPaidByCash || itemsPaidTotal != null) && (
            <div className="space-y-2">
              <Label htmlFor="relocation-input-paid-amount">
                Сплачена сума<span className="ml-1 text-red-500">*</span>
              </Label>
              <MoneyInput
                id="relocation-input-paid-amount"
                placeholder="0.00"
                value={
                  itemsPaidTotal != null ? formatPaidTotal(itemsPaidTotal) : formData.paidAmount
                }
                readOnly={itemsPaidTotal != null}
                data-testid="relocation-input-paid-amount"
                onValueChange={(v) => setFormData({ ...formData, paidAmount: v })}
                required
              />
            </div>
          )}
        </div>
      </div>

      {itemsSection}

      <div className="space-y-2 md:col-span-2">
        <Label htmlFor="description">Примітки</Label>
        <Textarea
          id="description"
          autoComplete="off"
          value={formData.description}
          onChange={(e) => setFormData({ ...formData, description: e.target.value })}
        />
      </div>

      <div className="flex items-center gap-4 pt-4">
        <Button
          type="submit"
          disabled={submitting || isInvalid}
          data-testid="relocation-input-submit"
        >
          {submitting ? (
            <>
              <Loader2 className="animate-spin w-4 h-4 mr-2" />
              Обробка...
            </>
          ) : (
            submitLabel
          )}
        </Button>
        <Link to={returnTo()} className="text-gray-500 hover:underline text-sm">
          Скасувати
        </Link>
      </div>
    </form>
  );
};
