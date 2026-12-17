import { useLocation } from 'react-router';
import { useRelocationUpdateInput } from './useRelocationUpdateInput';
import { RelocationInputForm } from './RelocationInputForm';
import { RelocationUpdateInputCrewPage } from './RelocationUpdateInputCrewPage';
import { MaterialItemsSection } from './components/MaterialItemsSection';
import { EquipmentItemsSection } from './components/EquipmentItemsSection';
import { Card, CardContent } from '@/components/ui/card';
import { Alert, AlertTitle, AlertDescription } from '@/components/ui/alert';
import { Loader2 } from 'lucide-react';
import { LocationKind } from '@/types/api';
import { type RelocationResponse } from '@/api/relocation';
import { RelocationType } from '@/constants/relocation-constants';

export function RelocationUpdateInputPage() {
  const location = useLocation();
  const relocation = (location.state as { relocation?: RelocationResponse } | null)?.relocation;
  // A receipt handed over from inside is edited the way it was made: against the stock that actually
  // holds the goods. Everything else came from outside, where nothing is known about that stock.
  const fromOwnStock =
    (relocation?.sender.kind === LocationKind.CREW ||
      relocation?.sender.kind === LocationKind.FLY_POINT) &&
    relocation.type !== RelocationType.EQUIPMENT;

  return fromOwnStock ? <RelocationUpdateInputCrewPage /> : <RelocationUpdateInputExternalPage />;
}

function RelocationUpdateInputExternalPage() {
  const relocation = useRelocationUpdateInput();

  if (relocation.loading) {
    return (
      <div className="max-w-4xl mx-auto flex flex-col items-center justify-center py-24">
        <Loader2 className="animate-spin w-10 h-10 text-blue-600 mb-4" />
        <p className="text-gray-500 text-lg">Завантаження...</p>
      </div>
    );
  }

  const itemsSection = relocation.isEquipment ? (
    <EquipmentItemsSection
      availableEquipment={relocation.availableEquipment}
      selectedIds={relocation.equipmentIds}
      onChange={relocation.setEquipmentIds}
    />
  ) : (
    <MaterialItemsSection
      items={relocation.items}
      addItem={relocation.addItem}
      updateItem={relocation.updateItem}
      removeItem={relocation.removeItem}
      error={relocation.error}
    />
  );

  return (
    <div className="w-full lg:w-2/3 xl:w-3/4 max-w-3xl mx-auto space-y-6">
      <h1 className="text-3xl font-bold text-gray-800">Редагування отримання</h1>

      {relocation.error && (
        <Alert variant="destructive">
          <AlertTitle>Помилка</AlertTitle>
          <AlertDescription>{relocation.error}</AlertDescription>
        </Alert>
      )}

      <Card className="bg-white border shadow-sm">
        <CardContent>
          <RelocationInputForm
            fromStorages={relocation.fromStorages}
            formData={relocation.formData}
            setFormData={relocation.setFormData}
            itemsSection={itemsSection}
            isItemsInvalid={relocation.isItemsInvalid}
            itemsPaidTotal={relocation.itemsPaidTotal}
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
    </div>
  );
}
