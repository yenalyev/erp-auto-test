import { useEffect, useMemo, useState } from 'react';
import { useLocation } from 'react-router';
import {
  RelocationInputForCrewForm,
  type RelocationInputForCrewFormData,
} from './RelocationInputForCrewForm';
import { useRelocationUpdateInput } from './useRelocationUpdateInput';
import { MaterialItemsSection } from './components/MaterialItemsSection';
import { Card, CardHeader, CardTitle, CardContent } from '@/components/ui/card';
import { Alert, AlertDescription, AlertTitle } from '@/components/ui/alert';
import { Loader2 } from 'lucide-react';
import { storagesApi } from '@/services/api';
import { type StorageHierarchyResponse, LocationKind } from '@/types/api';
import { type RelocationResponse } from '@/api/relocation';
import { useStorage } from '@/contexts/StorageContext';
import { UNATTACHED_CREWS, stockOwnerIdFrom, useUnitIndex } from '../crewPicker';

/**
 * Editing a receipt handed over by a fly point or by a crew of its own, against the stock that
 * actually holds the goods. The form opens on whoever it was made with; changing that is allowed,
 * and then nothing comes back from the storage left behind.
 */
export function RelocationUpdateInputCrewPage() {
  const location = useLocation();
  const original = (location.state as { relocation?: RelocationResponse } | null)?.relocation;
  const { selectedStorageId } = useStorage();

  const [units, setUnits] = useState<StorageHierarchyResponse[]>([]);
  const [pickedUnitId, setPickedUnitId] = useState<string | null>(null);
  const [pickedStockStorageId, setPickedStockStorageId] = useState<string | null>(null);
  const unitById = useUnitIndex(units);

  const originalSender = original?.sender;

  useEffect(() => {
    if (selectedStorageId === null) return;
    storagesApi.getUnitsThatHaveCrews(selectedStorageId).then(setUnits);
  }, [selectedStorageId]);

  // Where the form opens: a fly point stands for itself, while a crew names no unit of its own here,
  // so the point behind it is found in the tree.
  const openedOn = useMemo(() => {
    if (!originalSender || unitById.size === 0) return null;
    if (originalSender.kind !== LocationKind.CREW) {
      return { unit: String(originalSender.id), stock: String(originalSender.id) };
    }
    const parentId = originalSender.parentId;
    if (!parentId) return null;
    const stockOwnerId = stockOwnerIdFrom(originalSender.id, parentId, unitById);
    // A crew of a fly point is only its face, so the form opens on the point. A crew with no
    // point keeps its own goods, and is picked out of the list of those.
    return {
      unit: stockOwnerId === parentId ? String(parentId) : UNATTACHED_CREWS,
      stock: String(stockOwnerId),
    };
  }, [originalSender, unitById]);

  const senderLookup: 'resolving' | 'ready' | 'failed' = openedOn
    ? 'ready'
    : !originalSender || unitById.size === 0
      ? 'resolving'
      : 'failed';

  const unitId = pickedUnitId ?? openedOn?.unit ?? '';
  const stockStorageId = pickedStockStorageId ?? openedOn?.stock ?? '';

  // Only this receipt's own amounts come back, and only while the form still draws on the storage it
  // took them from. Which document names it — a crew or the point behind it — makes no difference.
  const relocation = useRelocationUpdateInput({
    storageId: stockStorageId ? Number(stockStorageId) : null,
    keepsGiveback: !!stockStorageId && stockStorageId === openedOn?.stock,
  });

  const crewFormData: RelocationInputForCrewFormData = {
    ...relocation.formData,
    unitId,
    stockStorageId,
  };

  // Only an actual pick is remembered; writing back the current value would freeze the form on
  // whatever it held before the unit tree landed.
  const setCrewFormData = (v: RelocationInputForCrewFormData) => {
    if (v.unitId !== unitId) setPickedUnitId(v.unitId);
    if (v.stockStorageId !== stockStorageId) setPickedStockStorageId(v.stockStorageId);
    const { unitId: _unitId, stockStorageId: _stockStorageId, ...rest } = v;
    relocation.setFormData(rest);
  };

  // The lines wait for the remainders they are measured against — laid out before those arrive,
  // they would be shown as over the limit until it lands.
  const itemsSection = (crewLabel: string) =>
    senderLookup === 'resolving' || relocation.stockLoading ? (
      <p className="text-sm text-gray-500">Завантаження залишків...</p>
    ) : stockStorageId ? (
      <MaterialItemsSection
        items={relocation.items}
        addItem={relocation.addItem}
        updateItem={relocation.updateItem}
        removeItem={relocation.removeItem}
        error={relocation.error}
        crewLabel={crewLabel}
        resources={relocation.resources}
        batches={relocation.batches}
        limits={relocation.limits}
      />
    ) : (
      <p className="text-sm text-gray-500">Оберіть екіпаж, щоб побачити наявні залишки</p>
    );

  if (relocation.loading) {
    return (
      <div className="max-w-4xl mx-auto flex flex-col items-center justify-center py-24">
        <Loader2 className="animate-spin w-10 h-10 text-blue-600 mb-4" />
        <p className="text-gray-500 text-lg">Завантаження...</p>
      </div>
    );
  }

  return (
    <div className="w-full lg:w-2/3 xl:w-3/4 max-w-3xl mx-auto space-y-6">
      <h1 className="text-3xl font-bold text-gray-800">Редагування отримання з точки вильоту</h1>

      {relocation.error && (
        <Alert variant="destructive">
          <AlertTitle>Помилка</AlertTitle>
          <AlertDescription>{relocation.error}</AlertDescription>
        </Alert>
      )}

      {senderLookup === 'failed' && (
        <Alert variant="destructive">
          <AlertTitle>Помилка</AlertTitle>
          <AlertDescription>
            Не вдалося визначити, звідки видавав «{originalSender?.name}». Оберіть точку вильоту
            вручну.
          </AlertDescription>
        </Alert>
      )}

      <fieldset
        disabled={relocation.submitting}
        className={relocation.submitting ? 'opacity-70 pointer-events-none' : ''}
      >
        <Card className="bg-white border shadow-sm">
          <CardHeader>
            <CardTitle>Форма отримання з точки вильоту</CardTitle>
          </CardHeader>
          <CardContent>
            <RelocationInputForCrewForm
              units={units}
              formData={crewFormData}
              setFormData={setCrewFormData}
              itemsSection={itemsSection}
              isItemsInvalid={relocation.isItemsInvalid}
              submitting={relocation.submitting}
              onSubmit={relocation.submit}
              invoiceFile={relocation.invoiceFile}
              setInvoiceFile={relocation.setInvoiceFile}
              hadInvoicePhoto={relocation.hadInvoicePhoto}
              removeExistingFile={relocation.removeExistingFile}
              onRemoveExisting={relocation.onRemoveExisting}
            />
          </CardContent>
        </Card>
        <div className={relocation.submitting ? 'text-center text-gray-500 py-2' : 'hidden'}>
          Збереження...
        </div>
      </fieldset>
    </div>
  );
}
