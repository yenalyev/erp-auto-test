import { useMemo } from 'react';
import { useRelocationCreateInput } from './useRelocationCreateInput';
import { RelocationInputForm } from './RelocationInputForm';
import { MaterialItemsSection } from './components/MaterialItemsSection';
import { Card, CardContent } from '@/components/ui/card';
import { Alert, AlertTitle, AlertDescription } from '@/components/ui/alert';
import { Loader2 } from 'lucide-react';
import { PageHelp } from '@/components/help';
import { relocationHelp } from '@/help/relocation';
import { InvoiceImportButton } from './components/InvoiceImportButton';
import { ReceiptInvoiceCard } from './components/ReceiptInvoiceCard';
import { hasDuplicateAccounting } from '../accountingDuplicates';
import { hasInvalidPaidAmount } from '../paidAmount';

export function RelocationCreateInputPage() {
  const relocation = useRelocationCreateInput();

  const isItemsInvalid = useMemo(
    () =>
      relocation.items.some((i) => i.hasError === 'true') ||
      relocation.items.length === 0 ||
      hasDuplicateAccounting(relocation.items) ||
      hasInvalidPaidAmount(relocation.items),
    [relocation.items]
  );

  if (relocation.loading) {
    return (
      <div className="max-w-4xl mx-auto flex flex-col items-center justify-center py-24">
        <Loader2 className="animate-spin w-10 h-10 text-blue-600 mb-4" />
        <p className="text-gray-500 text-lg">Завантаження...</p>
      </div>
    );
  }

  const byInvoice = relocation.savesInvoice && relocation.receiptDocument?.kind === 'invoice';

  const itemsSection = (
    <MaterialItemsSection
      items={relocation.items}
      addItem={relocation.addItem}
      updateItem={relocation.updateItem}
      removeItem={relocation.removeItem}
      error={relocation.error}
      autoSelectAccounting
    />
  );

  return (
    <div className="w-full lg:w-2/3 xl:w-3/4 max-w-3xl mx-auto space-y-6">
      <div className="flex items-center justify-between gap-4">
        <h1 className="text-3xl font-bold text-gray-800">Отримано</h1>
        <div className="flex flex-wrap items-center justify-end gap-2">
          {!byInvoice && (
            <InvoiceImportButton
              recipientId={relocation.formData.toStorageId}
              fromStorages={relocation.fromStorages}
              current={{
                number: relocation.formData.invoiceNumber,
                date: relocation.formData.date,
                description: relocation.formData.description,
                fromStorageId: relocation.formData.fromStorageId,
              }}
              onApply={relocation.applyInvoiceImport}
            />
          )}
          <PageHelp content={relocationHelp.input} testIdPrefix="relocation-input" />
        </div>
      </div>

      {relocation.invoiceNotice && (
        <Alert data-testid="relocation-input-invoice-notice">
          <AlertTitle>Накладна</AlertTitle>
          <AlertDescription>{relocation.invoiceNotice}</AlertDescription>
        </Alert>
      )}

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
            isItemsInvalid={isItemsInvalid}
            itemsPaidTotal={relocation.itemsPaidTotal}
            submitting={relocation.submitting}
            onSubmit={relocation.submit}
            invoiceFile={relocation.invoiceFile}
            setInvoiceFile={relocation.setInvoiceFile}
            invoiceLocked={byInvoice}
            submitLabel={relocation.savesInvoice ? 'Підтвердити й зіставити' : 'Підтвердити'}
            invoiceSection={
              relocation.savesInvoice &&
              relocation.receiptDocument && (
                <ReceiptInvoiceCard
                  document={relocation.receiptDocument}
                  items={relocation.items}
                  documentDate={relocation.documentDate}
                  setDocumentDate={relocation.setDocumentDate}
                  services={relocation.services}
                  serviceId={relocation.serviceId}
                  setServiceId={relocation.setServiceId}
                  problem={relocation.invoiceProblem}
                  onDetach={relocation.detachInvoice}
                />
              )
            }
          />
        </CardContent>
      </Card>
    </div>
  );
}
