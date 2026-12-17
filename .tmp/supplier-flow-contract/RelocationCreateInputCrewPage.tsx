import { useEffect, useMemo, useState } from 'react';
import {
  RelocationInputForCrewForm,
  type RelocationInputForCrewFormData,
} from './RelocationInputForCrewForm';
import { useRelocationCreateInput } from './useRelocationCreateInput';
import { MaterialItemsSection } from './components/MaterialItemsSection';
import { Card, CardHeader, CardTitle, CardContent } from '@/components/ui/card';
import { Alert, AlertDescription, AlertTitle } from '@/components/ui/alert';
import { Loader2 } from 'lucide-react';
import { PageHelp } from '@/components/help';
import { relocationHelp } from '@/help/relocation';
import { storagesApi } from '@/services/api';
import { type StorageHierarchyResponse } from '@/types/api';
import { useStorage } from '@/contexts/StorageContext';

export function RelocationCreateInputCrewPage() {
  const { selectedStorageId } = useStorage();
  const [units, setUnits] = useState<StorageHierarchyResponse[]>([]);
  const [unitId, setUnitId] = useState('');
  // The goods on offer are the ones the crew's fly point holds, not the crew's own — see
  // RelocationUtil.stockOwnerOf on the backend.
  const [stockStorageId, setStockStorageId] = useState('');
  const relocation = useRelocationCreateInput(stockStorageId ? Number(stockStorageId) : null);

  useEffect(() => {
    if (selectedStorageId === null) return;
    storagesApi.getUnitsThatHaveCrews(selectedStorageId).then(setUnits);
  }, [selectedStorageId]);

  const crewFormData: RelocationInputForCrewFormData = {
    ...relocation.formData,
    unitId,
    stockStorageId,
  };

  const setCrewFormData = (v: RelocationInputForCrewFormData) => {
    setUnitId(v.unitId);
    setStockStorageId(v.stockStorageId);
    const { unitId: _unitId, stockStorageId: _stockStorageId, ...rest } = v;
    relocation.setFormData(rest);
  };

  const isItemsInvalid = useMemo(() => {
    const hasErr = relocation.items.some((i) => i.hasError === 'true');
    const noItems =
      relocation.items.filter((i) => i.resourceId && Number(i.amount) > 0).length === 0;
    return hasErr || noItems;
  }, [relocation.items]);

  if (relocation.loading) {
    return (
      <div className="px-6 py-12 text-center text-gray-500">
        <Loader2 className="mx-auto w-12 h-12 animate-spin text-gray-400 mb-4" />
        <p>Завантаження...</p>
      </div>
    );
  }

  // Nothing to offer until a crew names the storage the goods come off, and an empty resource
  // picker reads as "nothing in stock" rather than "nothing asked yet".
  const itemsSection = (crewLabel: string) =>
    relocation.stockLoading ? (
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

  return (
    <div className="w-full lg:w-2/3 xl:w-3/4 max-w-3xl mx-auto space-y-6">
      <div className="flex flex-wrap items-center justify-between gap-3">
        <h1 className="text-3xl font-bold text-gray-800">Отримання з точки вильоту</h1>
        <PageHelp content={relocationHelp.inputCrew} testIdPrefix="relocation-input-crew" />
      </div>

      {relocation.error && (
        <Alert variant="destructive" className="mb-4">
          <AlertTitle>Помилка</AlertTitle>
          <AlertDescription>{relocation.error}</AlertDescription>
        </Alert>
      )}

      <fieldset
        disabled={relocation.submitting}
        className={relocation.submitting ? 'opacity-70 pointer-events-none' : ''}
      >
        <Card className="bg-white shadow-sm">
          <CardHeader>
            <CardTitle>Форма отримання з точки вильоту</CardTitle>
          </CardHeader>
          <CardContent>
            <RelocationInputForCrewForm
              units={units}
              formData={crewFormData}
              setFormData={setCrewFormData}
              itemsSection={itemsSection}
              isItemsInvalid={isItemsInvalid}
              submitting={relocation.submitting}
              onSubmit={relocation.submit}
              invoiceFile={relocation.invoiceFile}
              setInvoiceFile={relocation.setInvoiceFile}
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
