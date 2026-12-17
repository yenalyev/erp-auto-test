import type { InvoiceParsedLine } from '@/api/relocationInvoiceImport';
import type {
  SupplierInvoiceLine,
  SupplierInvoiceLineKind,
  SupplierInvoiceLineRequest,
  SupplierInvoiceUnitNumbers,
} from '@/api/supplierInvoices';
import type { SimpleResponse } from '@/types/api';
import { invoiceLineOf, numberKey } from './parsedLines';

export interface LineDraft {
  key: string;
  id: number | null;
  kind: SupplierInvoiceLineKind;
  item: SimpleResponse | null;
  accResourceId: string;
  accResourceName: string;
  documentName: string;
  serials: string;
  units: SupplierInvoiceUnitNumbers[];
  amount: string;
  unitPrice: string;
  matched: number;
}

let keySeq = 0;
const nextKey = () => `line-${++keySeq}`;

export const emptyLine = (): LineDraft => ({
  key: nextKey(),
  id: null,
  kind: 'RESOURCE',
  item: null,
  accResourceId: '',
  accResourceName: '',
  documentName: '',
  serials: '',
  units: [],
  amount: '1',
  unitPrice: '',
  matched: 0,
});

export const toNumber = (value: string) => Number(value.replace(',', '.'));

const splitSerials = (value: string) =>
  value
    .split(/[;,\n]/)
    .map((serial) => serial.trim())
    .filter(Boolean);

const serialsText = (units: SupplierInvoiceUnitNumbers[]) =>
  units
    .map((unit) => unit.serialNumber)
    .filter(Boolean)
    .join('; ');

export function lineFromInvoice(line: SupplierInvoiceLine): LineDraft {
  return {
    key: nextKey(),
    id: line.id,
    kind: line.kind,
    item:
      line.kind === 'UNKNOWN'
        ? null
        : {
            id: (line.kind === 'RESOURCE' ? line.resourceId : line.equipmentModelId) ?? 0,
            name: line.itemName,
          },
    accResourceId: line.kind === 'RESOURCE' ? (line.accResourceId ?? '') : '',
    accResourceName: '',
    documentName: line.kind === 'RESOURCE' ? '' : (line.accResourceId ?? ''),
    serials: serialsText(line.units),
    units: line.units.map(({ serialNumber, inventoryNumber }) => ({
      serialNumber,
      inventoryNumber,
    })),
    amount: String(line.amount),
    unitPrice: line.unitPrice == null ? '' : String(line.unitPrice),
    matched: line.matched,
  };
}

export function lineFromParsed(parsed: InvoiceParsedLine): LineDraft {
  const line = invoiceLineOf(parsed);
  const name = line.accResourceId ?? '';
  const units = line.units ?? [];
  const base = {
    ...emptyLine(),
    kind: line.kind,
    amount: String(line.amount),
    unitPrice: line.unitPrice == null ? '' : String(line.unitPrice),
    serials: serialsText(units),
    units,
  };
  if (line.resourceId != null) {
    const candidate = parsed.resourceCandidates?.find((c) => c.resourceId === line.resourceId);
    return {
      ...base,
      item: { id: line.resourceId, name: candidate?.name ?? name },
      accResourceId: name,
      accResourceName: name,
    };
  }
  return {
    ...base,
    item:
      line.equipmentModelId != null
        ? { id: line.equipmentModelId, name: parsed.equipmentModelName ?? name }
        : null,
    documentName: name,
  };
}

function unitsOf(line: LineDraft): SupplierInvoiceUnitNumbers[] {
  if (line.kind === 'RESOURCE') return [];
  const inventoryBySerial = new Map(
    line.units
      .filter((unit) => unit.serialNumber)
      .map((unit) => [numberKey(unit.serialNumber!), unit.inventoryNumber])
  );
  return [
    ...splitSerials(line.serials).map((serial) => ({
      serialNumber: serial,
      inventoryNumber: inventoryBySerial.get(numberKey(serial)) ?? null,
    })),
    ...line.units.filter((unit) => !unit.serialNumber && unit.inventoryNumber),
  ];
}

export function toLineRequest(line: LineDraft): SupplierInvoiceLineRequest {
  const units = unitsOf(line);
  return {
    id: line.id,
    kind: line.kind,
    resourceId: line.kind === 'RESOURCE' ? (line.item?.id ?? null) : null,
    equipmentModelId: line.kind === 'EQUIPMENT' ? (line.item?.id ?? null) : null,
    accResourceId:
      line.kind === 'RESOURCE' ? line.accResourceId || null : line.documentName.trim() || null,
    amount: toNumber(line.amount),
    unitPrice: line.unitPrice.trim() ? toNumber(line.unitPrice) : null,
    units,
  };
}

export function linesError(lines: LineDraft[]): string | null {
  if (lines.length === 0) return 'Додайте хоча б одну позицію.';
  const invalid = lines.some((line) => {
    const amount = toNumber(line.amount);
    if (!(amount > 0)) return true;
    if (line.kind === 'UNKNOWN') return !line.documentName.trim();
    if (!line.item) return true;
    return line.kind === 'EQUIPMENT' && !Number.isInteger(amount);
  });
  if (invalid) return 'Перевірте позиції та кількості.';
  const numbered = lines.filter((line) => line.kind !== 'RESOURCE');
  if (numbered.some((line) => unitsOf(line).length > toNumber(line.amount))) {
    return 'У рядку номерів більше, ніж одиниць.';
  }
  const serials = numbered.flatMap((line) => splitSerials(line.serials).map(numberKey));
  return new Set(serials).size !== serials.length
    ? 'У накладній повторюється серійний номер.'
    : null;
}
