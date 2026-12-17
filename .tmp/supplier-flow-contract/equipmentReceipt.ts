import api from '@/services/api';
import type { EquipmentKitResponse } from '@/api/equipmentKit';
import type { ReceiptInvoiceRequest } from '@/api/supplierInvoices';
import type { EquipmentItemRequest, EquipmentProvider, EquipmentResponse } from '@/types/api';

/** KEEP: the template stays. UPDATE: a new version with the composition of the kits. NEW: a new template. */
export type KitTemplateAction = 'KEEP' | 'UPDATE' | 'NEW';

export interface KitReceiptPart {
  // The item of the template the part fills; a role the template does not have puts the part outside it.
  role: string;
  name: string;
  categoryId: number;
  parameters?: Record<string, string>;
  quantity: number;
  // At most `quantity` values each; a blank inventory number is generated.
  inventoryNumbers: string[];
  serialNumbers: string[];
  received?: boolean;
}

export interface KitReceiptKit {
  // Blank: generated as KIT-YYYY-NNNN.
  inventoryNumber: string | null;
  serialNumber: string | null;
  parts: KitReceiptPart[];
  accResourceId?: string | null;
  invoiceLineId?: number | null;
  invoiceLineIndex?: number | null;
}

/** One card of the form: its kits share the template and the choice about it. */
export interface KitReceiptCard {
  // Applies to the kits of the card and their parts.
  provider: EquipmentProvider;
  specificationId: number | null;
  specificationVersion: number | null;
  // Without a template this is the name of the kits.
  name: string | null;
  description: string | null;
  assigneeId: number | null;
  // Applies to the kits of the card and their parts.
  serviceId: number | null;
  templateAction: KitTemplateAction;
  newTemplateName: string | null;
  kits: KitReceiptKit[];
}

export interface EquipmentReceiptRequest {
  storageId: number;
  senderStorageId?: number;
  invoiceNumber?: string;
  description?: string;
  isPaidByCash?: boolean;
  paidAmount?: number;
  items: EquipmentItemRequest[];
  kits: KitReceiptCard[];
  supplierInvoice?: ReceiptInvoiceRequest | null;
}

export interface EquipmentReceiptResponse {
  equipments: EquipmentResponse[];
  kits: EquipmentKitResponse[];
  supplierInvoiceId: number | null;
}

export const equipmentReceiptApi = {
  // A 400 has every error of the delivery, each under the path of its field
  // (`kits[1].kits[0].parts[2].serialNumbers[1]`).
  receive: (
    request: EquipmentReceiptRequest,
    invoiceFile: File | null,
    itemImages: (File | null)[],
    kitImages: (File | null)[]
  ) => {
    const body = new FormData();
    body.append('request', new Blob([JSON.stringify(request)], { type: 'application/json' }));
    if (invoiceFile) body.append('file', invoiceFile);
    itemImages.forEach((image, index) => {
      if (image) body.append(`image_${index}`, image);
    });
    kitImages.forEach((image, index) => {
      if (image) body.append(`kit_image_${index}`, image);
    });
    return api
      .post<EquipmentReceiptResponse>('/equipment/receipts', body, {
        headers: { 'Content-Type': 'multipart/form-data' },
      })
      .then((res) => res.data);
  },

  // The inventory numbers of the list that the registry already has.
  takenInventoryNumbers: (values: string[]) =>
    api
      .post<{ taken: string[] }>('/equipment/inventory-numbers/check', { values })
      .then((res) => res.data.taken),
};
