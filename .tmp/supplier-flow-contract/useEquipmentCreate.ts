import { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import { useNavigate, useSearchParams } from 'react-router';
import { toast } from 'sonner';
import { equipmentCategoriesApi, storagesApi } from '@/services/api';
import {
  type EquipmentCategoryResponse,
  type EquipmentProvider,
  PROVIDER_REQUIRED,
  type EquipmentSuggestionResponse,
  LocationFeature,
  type SimpleResponse,
  StorageRelation,
  type StorageSimpleResponse,
} from '@/types/api';
import { useStorage } from '@/contexts/StorageContext';
import { useFeatureFlag } from '@/contexts/AppConfigContext';
import { usePermissions } from '@/contexts/PermissionsContext';
import { useCanReconcile } from '@/pages/supplier-invoices/useInvoicePermissions';
import { ENTITIES, FEATURE_FLAGS, OPTIONS } from '@/constants/constants';
import { getApiErrorMessage, getApiErrorMessages, getApiFieldErrors } from '@/utils/apiError';
import { getTodayStr } from '@/utils/dateTimeUtil';
import { inventoryApi } from '@/api/inventory';
import { equipmentReceiptApi, type EquipmentReceiptRequest } from '@/api/equipmentReceipt';
import {
  supplierInvoicesApi,
  type SupplierInvoiceLine,
  type SupplierInvoiceResponse,
} from '@/api/supplierInvoices';
import { type InvoiceParsedLine, relocationInvoiceImportApi } from '@/api/relocationInvoiceImport';
import {
  invoiceLineOf,
  invoiceRowsProblem,
  isEquipmentRow,
  isInvoiceRow,
  unitCount,
  unitNumbers,
} from '@/pages/supplier-invoices/parsedLines';
import { useHistoryBack } from './useHistoryBack';
import { useKitSpecPermissions } from '@/pages/equipment-kit-specification/useKitSpecPermissions';
import { useKitTemplates } from '../receipt/useKitTemplates';
import {
  EMPTY_KIT_CARD,
  type KitCardState,
  buildKitReceiptCard,
  cloneKitCard,
  detachTemplate,
  isReceived,
  refreshTemplate,
  kitCardProblem,
  repeatedValues,
  shapeOf,
  withTemplate,
  withoutTemplate,
} from '../receipt/kitReceiptState';
import type { KitSpecification } from '@/api/equipmentKitSpecification';

export interface EquipmentItemState {
  id: string;
  name: string;
  inventoryNumber: string;
  serialNumber: string;
  noSerialNumber: boolean;
  count: string;
  categoryId: string;
  description: string;
  parameters: Record<string, string>;
  // Of a kit card: the same for all its kits and parts.
  provider: EquipmentProvider | null;
  imageFile: File | null;
  assigneeId: number | null;
  // The card's equipment belongs to the location, if that location is a service.
  toService: boolean;
  // The card receives kits: the fields of a single unit are then not used.
  isKit: boolean;
  kit: KitCardState;
  // The kit name that turned the card into a kit by itself.
  switchedByName?: string;
  accountingName: string;
  invoiceLineId: number | null;
  invoiceLineIndex: number | null;
  importNote: string;
}

export type ReceiptDocument =
  | { kind: 'import'; fileName: string; lines: InvoiceParsedLine[] }
  | { kind: 'invoice'; invoice: SupplierInvoiceResponse };

export interface ImportNotice {
  text: string;
  warn: boolean;
}

export interface EquipmentCommonState {
  senderStorageId: string;
  invoiceNumber: string;
  receiptNote: string;
  isPaidByCash: boolean;
  paidAmount: string;
  invoiceFile: File | null;
  documentDate: string;
  serviceId: string;
}

function createEmptyItem(): EquipmentItemState {
  return {
    id: crypto.randomUUID(),
    name: '',
    inventoryNumber: '',
    serialNumber: '',
    noSerialNumber: false,
    count: '1',
    categoryId: '',
    description: '',
    parameters: {},
    provider: null,
    imageFile: null,
    assigneeId: null,
    toService: true,
    isKit: false,
    kit: EMPTY_KIT_CARD,
    accountingName: '',
    invoiceLineId: null,
    invoiceLineIndex: null,
    importNote: '',
  };
}

const MAX_IMPORT_UNITS = 500;

function emptyParameters(categoryId: string, categories: EquipmentCategoryResponse[]) {
  const params: Record<string, string> = {};
  categories
    .find((c) => String(c.id) === categoryId)
    ?.parameters.forEach((p) => {
      params[p.name] = '';
    });
  return params;
}

interface LineCards {
  name: string;
  count: number;
  units: { serialNumber: string; inventoryNumber: string }[];
  noSerial: boolean;
  categoryId: string;
  importNote: string;
  accountingName: string;
  kit: boolean;
  template: KitSpecification | null;
  invoiceLineId: number | null;
  invoiceLineIndex: number | null;
}

function cardsOf(line: LineCards, categories: EquipmentCategoryResponse[]): EquipmentItemState[] {
  const base = {
    ...createEmptyItem(),
    accountingName: line.accountingName,
    invoiceLineId: line.invoiceLineId,
    invoiceLineIndex: line.invoiceLineIndex,
    importNote: line.importNote,
  };
  if (line.kit) {
    const card = line.template
      ? withTemplate(line.template, line.count, categories)
      : withoutTemplate(line.count);
    return [
      {
        ...base,
        isKit: true,
        name: line.template?.name ?? line.name,
        kit: {
          ...card,
          kits: card.kits.map((kit, index) => ({
            ...kit,
            serialNumber: line.units[index]?.serialNumber ?? '',
            inventoryNumber: line.units[index]?.inventoryNumber ?? '',
          })),
        },
      },
    ];
  }
  const unit = {
    ...base,
    name: line.name,
    categoryId: line.categoryId,
    parameters: emptyParameters(line.categoryId, categories),
  };
  if (line.noSerial && line.units.length === 0) {
    return [{ ...unit, noSerialNumber: true, count: String(line.count) }];
  }
  return Array.from({ length: line.count }, (_, index) => {
    const serialNumber = line.units[index]?.serialNumber ?? '';
    return {
      ...unit,
      id: crypto.randomUUID(),
      serialNumber,
      inventoryNumber: line.units[index]?.inventoryNumber ?? '',
      noSerialNumber: line.noSerial && !serialNumber,
    };
  });
}

function invoiceLineCards(
  line: SupplierInvoiceLine,
  templates: KitSpecification[],
  categories: EquipmentCategoryResponse[]
): EquipmentItemState[] {
  const outstanding = Math.floor(line.amount - line.matched);
  if (outstanding < 1) return [];
  if (line.kind !== 'EQUIPMENT' && !(line.kind === 'UNKNOWN' && line.units.length > 0)) return [];
  const template =
    line.equipmentModelId != null
      ? (templates.find((t) => t.equipmentModelId === line.equipmentModelId) ?? null)
      : null;
  return cardsOf(
    {
      name: line.itemName,
      count: outstanding,
      units: line.units
        .filter((unit) => unit.matchedEquipmentId == null)
        .slice(0, outstanding)
        .map((unit) => ({
          serialNumber: unit.serialNumber ?? '',
          inventoryNumber: unit.inventoryNumber ?? '',
        })),
      noSerial: false,
      categoryId: '',
      importNote: '',
      accountingName: line.accResourceId ?? '',
      kit: template != null,
      template,
      invoiceLineId: line.id,
      invoiceLineIndex: null,
    },
    categories
  );
}

const isBlank = (item: EquipmentItemState) =>
  !item.isKit && !item.name.trim() && !item.serialNumber.trim() && !item.inventoryNumber.trim();

/** What is missing in a card; null when it can be sent. */
export function itemProblem(item: EquipmentItemState): string | null {
  const providerProblem = item.provider ? null : PROVIDER_REQUIRED;
  if (item.isKit) return kitCardProblem(item.name, item.kit) ?? providerProblem;
  if (!item.name.trim()) return 'Вкажіть назву';
  if (providerProblem) return providerProblem;
  if (!item.noSerialNumber && !item.serialNumber.trim()) {
    return 'Вкажіть серійний номер або позначте «Без серійного номера»';
  }
  if (item.noSerialNumber && !(Number.isInteger(Number(item.count)) && Number(item.count) >= 1)) {
    return 'Кількість має бути не менше 1';
  }
  if (!item.categoryId) return 'Оберіть категорію';
  return null;
}

/** Every serial number and inventory number the form holds, to find the ones that repeat. */
function numbersOf(items: EquipmentItemState[]) {
  const serials: string[] = [];
  const inventory: string[] = [];
  items.forEach((item) => {
    if (!item.isKit) {
      if (!item.noSerialNumber) serials.push(item.serialNumber);
      inventory.push(item.inventoryNumber);
      return;
    }
    item.kit.kits.forEach((kit) => {
      serials.push(kit.serialNumber);
      inventory.push(kit.inventoryNumber);
      kit.parts.forEach((part) => {
        if (!isReceived(item.kit.mode, part)) return;
        serials.push(...part.serialNumbers);
        inventory.push(...part.inventoryNumbers);
      });
    });
  });
  return { serials, inventory };
}

const EMPTY_COMMON: EquipmentCommonState = {
  senderStorageId: '',
  invoiceNumber: '',
  receiptNote: '',
  isPaidByCash: false,
  paidAmount: '',
  invoiceFile: null,
  documentDate: '',
  serviceId: '',
};

/** Splits the errors of a delivery by card: `kits[1].name` is `name` of the second kit card sent. */
function byCard(fields: Record<string, string>, sent: EquipmentItemState[]) {
  const singles = sent.filter((item) => !item.isKit);
  const kitCards = sent.filter((item) => item.isKit);
  const result: Record<string, Record<string, string>> = {};
  Object.entries(fields).forEach(([path, message]) => {
    const match = /^(items|kits)\[(\d+)\]\.(.+)$/.exec(path);
    if (!match) return;
    const card = (match[1] === 'kits' ? kitCards : singles)[Number(match[2])];
    if (card) result[card.id] = { ...result[card.id], [match[3]]: message };
  });
  return result;
}

export function useEquipmentCreate() {
  const navigate = useNavigate();
  const { goBack } = useHistoryBack();
  const { selectedStorageId, storages } = useStorage();
  const isService = !!storages
    .find((s) => s.id === selectedStorageId)
    ?.features.includes(LocationFeature.SERVICE);
  const { hasPermission } = usePermissions();
  const reconciles = useCanReconcile();
  const canReconcile = !!selectedStorageId && reconciles(selectedStorageId);
  const canImport =
    !!selectedStorageId &&
    hasPermission(ENTITIES.RELOCATION, String(selectedStorageId), OPTIONS.CREATE);
  const [searchParams] = useSearchParams();
  const invoiceParam = searchParams.get('invoice');
  const invoiceId = invoiceParam && /^\d+$/.test(invoiceParam) ? Number(invoiceParam) : null;
  const kitsEnabled = useFeatureFlag(FEATURE_FLAGS.EQUIPMENT_KITS);
  const { canCreate, canUpdate } = useKitSpecPermissions();
  const canChangeTemplates = canCreate && canUpdate;
  const { templates, loading: templatesLoading, reload: reloadTemplates } = useKitTemplates();
  const [receiptDocument, setReceiptDocument] = useState<ReceiptDocument | null>(null);
  const [importNotice, setImportNotice] = useState<ImportNotice | null>(null);
  const [importing, setImporting] = useState(false);
  const [services, setServices] = useState<SimpleResponse[]>([]);
  const loadedInvoice = useRef<number | null>(null);
  // Server errors by card id, then by path in the card: they stay with their card when cards move.
  const [fieldErrors, setFieldErrors] = useState<Record<string, Record<string, string>>>({});
  const [taken, setTaken] = useState<Set<string>>(new Set());
  const checked = useRef<Set<string>>(new Set());

  const [categories, setCategories] = useState<EquipmentCategoryResponse[]>([]);
  const [senderStorages, setSenderStorages] = useState<StorageSimpleResponse[]>([]);
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [inventoryEnabled, setInventoryEnabled] = useState(false);
  const [supplierChosen, setWithSupplier] = useState(true);
  const [common, setCommon] = useState<EquipmentCommonState>(EMPTY_COMMON);

  const initialItem = createEmptyItem();
  const [items, setItems] = useState<EquipmentItemState[]>([initialItem]);
  const [expandedIds, setExpandedIds] = useState<string[]>([initialItem.id]);
  const [scrollToId, setScrollToId] = useState<string | null>(null);

  useEffect(() => {
    let cancelled = false;
    (async () => {
      try {
        const [cats, senders] = await Promise.all([
          equipmentCategoriesApi.getAll(),
          storagesApi.getNames([], [], true, StorageRelation.EXTERNAL),
        ]);
        if (!cancelled) {
          setCategories(cats);
          setSenderStorages(senders);
        }
      } catch {
        if (!cancelled) setError('Не вдалося завантажити дані');
      } finally {
        if (!cancelled) setLoading(false);
      }
    })();
    return () => {
      cancelled = true;
    };
  }, []);

  useEffect(() => {
    if (!selectedStorageId) {
      setInventoryEnabled(false);
      setWithSupplier(true);
      return;
    }
    let cancelled = false;
    inventoryApi
      .getEquipmentStatus(selectedStorageId)
      .then((status) => {
        if (!cancelled) {
          setInventoryEnabled(status.open);
          setWithSupplier(!status.open);
        }
      })
      .catch(() => {
        if (!cancelled) {
          setInventoryEnabled(false);
          setWithSupplier(true);
        }
      });
    return () => {
      cancelled = true;
    };
  }, [selectedStorageId]);

  // The location is shared by the whole delivery: the choice made for the previous one does not hold.
  useEffect(() => {
    setItems((prev) => prev.map((item) => ({ ...item, toService: true })));
  }, [selectedStorageId]);

  const withSupplier = supplierChosen || receiptDocument != null;
  const linking = canReconcile && receiptDocument != null;

  useEffect(() => {
    if (!canReconcile) return;
    let cancelled = false;
    supplierInvoicesApi
      .services()
      .then((list) => {
        if (cancelled) return;
        setServices(list);
        if (list.length > 0) {
          setCommon((prev) => (prev.serviceId ? prev : { ...prev, serviceId: String(list[0].id) }));
        }
      })
      .catch(() => !cancelled && setServices([]));
    return () => {
      cancelled = true;
    };
  }, [canReconcile]);

  useEffect(() => {
    if (invoiceId == null || loading || templatesLoading || loadedInvoice.current === invoiceId) {
      return;
    }
    let cancelled = false;
    supplierInvoicesApi
      .get(invoiceId)
      .then((invoice) => {
        if (cancelled) return;
        loadedInvoice.current = invoiceId;
        if (invoice.status !== 'DRAFT' && invoice.status !== 'ENTERED') {
          setImportNotice({
            text: `Накладна ${invoice.number} не відкрита: майно не буде зіставлено з нею.`,
            warn: true,
          });
          return;
        }
        const added = invoice.lines.flatMap((line) =>
          invoiceLineCards(line, templates, categories)
        );
        if (added.length > 0) {
          setItems(added);
          setExpandedIds(added.map((item) => item.id));
        }
        setReceiptDocument({ kind: 'invoice', invoice });
        setCommon((prev) => ({
          ...prev,
          senderStorageId: String(invoice.supplier.id),
          invoiceNumber: invoice.number,
          documentDate: invoice.documentDate,
        }));
        setImportNotice(
          added.length > 0
            ? {
                text: `Дані з накладної ${invoice.number}. Перевірте фактично отримане майно.`,
                warn: false,
              }
            : {
                text: 'У цій накладній немає майна, яке ще потребує зіставлення.',
                warn: true,
              }
        );
      })
      .catch((e) => {
        if (!cancelled) setError(getApiErrorMessage(e, 'Не вдалося завантажити накладну'));
      });
    return () => {
      cancelled = true;
    };
  }, [invoiceId, loading, templatesLoading, templates, categories]);

  const importExcel = useCallback(
    async (file: File) => {
      setImporting(true);
      setImportNotice(null);
      try {
        if (!selectedStorageId) return;
        const parsed = await relocationInvoiceImportApi.parse(selectedStorageId, file);
        const documentLines = parsed.lines.filter(isInvoiceRow);
        const problem = invoiceRowsProblem(documentLines);
        if (problem) {
          setImportNotice({ text: `${problem} Виправте Excel і завантажте знову.`, warn: true });
          return;
        }
        const lines = documentLines
          .map((line, index) => ({ line, index }))
          .filter(({ line }) => isEquipmentRow(line));
        if (lines.length === 0) {
          setImportNotice({ text: 'У файлі немає позицій майна.', warn: true });
          return;
        }
        const total = lines.reduce((sum, { line }) => sum + unitCount(line), 0);
        if (total > MAX_IMPORT_UNITS) {
          setImportNotice({
            text: `Для імпорту понад ${MAX_IMPORT_UNITS} одиниць розділіть Excel на кілька файлів.`,
            warn: true,
          });
          return;
        }
        const added = lines.flatMap(({ line, index }) => {
          const template =
            line.kit && line.equipmentModelId != null
              ? (templates.find((t) => t.equipmentModelId === line.equipmentModelId) ?? null)
              : null;
          const categoryId =
            line.categoryId != null && categories.some((c) => c.id === line.categoryId)
              ? String(line.categoryId)
              : '';
          const notes = [
            line.equipmentModelId == null && line.rawName ? `Назва у файлі: ${line.rawName}.` : '',
            !line.kit && !categoryId && line.category ? `Категорія у файлі: ${line.category}.` : '',
          ];
          return cardsOf(
            {
              name: line.equipmentModelName ?? line.rawName ?? '',
              count: unitCount(line),
              units: unitNumbers(line.serialNumbers, line.inventoryNumbers).map((unit) => ({
                serialNumber: unit.serialNumber ?? '',
                inventoryNumber: unit.inventoryNumber ?? '',
              })),
              noSerial: line.noSerial,
              categoryId,
              importNote: notes.filter(Boolean).join(' '),
              accountingName: line.accountingName ?? '',
              kit: line.kit,
              template,
              invoiceLineId: null,
              invoiceLineIndex: index,
            },
            categories
          );
        });
        const kept = items.filter(
          (item) => item.invoiceLineId == null && item.invoiceLineIndex == null && !isBlank(item)
        );
        setItems([...kept, ...added]);
        setExpandedIds((prev) => [
          ...prev.filter((id) => kept.some((i) => i.id === id)),
          ...added.map((i) => i.id),
        ]);
        setFieldErrors({});
        setReceiptDocument({ kind: 'import', fileName: file.name, lines: documentLines });
        const supplier =
          parsed.supplierId != null && senderStorages.some((s) => s.id === parsed.supplierId)
            ? String(parsed.supplierId)
            : null;
        setCommon((prev) => ({
          ...prev,
          senderStorageId: supplier ?? prev.senderStorageId,
          invoiceNumber: parsed.number ?? prev.invoiceNumber,
          documentDate: parsed.date ?? getTodayStr(),
        }));
        const unidentified = lines
          .filter(({ line }) => line.equipmentModelId == null)
          .reduce((sum, { line }) => sum + unitCount(line), 0);
        const resources = documentLines.length - lines.length;
        setImportNotice({
          text: [
            `Додано одиниць майна: ${total}.`,
            unidentified > 0
              ? `Оберіть назву з каталогу для позицій із файлу: ${unidentified}.`
              : '',
            resources > 0 ? `Рядків ресурсів у накладній: ${resources}.` : '',
            'Перевірте серійні номери та склад комплектів.',
          ]
            .filter(Boolean)
            .join(' '),
          warn: false,
        });
      } catch (e) {
        setImportNotice({ text: getApiErrorMessage(e, 'Не вдалося обробити файл'), warn: true });
      } finally {
        setImporting(false);
      }
    },
    [selectedStorageId, items, templates, categories, senderStorages]
  );

  const updateCommon = useCallback(
    <K extends keyof EquipmentCommonState>(field: K, value: EquipmentCommonState[K]) => {
      setCommon((prev) => ({ ...prev, [field]: value }));
    },
    []
  );

  const addItem = useCallback(() => {
    const newItem = createEmptyItem();
    setItems((prev) => [...prev, newItem]);
    setExpandedIds((prev) => [...prev, newItem.id]);
  }, []);

  const cloneItem = useCallback((id: string) => {
    const cloneId = crypto.randomUUID();
    setItems((prev) => {
      const index = prev.findIndex((i) => i.id === id);
      if (index === -1) return prev;
      const source = prev[index];
      const clone: EquipmentItemState = {
        ...source,
        id: cloneId,
        inventoryNumber: '',
        serialNumber: '',
        noSerialNumber: false,
        count: '1',
        assigneeId: null,
        parameters: { ...source.parameters },
        kit: cloneKitCard(source.kit),
        invoiceLineId: null,
        invoiceLineIndex: null,
        importNote: '',
      };
      return [...prev.slice(0, index + 1), clone, ...prev.slice(index + 1)];
    });
    setExpandedIds((prev) => [...prev, cloneId]);
    setScrollToId(cloneId);
  }, []);

  const clearScrollTarget = useCallback(() => setScrollToId(null), []);

  const clearErrorsOf = useCallback((id: string) => {
    setFieldErrors((prev) => {
      if (!(id in prev)) return prev;
      const next = { ...prev };
      delete next[id];
      return next;
    });
  }, []);

  const removeItem = useCallback(
    (id: string) => {
      clearErrorsOf(id);
      setItems((prev) => {
        if (prev.length === 1) return [{ ...createEmptyItem(), id }];
        return prev.filter((i) => i.id !== id);
      });
      setExpandedIds((prev) => prev.filter((i) => i !== id));
    },
    [clearErrorsOf]
  );

  const receivedBack = useCallback(
    (id: string) => {
      if (items.length === 1) {
        goBack();
        return;
      }
      removeItem(id);
    },
    [items.length, goBack, removeItem]
  );

  const toggleExpand = useCallback((id: string) => {
    setExpandedIds((prev) => (prev.includes(id) ? prev.filter((i) => i !== id) : [...prev, id]));
  }, []);

  const updateItem = useCallback(
    (id: string, updates: Partial<EquipmentItemState>) => {
      if (updates.isKit !== undefined) clearErrorsOf(id);
      setItems((prev) => prev.map((item) => (item.id === id ? { ...item, ...updates } : item)));
    },
    [clearErrorsOf]
  );

  const applySuggestion = useCallback(
    (
      id: string,
      suggestion: EquipmentSuggestionResponse,
      allCategories: EquipmentCategoryResponse[]
    ) => {
      if (!suggestion.category) return;
      const categoryId = String(suggestion.category.id);
      const cat = allCategories.find((c) => String(c.id) === categoryId);
      const params: Record<string, string> = {};
      cat?.parameters.forEach((p) => {
        params[p.name] = suggestion.parameters[p.name] ?? '';
      });
      updateItem(id, { name: suggestion.name, categoryId, parameters: params });
    },
    [updateItem]
  );

  const setKit = useCallback(
    (id: string, kit: KitCardState) => {
      // Errors point at kits and rows by position: they no longer fit once those change.
      const current = items.find((item) => item.id === id);
      if (current && shapeOf(current.kit) !== shapeOf(kit)) clearErrorsOf(id);
      updateItem(id, { kit });
    },
    [items, updateItem, clearErrorsOf]
  );

  const setIsKit = useCallback(
    (id: string, isKit: boolean) => {
      clearErrorsOf(id);
      setItems((prev) =>
        prev.map((item) => {
          if (item.id !== id) return item;
          if (isKit) {
            return { ...item, isKit, serialNumber: '', noSerialNumber: false, count: '1' };
          }
          // A unit cannot keep the name of a kit: the card would switch back to a kit at once.
          return item.kit.mode === 'template' || item.name === item.switchedByName
            ? { ...item, isKit, name: '', kit: EMPTY_KIT_CARD, switchedByName: undefined }
            : { ...item, isKit };
        })
      );
    },
    [clearErrorsOf]
  );

  /** A single unit named like a kit becomes a kit: of the template with that name, if there is one. */
  const convertToKit = useCallback(
    (id: string, template: KitSpecification | null, name: string) =>
      updateItem(id, {
        isKit: true,
        name,
        switchedByName: name,
        serialNumber: '',
        noSerialNumber: false,
        count: '1',
        kit: template ? withTemplate(template, 1, categories) : withoutTemplate(1),
      }),
    [updateItem, categories]
  );

  /** An edited or archived template reaches every card that uses it, not only the one it was edited on. */
  const templateChanged = useCallback(
    (templateId: number, saved: KitSpecification | null) => {
      const uses = (item: EquipmentItemState) => item.kit.template?.id === templateId;
      items.filter(uses).forEach((item) => clearErrorsOf(item.id));
      setItems((prev) =>
        prev.map((item) => {
          if (!uses(item)) return item;
          if (!saved) return { ...item, kit: detachTemplate(item.kit) };
          return {
            ...item,
            name: item.isKit ? saved.name : item.name,
            kit: refreshTemplate(item.kit, saved, categories),
          };
        })
      );
    },
    [items, categories, clearErrorsOf]
  );

  const checkInventory = useCallback((values: string[]) => {
    const fresh = values.map((v) => v.trim()).filter((v) => v && !checked.current.has(v));
    if (fresh.length === 0) return;
    fresh.forEach((v) => checked.current.add(v));
    equipmentReceiptApi
      .takenInventoryNumbers(fresh)
      .then((found) => {
        if (found.length > 0) setTaken((prev) => new Set([...prev, ...found]));
      })
      .catch(() => fresh.forEach((v) => checked.current.delete(v)));
  }, []);

  const repeated = useMemo(() => {
    const { serials, inventory } = numbersOf(items);
    return { serials: repeatedValues(serials), inventory: repeatedValues(inventory) };
  }, [items]);

  /** The server errors of one card by path relative to it: `name`, `kits[0].parts[1].serialNumbers[0]`. */
  const errorsOf = useCallback(
    (itemId: string): Record<string, string> => fieldErrors[itemId] ?? {},
    [fieldErrors]
  );

  const setItemCategory = useCallback(
    (id: string, categoryId: string, allCategories: EquipmentCategoryResponse[]) => {
      const cat = allCategories.find((c) => String(c.id) === categoryId);
      const params: Record<string, string> = {};
      cat?.parameters.forEach((p) => {
        params[p.name] = '';
      });
      updateItem(id, { categoryId, parameters: params });
    },
    [updateItem]
  );

  /** Everything that blocks saving; the save button shows it and stays disabled until it is empty. */
  const saveProblems = useMemo(() => {
    const problems: string[] = [];
    if (!selectedStorageId) problems.push('Оберіть локацію');
    if (withSupplier && !common.senderStorageId) problems.push('Оберіть постачальника (звідки)');
    if (linking && receiptDocument?.kind === 'import') {
      if (!common.invoiceNumber.trim()) problems.push('Вкажіть № накладної');
      if (!common.documentDate) problems.push('Вкажіть дату накладної');
      if (!common.serviceId) problems.push('Оберіть службу');
    }
    if (
      withSupplier &&
      common.isPaidByCash &&
      (!common.paidAmount || Number(common.paidAmount) <= 0)
    ) {
      problems.push('Вкажіть сплачену суму');
    }
    items.forEach((item, index) => {
      const problem = itemProblem(item);
      if (problem) problems.push(`Позиція ${index + 1}: ${problem}`);
    });
    if (repeated.serials.size > 0) {
      problems.push(`Серійні номери повторюються: ${[...repeated.serials].join(', ')}`);
    }
    if (repeated.inventory.size > 0) {
      problems.push(`Інвентарні номери повторюються: ${[...repeated.inventory].join(', ')}`);
    }
    const used = numbersOf(items)
      .inventory.map((v) => v.trim())
      .filter((v) => v && taken.has(v));
    if (used.length > 0) problems.push(`Номер уже є в реєстрі: ${[...new Set(used)].join(', ')}`);
    return problems;
  }, [selectedStorageId, withSupplier, linking, receiptDocument, common, items, repeated, taken]);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setError(null);
    setFieldErrors({});

    if (!selectedStorageId || saveProblems.length > 0) {
      setError(saveProblems[0] ?? 'Оберіть локацію');
      return;
    }

    setSubmitting(true);
    try {
      const singles = items.filter((item) => !item.isKit);
      const kitCards = items.filter((item) => item.isKit);
      const lineOf = (item: EquipmentItemState) =>
        linking
          ? { invoiceLineId: item.invoiceLineId, invoiceLineIndex: item.invoiceLineIndex }
          : {};
      let supplierInvoice: EquipmentReceiptRequest['supplierInvoice'];
      if (linking && receiptDocument.kind === 'invoice') {
        supplierInvoice = { invoiceId: receiptDocument.invoice.id };
      } else if (linking && receiptDocument.kind === 'import') {
        supplierInvoice = {
          number: common.invoiceNumber.trim(),
          documentDate: common.documentDate,
          serviceIds: [Number(common.serviceId)],
          lines: receiptDocument.lines.map((line) => invoiceLineOf(line)),
        };
      }
      const result = await equipmentReceiptApi.receive(
        {
          storageId: selectedStorageId,
          ...(withSupplier
            ? {
                senderStorageId: Number(common.senderStorageId),
                invoiceNumber: common.invoiceNumber.trim() || undefined,
                description: common.receiptNote.trim() || undefined,
                isPaidByCash: common.isPaidByCash || undefined,
                paidAmount:
                  common.isPaidByCash && common.paidAmount ? Number(common.paidAmount) : undefined,
              }
            : {}),
          items: singles.map((item) => ({
            name: item.name.trim(),
            inventoryNumber: item.inventoryNumber.trim(),
            serialNumber: item.noSerialNumber ? '' : item.serialNumber.trim(),
            description: item.description || undefined,
            categoryId: Number(item.categoryId),
            count: item.noSerialNumber ? Number(item.count) : 1,
            parameters: item.parameters,
            // itemProblem blocks saving without it.
            provider: item.provider!,
            ...(item.assigneeId != null ? { assigneeId: item.assigneeId } : {}),
            ...(isService && item.toService ? { serviceId: selectedStorageId } : {}),
            accResourceId: item.accountingName.trim() || null,
            ...lineOf(item),
          })),
          kits: kitCards.map((item) =>
            buildKitReceiptCard({
              name: item.name,
              description: item.description,
              assigneeId: item.assigneeId,
              provider: item.provider!,
              serviceId: isService && item.toService ? selectedStorageId : null,
              kit: item.kit,
              accResourceId: item.accountingName.trim() || null,
              ...lineOf(item),
            })
          ),
          supplierInvoice,
        },
        withSupplier ? common.invoiceFile : null,
        singles.map((item) => item.imageFile),
        kitCards.map((item) => item.imageFile)
      );
      const savedInvoiceId = result.supplierInvoiceId;
      if (savedInvoiceId != null) {
        toast.success('Майно збережено й зіставлено з накладною', {
          action: {
            label: 'Відкрити накладну',
            onClick: () => navigate(`/supplier-invoices/${savedInvoiceId}`),
          },
        });
      }
      goBack();
    } catch (e) {
      const fields = getApiFieldErrors(e);
      if (fields) setFieldErrors(byCard(fields, items));
      const messages = getApiErrorMessages(e);
      setError(
        messages
          ? `${messages[0]}${messages.length > 1 ? ` (і ще ${messages.length - 1})` : ''}`
          : getApiErrorMessage(e, 'Не вдалося зберегти майно')
      );
    } finally {
      setSubmitting(false);
    }
  };

  return {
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
    kitsEnabled,
    canChangeTemplates,
    templates,
    repeated,
    taken,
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
    setKit,
    setIsKit,
    convertToKit,
    templateChanged,
    checkInventory,
    reloadTemplates,
    errorsOf,
    handleSubmit,
    saveProblems,
    canReconcile,
    receiptDocument,
    importNotice,
    importing,
    canImport,
    services,
    importExcel,
  };
}
