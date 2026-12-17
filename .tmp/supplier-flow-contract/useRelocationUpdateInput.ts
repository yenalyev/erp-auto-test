import { useCallback, useEffect, useMemo, useState } from 'react';
import { useLocation, useNavigate, useParams } from 'react-router';
import { useRelocationsReturnTo } from '@/pages/relocation/useRelocationsReturnTo';
import { storagesApi } from '@/services/api';
import {
  type EquipmentSimpleResponse,
  type ResourceResponse,
  StorageRelation,
  type StorageItemBatchResponse,
  type StorageItemResponse,
  type StorageSimpleResponse,
  LocationKind,
  LocationFeature,
} from '@/types/api';
import { type RelocationItem } from '@/types/app.types';
import { useStorage } from '@/contexts/StorageContext';
import { inventoryApi } from '@/api/inventory';
import {
  relocationsApi,
  type RelocationItemBatch,
  type RelocationResponse,
} from '@/api/relocation';
import { RelocationType } from '@/constants/relocation-constants';
import { hasDuplicateAccounting } from '../accountingDuplicates';
import {
  hasInvalidPaidAmount,
  itemsPaidTotal as getItemsPaidTotal,
  paidAmountOrNull,
} from '../paidAmount';
import {
  buildResourceLimits,
  itemExceedsLimit,
  mergeOwnBatches,
  ownAmountsByResource,
  ownBatchesByResource,
} from '../relocationLimits';
import axios from 'axios';

/** @see useRelocationUpdateInput */
export interface CrewStockSource {
  /** Whose remainders the lines are picked from; `null` while the crew is not resolved yet. */
  storageId: number | null;
  /**
   * The receipt still names the crew it was created with, so editing it hands its own amounts back
   * before taking the new ones. Moving it to another crew gets nothing back from that one — the
   * backend draws the same line in {@code RelocationValidator.validateCrewSenderStock}.
   */
  keepsGiveback: boolean;
}

/**
 * `stock` turns the lines into a pick from a known stock, exactly as it does when a receipt from a
 * crew is created. Leave it out for a receipt from outside, where nothing is known about the
 * sender's stock.
 */
export function useRelocationUpdateInput(stock?: CrewStockSource) {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  const location = useLocation();
  const returnTo = useRelocationsReturnTo();
  const relocation = (location.state as { relocation?: RelocationResponse } | null)?.relocation;
  const { selectedStorageId } = useStorage();

  const isEquipment = relocation?.type === RelocationType.EQUIPMENT;
  const fromStock = stock !== undefined;
  const stockStorageId = stock?.storageId ?? null;
  const keepsGiveback = stock?.keepsGiveback ?? false;

  const [fromStorages, setFromStorages] = useState<StorageSimpleResponse[]>([]);
  const [resources, setResources] = useState<StorageItemResponse[]>([]);
  const [batches, setBatches] = useState<Record<string, StorageItemBatchResponse[]>>({});
  /** The remainders the lines are measured against are still on their way. */
  const [stockLoading, setStockLoading] = useState(fromStock);
  const [availableEquipment, setAvailableEquipment] = useState<EquipmentSimpleResponse[]>([]);
  const [equipmentIds, setEquipmentIds] = useState<number[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  const [formData, setFormData] = useState({
    description: '',
    fromStorageId: '',
    toStorageId: '',
    invoiceNumber: '',
    date: '',
    isPaidByCash: false,
    paidAmount: '',
  });

  const [invoiceFile, setInvoiceFileState] = useState<File | null>(null);
  const [hadInvoicePhoto, setHadInvoicePhoto] = useState(false);
  const [removeExistingFile, setRemoveExistingFile] = useState(false);

  const setInvoiceFile = (file: File | null) => {
    setInvoiceFileState(file);
    if (file) {
      setRemoveExistingFile(false);
    }
  };

  const onRemoveExisting = () => {
    setRemoveExistingFile(true);
    setInvoiceFileState(null);
  };

  const [items, setItems] = useState<RelocationItem[]>([
    { id: '', resourceId: '', amount: '', hasError: 'false', batches: [] },
  ]);

  useEffect(() => {
    if (!id || !selectedStorageId) return;
    if (!relocation) {
      setError('Не вдалося завантажити дані');
      setLoading(false);
      return;
    }

    (async () => {
      try {
        setLoading(true);
        // Same list the receipt was created from: only someone outside can be named here, and the
        // backend refuses anything else. Offering internal locations would promise what it rejects.
        const storagesData = await storagesApi.getNames(
          [],
          [LocationKind.LOCATION],
          true,
          StorageRelation.EXTERNAL,
          selectedStorageId,
          [LocationFeature.RELOCATIONS]
        );

        setFromStorages(storagesData);

        setFormData({
          description: relocation.description || '',
          fromStorageId: String(relocation.sender.id),
          toStorageId: String(relocation.recipient.id),
          invoiceNumber: relocation.invoiceNumber || '',
          date: relocation.date,
          isPaidByCash: relocation.isPaidByCash,
          paidAmount: relocation.isPaidByCash ? String(relocation.paidAmount ?? '') : '',
        });

        setHadInvoicePhoto(!!relocation.hasExternalInvoicePhoto);
        setRemoveExistingFile(false);

        if (isEquipment) {
          const currentEquipment = relocation.equipmentItems ?? [];
          setEquipmentIds(currentEquipment.map((e) => e.id));
          setAvailableEquipment(currentEquipment);
        } else if (!fromStock) {
          // Lines picked from a stock wait for it: laid out before the remainders are known, they
          // would be measured against nothing and shown as over the limit until it arrives.
          setItems(
            relocation.items.map((item) => ({
              id: String(item.resource.id),
              resourceId: String(item.resource.id),
              resource: item.resource,
              amount: String(item.amount),
              hasError: 'false',
              batchNumber: item.batches[0]?.batchNumber ?? undefined,
              batches: [],
              paidAmount:
                item.batches[0]?.paidAmount != null ? String(item.batches[0].paidAmount) : '',
              accResourceId: item.batches[0]?.accResourceId ?? '',
            }))
          );
        }

        setError(null);
      } catch {
        setError('Не вдалося завантажити дані');
      } finally {
        setLoading(false);
      }
    })();
  }, [id, selectedStorageId, relocation, isEquipment, fromStock]);

  // Only this receipt's own amounts come back, and only while it stays with the same crew.
  const ownAmounts = useMemo(
    () => (keepsGiveback ? ownAmountsByResource(relocation?.items ?? []) : {}),
    [relocation, keepsGiveback]
  );
  const ownBatches = useMemo(
    () => (keepsGiveback ? ownBatchesByResource(relocation?.items ?? []) : {}),
    [relocation, keepsGiveback]
  );

  const limits = useMemo(
    () => buildResourceLimits(resources, { extraByResourceId: ownAmounts }),
    [resources, ownAmounts]
  );

  const effectiveResources = useMemo(
    () =>
      resources.map((r) => {
        const extra = ownAmounts[String(r.resource.id)] || 0;
        return extra ? { ...r, amount: r.amount + extra } : r;
      }),
    [resources, ownAmounts]
  );

  const loadBatches = useCallback(
    async (resourceId: number, storageItemId: number) => {
      if (stockStorageId == null) return [];
      const data = await inventoryApi.getBatches(stockStorageId, storageItemId, true);
      const merged = mergeOwnBatches(data, ownBatches[String(resourceId)]);
      setBatches((prev) => ({ ...prev, [resourceId]: merged }));
      return merged;
    },
    [stockStorageId, ownBatches]
  );

  useEffect(() => {
    if (!fromStock || isEquipment || !relocation) {
      return;
    }
    if (stockStorageId == null) {
      setResources([]);
      setBatches({});
      setStockLoading(false);
      return;
    }
    let cancelled = false;
    setStockLoading(true);
    (async () => {
      try {
        let stockItems: StorageItemResponse[];
        try {
          stockItems = await storagesApi.getStorageItem(stockStorageId);
        } catch {
          if (!cancelled) {
            setResources([]);
            setError('Не вдалося завантажити залишки екіпажа');
          }
          return;
        }
        if (cancelled) return;
        setResources(stockItems);

        if (!keepsGiveback) {
          // Another crew, another stock: what was picked from the previous one no longer applies.
          setItems([{ id: '', resourceId: '', amount: '', hasError: 'false', batches: [] }]);
          setBatches({});
          return;
        }

        // Lines of the receipt being edited, with the batches it was written under.
        const hasBatchPicker = new Map<number, boolean>();
        await Promise.all(
          relocation.items.map(async (item) => {
            const stockItem = stockItems.find((r) => r.resource.id === item.resource.id);
            const loaded = stockItem
              ? await loadBatches(item.resource.id, Number(stockItem.id))
              : [];
            hasBatchPicker.set(item.resource.id, loaded.length > 0);
          })
        );
        if (cancelled) return;
        setItems(
          relocation.items.map((item) => ({
            id: String(item.resource.id),
            resourceId: String(item.resource.id),
            amount: String(item.amount),
            hasError: 'false',
            batches: hasBatchPicker.get(item.resource.id)
              ? (item.batches ?? []).map((b) => ({
                  batchUuid: b.batchUuid,
                  batchNumber: b.batchNumber,
                  amount: String(b.amount),
                  isProduced: b.isProduced,
                }))
              : [],
          }))
        );
      } finally {
        if (!cancelled) setStockLoading(false);
      }
    })();
    return () => {
      cancelled = true;
    };
  }, [fromStock, isEquipment, relocation, stockStorageId, keepsGiveback, loadBatches]);

  const itemsPaidTotal = useMemo(
    () => (isEquipment || fromStock ? null : getItemsPaidTotal(items)),
    [items, isEquipment, fromStock]
  );

  const submit = async () => {
    if (!selectedStorageId) return;
    if (!formData.fromStorageId) {
      setError('Виберіть склад-джерело');
      return;
    }
    if (!formData.toStorageId) {
      setError('Виберіть, кому відправляєте');
      return;
    }

    try {
      setSubmitting(true);

      if (isEquipment) {
        if (equipmentIds.length === 0) {
          setError('Додайте хоча б одну одиницю майна');
          setSubmitting(false);
          return;
        }
        if (formData.isPaidByCash && !(Number(formData.paidAmount) > 0)) {
          setError('Вкажіть суму оплати готівкою');
          setSubmitting(false);
          return;
        }
        await relocationsApi.updateEquipmentReceive(
          Number(id),
          selectedStorageId,
          {
            fromStorageId: Number(formData.fromStorageId),
            equipmentIds,
            date: formData.date,
            description: formData.description || undefined,
            invoiceNumber: formData.invoiceNumber || undefined,
            isPaidByCash: formData.isPaidByCash,
            paidAmount: Number(formData.paidAmount) || 0,
            removeInvoiceFile: removeExistingFile && !invoiceFile,
          },
          invoiceFile
        );
      } else {
        const clearedItems = items.filter(
          (i) => i.resourceId && i.amount && !isNaN(Number(i.amount)) && Number(i.amount) > 0
        );
        if (clearedItems.length === 0) {
          setError('Додайте хоча б один ресурс для переміщення');
          setSubmitting(false);
          return;
        }

        const paidAmount = itemsPaidTotal ?? (Number(formData.paidAmount) || 0);
        if (formData.isPaidByCash && (!paidAmount || paidAmount <= 0)) {
          setError('Вкажіть суму оплати готівкою');
          setSubmitting(false);
          return;
        }

        const requestData = {
          description: formData.description,
          senderId: Number(formData.fromStorageId),
          recipientId: Number(formData.toStorageId),
          invoiceNumber: formData.invoiceNumber,
          date: formData.date,
          isPaidByCash: formData.isPaidByCash,
          paidAmount,
          removeInvoiceFile: removeExistingFile && !invoiceFile,
          items: clearedItems.map((i) => ({
            resourceId: Number(i.resourceId),
            amount: Number(i.amount),
            // Goods from a crew travel with the batches they are held in, as they do when the
            // receipt is created; an empty list lets the backend take them FIFO. From outside, a line
            // already saved keeps its batch and a new line gets a new one from the backend.
            batches: fromStock
              ? i.batches.map((b) => ({
                  batchUuid: b.batchUuid,
                  batchNumber: b.batchNumber,
                  amount: b.amount,
                  isProduced: b.isProduced,
                }))
              : [
                  {
                    batchNumber: i.batchNumber ?? undefined,
                    amount: i.amount,
                    isProduced: false,
                    paidAmount: paidAmountOrNull(i.paidAmount),
                    accResourceId: i.accResourceId || null,
                  },
                ],
          })),
        };

        await relocationsApi.updateReceive(Number(id), selectedStorageId, requestData, invoiceFile);
      }

      globalThis.dispatchEvent(new CustomEvent('relocation-updated'));
      navigate(returnTo());
    } catch (e) {
      let message = '';
      if (axios.isAxiosError(e) && (e?.response?.status === 400 || e?.response?.status === 409)) {
        message = ': ' + e.response?.data?.errors[0]?.messages[0];
      }
      setError('Не вдалося оновити переміщення' + message);
      setSubmitting(false);
    }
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
      const item = { ...copy[index] };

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

  /** The same line editing the crew receipt is created with: picked from the stock, and capped by it. */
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
      const availableResource = effectiveResources.find(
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

  const isItemsInvalid = isEquipment
    ? equipmentIds.length === 0
    : items.some((i) => i.hasError === 'true') ||
      (!fromStock && (hasDuplicateAccounting(items) || hasInvalidPaidAmount(items))) ||
      (fromStock
        ? items.filter((i) => i.resourceId && Number(i.amount) > 0).length === 0
        : items.length === 0);

  return {
    isEquipment,
    fromStorages,
    resources: effectiveResources,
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
    hadInvoicePhoto,
    removeExistingFile,
    onRemoveExisting,
    submit,
    availableEquipment,
    equipmentIds,
    setEquipmentIds,
    isItemsInvalid,
  };
}
