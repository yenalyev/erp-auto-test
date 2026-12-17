import type { InvoiceParsedLine } from '@/api/relocationInvoiceImport';
import type { SupplierInvoiceLineRequest } from '@/api/supplierInvoices';

export interface UnitNumbers {
  serialNumber: string | null;
  inventoryNumber: string | null;
}

export const isEquipmentLine = (line: InvoiceParsedLine) =>
  line.resourceId == null &&
  ((line.equipmentModelId != null && !line.resourceCandidates?.length) ||
    line.serialNumbers.length > 0 ||
    line.inventoryNumbers.length > 0 ||
    line.noSerial ||
    line.categoryId != null);

export const isEquipmentRow = (line: InvoiceParsedLine) =>
  isEquipmentLine(line) ||
  (line.resourceId == null && (line.equipmentModelId != null || !!line.category?.trim()));

export const isInvoiceRow = (line: InvoiceParsedLine) => line.quantity == null || line.quantity > 0;

export const unitNumbers = (serialNumbers: string[], inventoryNumbers: string[]): UnitNumbers[] =>
  Array.from({ length: Math.max(serialNumbers.length, inventoryNumbers.length) }, (_, index) => ({
    serialNumber: serialNumbers[index] || null,
    inventoryNumber: inventoryNumbers[index] || null,
  }));

export const documentLineName = (line: InvoiceParsedLine) =>
  line.accountingName?.trim() || line.rawName?.trim() || line.articleCode?.trim() || '';

const rowName = (line: InvoiceParsedLine) => documentLineName(line) || `Рядок ${line.rowIndex + 1}`;

export const numberKey = (value: string | null | undefined) =>
  (value ?? '')
    .normalize('NFKC')
    .trim()
    .replace(/[‐‑‒–—−]/g, '-')
    .toLocaleLowerCase('uk');

export function unitCount(line: InvoiceParsedLine) {
  const quantity = line.quantity;
  return quantity != null && Number.isInteger(quantity) && quantity >= 1
    ? quantity
    : Math.max(line.serialNumbers.length, line.inventoryNumbers.length, 1);
}

export function invoiceLineOf(line: InvoiceParsedLine): SupplierInvoiceLineRequest {
  const base = { accResourceId: documentLineName(line) || null, unitPrice: line.unitPrice };
  if (line.resourceId != null) {
    return { ...base, kind: 'RESOURCE', resourceId: line.resourceId, amount: line.quantity ?? 1 };
  }
  if (!isEquipmentRow(line)) {
    return { ...base, kind: 'UNKNOWN', accResourceId: rowName(line), amount: line.quantity ?? 1 };
  }
  const units = unitNumbers(line.serialNumbers, line.inventoryNumbers);
  const numbered = {
    ...base,
    amount:
      line.equipmentModelId != null || units.length > 0 ? unitCount(line) : (line.quantity ?? 1),
    units,
  };
  return line.equipmentModelId != null
    ? { ...numbered, kind: 'EQUIPMENT', equipmentModelId: line.equipmentModelId }
    : { ...numbered, kind: 'UNKNOWN', accResourceId: rowName(line) };
}

export function invoiceRowsProblem(lines: InvoiceParsedLine[]): string | null {
  const rows = lines.filter(isInvoiceRow).map((line) => ({ line, request: invoiceLineOf(line) }));
  const overNumbered = rows.find(({ request }) => (request.units?.length ?? 0) > request.amount);
  if (overNumbered) {
    return `У рядку «${rowName(overNumbered.line)}» номерів більше, ніж кількість.`;
  }
  const seen = new Set<string>();
  for (const { request } of rows) {
    for (const unit of request.units ?? []) {
      const numbers = new Map(
        [unit.serialNumber, unit.inventoryNumber]
          .filter((number): number is string => !!number?.trim())
          .map((number) => [numberKey(number), number.trim()])
      );
      for (const [key, number] of numbers) {
        if (seen.has(key)) return `Номер «${number}» у файлі повторюється.`;
        seen.add(key);
      }
    }
  }
  return null;
}
