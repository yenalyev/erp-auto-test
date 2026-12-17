import { useEffect, useMemo, useState } from 'react';
import { useNavigate, useSearchParams } from 'react-router';
import { toast } from 'sonner';
import { storagesApi } from '@/services/api';
import {
  type ResourceResponse,
  StorageRelation,
  type StorageItemBatchResponse,
  type StorageItemResponse,
  type StorageSimpleResponse,
  LocationKind,
  LocationFeature,
  type SimpleResponse,
} from '@/types/api';
import { type RelocationItem } from '@/types/app.types';
import { useStorage } from '@/contexts/StorageContext';
import { useCanReconcile } from '@/pages/supplier-invoices/useInvoicePermissions';
import { supplierInvoicesApi, type ReceiptInvoiceRequest } from '@/api/supplierInvoices';
import { type InvoiceParseResponse } from '@/api/relocationInvoiceImport';
import { inventoryApi } from '@/api/inventory';
import { relocationsApi, type RelocationItemBatch } from '@/api/relocation';
import { getTodayStr } from '@/utils/dateTimeUtil';
import { itemsPaidTotal as getItemsPaidTotal, paidAmountOrNull } from '../paidAmount';
import { buildResourceLimits, itemExceedsLimit } from '../relocationLimits';
import { resourceReconciliationApi } from '@/api/resourceReconciliation';
import { type InvoiceImportResult } from './components/InvoiceImportDialog';
import { documentLineName, invoiceRowsProblem } from '@/pages/supplier-invoices/parsedLines';
import {
  importedInvoiceLines,
  invoiceItems,
  invoiceLineIdOf,
  newInvoiceLines,
  RECEIVABLE_INVOICE_STATUSES,
  type ReceiptDocument,
  type ReceiptItem,
} from './receiptInvoice';
import axios from 'axios';

/**
 * `stockStorageId` turns the lines into a pick from a known stock instead of a free-text list: a
 * receipt from a crew is served by the storage that actually holds the goods (the crew's fly point,
 * or the crew itself), so that is what the form has to offer and measure against. Leave it out for a
 * receipt from outside, where nothing is known about the sender's stock; pass `null` while no crew is
 * picked yet.
 */
export function useRelocationCreateInput(stockStorageId?: number | null) {
  const navigate = useNavigate();
  const { selectedStorageId } = useStorage();
  const fromStock = stockStorageId !== undefined;
  const [searchParams] = useSearchParams();
  const invoiceParam = fromStock ? null : searchParams.get('invoice');
  const reconciles = useCanReconcile();

  const [fromStorages, setFromStorages] = useState<StorageSimpleResponse[]>([]);
  const [resources, setResources] = useState<StorageItemResponse[]>([]);
  const [batches, setBatches] = useState<Record<string, StorageItemBatchResponse[]>>({});
  /** The remainders the lines are measured against are still on their way. */
  const [stockLoading, setStockLoading] = useState(false);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  const [formData, setFormData] = useState({
    description: '',
    fromStorageId: '',
    toStorageId: '',
    invoiceNumber: '',
    date: getTodayStr(),
    isPaidByCash: false,
    paidAmount: '',
  });

  const [invoiceFile, setInvoiceFile] = useState<File | null>(null);

  const [receiptDocument, setReceiptDocument] = useState<ReceiptDocument | null>(null);
  const [invoiceNotice, setInvoiceNotice] = useState<string | null>(null);
  const [documentDate, setDocumentDate] = useState('');
  const [services, setServices] = useState<SimpleResponse[]>([]);
  const [serviceId, setServiceId] = useState('');

  const [items, setItems] = useState<ReceiptItem[]>([
    { id: '', resourceId: '', amount: '', hasError: 'false', batches: [] },
  ]);

  useEffect(() => {
    (async () => {
      if (selectedStorageId) {
        try {
          setLoading(true);
          const storagesData = await storagesApi.getNames(
            [],
            [LocationKind.LOCATION],
            true,
            StorageRelation.EXTERNAL,
            selectedStorageId,
            [LocationFeature.RELOCATIONS]
          );

          setFromStorages(storagesData);

          setFormData({ ...formData, toStorageId: String(selectedStorageId) });
          setError(null);
        } catch {
          setError('Не вдалося завантажити дані');
        } finally {
          setLoading(false);
        }
      }
    })();
  }, [selectedStorageId]);

  useEffect(() => {
    if (!fromStock) {
      return;
    }
    // Another crew means another stock — rows picked from the previous one no longer apply.
    setItems([{ id: '', resourceId: '', amount: '', hasError: 'false', batches: [] }]);
    setBatches({});
    if (stockStorageId === null) {
      setResources([]);
      setStockLoading(false);
      return;
    }
    setStockLoading(true);
    storagesApi
      .getStorageItem(stockStorageId)
      .then(setResources)
      .catch(() => {
        setResources([]);
        setError('Не вдалося завантажити залишки екіпажа');
      })
      .finally(() => setStockLoading(false));
  }, [stockStorageId, fromStock]);

  const canReconcile = !!formData.toStorageId && reconciles(formData.toStorageId);
  const savesInvoice = canReconcile && receiptDocument != null;
  const invoiceProblem = useMemo(
    () =>
      canReconcile && receiptDocument?.kind === 'import'
        ? invoiceRowsProblem(receiptDocument.lines)
        : null,
    [canReconcile, receiptDocument]
  );

  useEffect(() => {
    if (!invoiceParam || loading || !formData.toStorageId) {
      return;
    }
    if (!canReconcile) {
      setInvoiceNotice(
        'Немає права зіставляти надходження цієї локації з накладними. Форму відкрито без накладної.'
      );
      return;
    }
    let cancelled = false;
    supplierInvoicesApi
      .get(Number(invoiceParam))
      .then((invoice) => {
        if (cancelled) return;
        const lines = invoiceItems(invoice);
        const problem = !RECEIVABLE_INVOICE_STATUSES.includes(invoice.status)
          ? `Накладна ${invoice.number} не відкрита для приймання.`
          : !fromStorages.some((s) => s.id === invoice.supplier.id)
            ? `Постачальник «${invoice.supplier.name}» недоступний як джерело для цієї локації.`
            : lines.length === 0
              ? `У накладній ${invoice.number} немає ресурсів, що чекають на приймання.`
              : null;
        if (problem) {
          setInvoiceNotice(`${problem} Форму відкрито без накладної.`);
          return;
        }
        setItems(lines);
        setFormData((prev) => ({
          ...prev,
          fromStorageId: String(invoice.supplier.id),
          invoiceNumber: invoice.number,
        }));
        setReceiptDocument({ kind: 'invoice', invoice });
      })
      .catch(() => {
        if (!cancelled)
          setInvoiceNotice('Не вдалося завантажити накладну. Форму відкрито без неї.');
      });
    return () => {
      cancelled = true;
    };
  }, [invoiceParam, loading, formData.toStorageId, canReconcile, fromStorages]);

  useEffect(() => {
    if (receiptDocument?.kind !== 'import' || services.length > 0) {
      return;
    }
    supplierInvoicesApi
      .services()
      .then(setServices)
      .catch(() => setError('Не вдалося завантажити служби'));
  }, [receiptDocument, services.length]);

  const limits = useMemo(() => buildResourceLimits(resources), [resources]);

  const loadBatches = async (resourceId: number, storageItemId: number) => {
    if (stockStorageId == null) {
      return;
    }
    const data = await inventoryApi.getBatches(stockStorageId, storageItemId, true);
    setBatches((prev) => ({ ...prev, [resourceId]: data }));
  };

  const itemsPaidTotal = useMemo(() => getItemsPaidTotal(items), [items]);

  const submit = async () => {
    if (!formData.fromStorageId) {
      setError('Виберіть склад-джерело');
      return;
    }
    if (!formData.toStorageId) {
      setError('Виберіть, кому відправляєте');
      return;
    }
    const clearedItems = items.filter(
      (i) => i.resourceId && i.amount && !isNaN(Number(i.amount)) && Number(i.amount) > 0
    );
    if (clearedItems.length === 0) {
      setError('Додайте хоча б один ресурс для переміщення');
      return;
    }

    const paidAmount = itemsPaidTotal ?? (Number(formData.paidAmount) || 0);
    if (formData.isPaidByCash && (!paidAmount || paidAmount <= 0)) {
      setError('Вкажіть суму оплати готівкою');
      return;
    }

    const effectiveServiceId = serviceId || String(services[0]?.id ?? '');
    let supplierInvoice: ReceiptInvoiceRequest | undefined;
    let indexByRow = new Map<number, number>();
    if (canReconcile && receiptDocument?.kind === 'invoice') {
      supplierInvoice = { invoiceId: receiptDocument.invoice.id };
    } else if (canReconcile && receiptDocument?.kind === 'import') {
      if (invoiceProblem) {
        setError(`${invoiceProblem} Виправте Excel і завантажте знову або відкріпіть накладну.`);
        return;
      }
      if (!formData.invoiceNumber.trim()) {
        setError('Вкажіть № накладної, щоб зберегти накладну постачальника');
        return;
      }
      if (!documentDate || !effectiveServiceId) {
        setError('Вкажіть дату накладної та службу');
        return;
      }
      const built = newInvoiceLines(receiptDocument.lines, clearedItems);
      indexByRow = built.indexByRow;
      supplierInvoice = {
        number: formData.invoiceNumber.trim(),
        documentDate,
        serviceIds: [Number(effectiveServiceId)],
        lines: built.lines,
      };
    }

    try {
      setSubmitting(true);

      const requestData = {
        description: formData.description,
        senderId: Number(formData.fromStorageId),
        recipientId: Number(formData.toStorageId),
        invoiceNumber: formData.invoiceNumber,
        date: formData.date,
        isPaidByCash: formData.isPaidByCash,
        paidAmount,
        supplierInvoice,
        items: clearedItems.map((i) => ({
          resourceId: Number(i.resourceId),
          amount: Number(i.amount),
          // Goods coming from a crew are already on the books, so they travel with the batches they
          // are held in — an empty list lets the backend take them FIFO. A receipt from outside gets
          // a new batch from the backend, numbered dd.MM.yyyy-resourceId-N after the document date.
          ...(supplierInvoice?.invoiceId != null && { invoiceLineId: invoiceLineIdOf(i) }),
          ...(supplierInvoice?.lines && {
            invoiceLineIndex:
              i.importRowIndex == null ? null : (indexByRow.get(i.importRowIndex) ?? null),
          }),
          batches: fromStock
            ? i.batches.map((b) => ({
                batchUuid: b.batchUuid,
                batchNumber: b.batchNumber,
                amount: b.amount,
                isProduced: b.isProduced,
              }))
            : [
                {
                  amount: i.amount,
                  isProduced: false,
                  paidAmount: paidAmountOrNull(i.paidAmount),
                  accResourceId: i.accResourceId || null,
                },
              ],
        })),
      };

      const received = await relocationsApi.receive(requestData, invoiceFile);
      const fromSupplier =
        fromStorages.find((s) => s.id === received.sender.id)?.relation ===
        StorageRelation.EXTERNAL;
      const invoiceId = received.supplierInvoiceId;
      toast.success('Переміщення створено', {
        action: invoiceId
          ? {
              label: 'Відкрити накладну',
              onClick: () => navigate(`/supplier-invoices/${invoiceId}`),
            }
          : fromSupplier
            ? {
                label: 'Зіставити накладну',
                onClick: () =>
                  navigate(
                    `/relocations?tab=receivedRelocations&documentsFor=${received.id}&documentsMode=enter`
                  ),
              }
            : undefined,
      });
      globalThis.dispatchEvent(new CustomEvent('relocation-updated'));
      navigate('/relocations');
    } catch (err) {
      console.log(err);
      let message = '';
      if (
        axios.isAxiosError(err) &&
        (err?.response?.status === 400 || err?.response?.status === 409)
      ) {
        message = ': ' + err.response?.data?.errors[0]?.messages[0];
      }
      setError('Не вдалося створити переміщення:\n' + message);
      setSubmitting(false);
    }
  };

  const applyInvoiceImport = async (result: InvoiceImportResult, parsed: InvoiceParseResponse) => {
    // Saved before the rows are built, so each row's accounting name is already on the resource.
    if (result.remember) {
      const links = result.lines
        .filter((l) => l.manual && l.accResourceId)
        .map((l) => ({
          source: 'ACCOUNTING' as const,
          externalId: l.accResourceId,
          externalName: l.rawName || l.accResourceId,
          resourceIds: [l.resource.id],
        }));
      const results = await Promise.allSettled(links.map((l) => resourceReconciliationApi.link(l)));
      if (results.some((r) => r.status === 'rejected')) {
        toast.warning('Не всі зіставлення вдалося запам’ятати');
      }
    }
    const documentNames = new Map(parsed.lines.map((l) => [l.rowIndex, documentLineName(l)]));
    setItems(
      result.lines.map((l) => ({
        id: '',
        importRowIndex: l.rowIndex,
        resourceId: String(l.resource.id),
        // The parse answer carries no more of the resource than this; the row only reads id, name and unit.
        resource: {
          id: l.resource.id,
          name: l.resource.name,
          unit: { id: 0, name: l.resource.unit, shortName: l.resource.unit },
        } as ResourceResponse,
        amount: l.quantity,
        paidAmount: l.lineTotal,
        accResourceId: l.accResourceId,
        accResourceName: documentNames.get(l.rowIndex) || l.rawName,
        hasError: 'false',
        batches: [],
      }))
    );
    setFormData((prev) => ({
      ...prev,
      invoiceNumber: result.number,
      date: result.date,
      description: result.description,
      fromStorageId: result.fromStorageId,
    }));
    setReceiptDocument({ kind: 'import', lines: importedInvoiceLines(parsed.lines, result.lines) });
    setDocumentDate(parsed.date && parsed.date <= getTodayStr() ? parsed.date : result.date);
    setInvoiceNotice(null);
  };

  const detachInvoice = () => {
    setReceiptDocument(null);
    setError(null);
  };

  const addItem = () =>
    setItems([...items, { id: '', resourceId: '', amount: '', hasError: 'false', batches: [] }]);

  const removeItem = (index: number) => setItems(items.filter((_, i) => i !== index));

  const updateItem = (
    index: number,
    field: keyof RelocationItem,
    value: string | RelocationItemBatch[] | ResourceResponse
  ) => {
    if (fromStock) {
      updateItemFromStock(index, field, value);
      return;
    }
    setItems((prev) => {
      const copy = [...prev];
      const item = { ...(copy[index] as RelocationItem) };

      if (field === 'resource' && value && typeof value === 'object' && !Array.isArray(value)) {
        const resource = value as ResourceResponse;
        if (item.resourceId !== String(resource.id)) {
          // The accounting name belongs to the old resource.
          item.accResourceId = '';
          item.accResourceName = '';
        }
        item.resource = resource;
        item.resourceId = String(resource.id);
      } else if (typeof value === 'string') {
        (
          item as Record<
            string,
            string | boolean | RelocationItemBatch[] | ResourceResponse | undefined
          >
        )[field] = value;
      }

      item.hasError = 'false';
      copy[index] = item;
      return copy;
    });
  };

  /** The handout's own line editing: a resource is picked from the stock, and capped by it. */
  const updateItemFromStock = (
    index: number,
    field: keyof RelocationItem,
    value: string | RelocationItemBatch[] | ResourceResponse
  ) => {
    const copy = [...items];
    const currentItem = { ...copy[index] };

    if (field === 'batches' && Array.isArray(value)) {
      currentItem.batches = value;
      const total = value.reduce((sum, b) => sum + (Number(b.amount) || 0), 0);
      currentItem.amount = total > 0 ? String(total) : '';
    } else if (typeof value === 'string') {
      (currentItem[field] as string) = value;
    }

    if (field === 'resourceId') {
      currentItem.batches = [];
      currentItem.amount = '';
      const availableResource = resources.find(
        (r) => r.resource.id.toString() === currentItem.resourceId
      );
      if (availableResource) {
        loadBatches(availableResource.resource.id, Number(availableResource.id));
      }
    }

    currentItem.hasError = String(itemExceedsLimit(currentItem, limits, batches));
    copy[index] = currentItem;
    setItems(copy);
  };

  return {
    fromStorages,
    resources,
    batches,
    limits,
    stockLoading,
    loading,
    error,
    submitting,
    formData,
    setFormData,
    items,
    itemsPaidTotal,
    addItem,
    removeItem,
    updateItem,
    invoiceFile,
    setInvoiceFile,
    applyInvoiceImport,
    receiptDocument,
    savesInvoice,
    invoiceProblem,
    detachInvoice,
    invoiceNotice,
    documentDate,
    setDocumentDate,
    services,
    serviceId: serviceId || String(services[0]?.id ?? ''),
    setServiceId,
    submit,
  };
}
