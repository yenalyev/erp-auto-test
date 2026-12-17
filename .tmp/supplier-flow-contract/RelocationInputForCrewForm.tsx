import React from 'react';
import { Link } from 'react-router';
import { useRelocationsReturnTo } from '@/pages/relocation/useRelocationsReturnTo';
import { type StorageHierarchyResponse, LocationKind } from '@/types/api';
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
import { Label } from '@/components/ui/label';
import { HierarchicalStorageSelect } from '@/components/ui/hierarchical-storage-select';
import {
  UNATTACHED_CREWS,
  crewOptionLabel,
  crewPathLabel,
  stockOwnerIdOf,
  useCrews,
  useUnitIndex,
} from '../crewPicker';
import { getTodayStr } from '@/utils/dateTimeUtil';
import { FieldHint } from '@/components/help';
import { relocationHints } from '@/help/relocation';

export interface RelocationInputForCrewFormData {
  description: string;
  fromStorageId: string;
  toStorageId: string;
  invoiceNumber: string;
  date: string;
  isPaidByCash: boolean;
  paidAmount: string;
  unitId: string;
  /**
   * Where the goods handed over actually sit: the crew's fly point, or the crew itself when it has
   * none. The crew stays the sender on the document — this only says whose stock to offer.
   */
  stockStorageId: string;
}

interface Props {
  units: StorageHierarchyResponse[];
  formData: RelocationInputForCrewFormData;
  setFormData: (v: RelocationInputForCrewFormData) => void;
  itemsSection: (crewLabel: string) => React.ReactNode;
  isItemsInvalid: boolean;
  submitting: boolean;
  onSubmit: () => void;
  invoiceFile: File | null;
  setInvoiceFile: (f: File | null) => void;
  hadInvoicePhoto?: boolean;
  removeExistingFile?: boolean;
  onRemoveExisting?: () => void;
}

const ALLOWED_TYPES = ['image/jpeg', 'image/png', 'image/webp', 'image/heic', 'application/pdf'];
const ACCEPT_ATTR = '.jpg,.jpeg,.png,.webp,.heic,.pdf';

const UNIT_SELECT_EXTRAS = [{ value: UNATTACHED_CREWS, name: 'Не прив’язані до точки вильоту' }];

export const RelocationInputForCrewForm: React.FC<Props> = ({
  units,
  formData,
  setFormData,
  itemsSection,
  isItemsInvalid,
  submitting,
  onSubmit,
  invoiceFile,
  setInvoiceFile,
  hadInvoicePhoto = false,
  removeExistingFile = false,
  onRemoveExisting,
}) => {
  const returnTo = useRelocationsReturnTo();
  const showExistingFilePill = !invoiceFile && hadInvoicePhoto && !removeExistingFile;

  const unitById = useUnitIndex(units);
  // A fly point hands the goods over itself: the crews under it hold nothing, so naming one would
  // add a name and nothing else. Only crews that belong to no point are picked out one by one.
  const picksCrew = formData.unitId === UNATTACHED_CREWS;
  const crews = useCrews(units, picksCrew ? formData.unitId : '');
  const crewItems = React.useMemo(
    () =>
      crews.map((crew) => ({
        label: crewOptionLabel(crew),
        value: String(crew.id),
      })),
    [crews]
  );
  // Read off whoever the form names, so a form opened on one already — an edit — names it too.
  const crewLabel = picksCrew
    ? crewPathLabel(crews.find((crew) => String(crew.id) === formData.fromStorageId))
    : (unitById.get(Number(formData.fromStorageId))?.name ?? '');
  const [selectedCrew, setSelectedCrew] = React.useState<{
    label: string;
    value: string;
  } | null>(null);

  /** A fly point is the sender itself; anything else only narrows down where to look next. */
  const pickUnit = (id: string | undefined) => {
    const picked = id ? unitById.get(Number(id)) : undefined;
    const senderId = picked?.kind === LocationKind.FLY_POINT ? String(picked.id) : '';
    setSelectedCrew(null);
    setFormData({
      ...formData,
      unitId: id ?? '',
      fromStorageId: senderId,
      stockStorageId: senderId,
    });
  };

  React.useEffect(() => {
    if (unitById.size === 1) {
      pickUnit(String([...unitById.keys()][0]));
    }
  }, [unitById]); // eslint-disable-line react-hooks/exhaustive-deps

  // A form opened on a document that still names a crew of this point: the point is what is shown,
  // so it is what has to be saved. Otherwise the sender would quietly stay someone the form hides.
  const pickedFlyPoint = !picksCrew ? unitById.get(Number(formData.unitId)) : undefined;
  React.useEffect(() => {
    if (pickedFlyPoint?.kind !== LocationKind.FLY_POINT) return;
    const senderId = String(pickedFlyPoint.id);
    if (formData.fromStorageId !== senderId) {
      setFormData({ ...formData, fromStorageId: senderId, stockStorageId: senderId });
    }
  }, [pickedFlyPoint, formData.fromStorageId]); // eslint-disable-line react-hooks/exhaustive-deps

  React.useEffect(() => {
    if (!formData.fromStorageId) {
      setSelectedCrew(null);
      return;
    }
    if (selectedCrew?.value === formData.fromStorageId) return;
    const match = crewItems.find((s) => s.value === formData.fromStorageId);
    if (match) setSelectedCrew(match);
  }, [formData.fromStorageId, crewItems, selectedCrew]);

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
        <div className="w-full md:w-36 shrink-0">
          <InputField
            label="Дата"
            type="date"
            max={getTodayStr()}
            value={formData.date}
            onChange={(e) => setFormData({ ...formData, date: e.target.value })}
            required
          />
        </div>

        <div className="space-y-2 w-full md:flex-1">
          <Label className="font-medium leading-none" required>
            Точка вильоту
            <FieldHint
              text={relocationHints.inputCrewPoint}
              className="ml-1.5"
              data-testid="relocation-input-crew-hint-point"
            />
          </Label>
          <HierarchicalStorageSelect
            storages={units}
            value={formData.unitId || undefined}
            onChange={pickUnit}
            placeholder="Оберіть точку вильоту..."
            showAllOption={false}
            extraOptions={UNIT_SELECT_EXTRAS}
            searchable
          />
        </div>

        {picksCrew && (
          <div className="space-y-2 w-full md:flex-1">
            <Combobox
              items={crewItems}
              itemToStringValue={(s) => s.label}
              virtualized
              value={selectedCrew}
              onValueChange={(crew) => {
                const picked = crews.find((c) => String(c.id) === crew?.value);
                setSelectedCrew(crew);
                return setFormData({
                  ...formData,
                  fromStorageId: crew?.value || '',
                  stockStorageId: picked ? String(stockOwnerIdOf(picked)) : '',
                });
              }}
            >
              <ComboboxLabel className="font-medium leading-none" required={true}>
                Екіпаж
              </ComboboxLabel>
              <ComboboxInput placeholder="Оберіть екіпаж..." />
              <ComboboxContent side="bottom" className="max-h-96">
                <ComboboxEmpty>Не знайдено</ComboboxEmpty>
                <ComboboxList>
                  {(crew) => (
                    <ComboboxItem key={crew.value} value={crew}>
                      {crew.label}
                    </ComboboxItem>
                  )}
                </ComboboxList>
              </ComboboxContent>
            </Combobox>
          </div>
        )}
      </div>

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
      </div>

      {itemsSection(crewLabel)}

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
        <Button type="submit" disabled={submitting || isInvalid}>
          {submitting ? (
            <>
              <Loader2 className="animate-spin w-4 h-4 mr-2" />
              Обробка...
            </>
          ) : (
            'Підтвердити'
          )}
        </Button>
        <Link to={returnTo()} className="text-gray-500 hover:underline text-sm">
          Скасувати
        </Link>
      </div>
    </form>
  );
};
