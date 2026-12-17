import { Trash2 } from 'lucide-react';

import { equipmentModelApi } from '@/api/equipmentModel';
import type { SupplierInvoiceLineKind } from '@/api/supplierInvoices';
import { Autocomplete } from '@/components/ui/autocomplete';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import { Label } from '@/components/ui/label';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import { ResourceAutocomplete } from '@/components/resource-autocomplete';
import { AccountingReconciliationSelect } from '@/pages/relocation/components/AccountingReconciliationSelect';
import type { SimpleResponse } from '@/types/api';
import type { LineDraft } from './invoiceLines';

interface Props {
  line: LineDraft;
  testId: string;
  removeDisabled?: boolean;
  onChange: (patch: Partial<LineDraft>) => void;
  onRemove: () => void;
}

export function InvoiceLineFields({ line, testId, removeDisabled, onChange, onRemove }: Props) {
  const changeKind = (kind: SupplierInvoiceLineKind) =>
    onChange({
      kind,
      item: null,
      accResourceId: '',
      accResourceName: '',
      documentName: line.documentName || line.accResourceName || line.item?.name || '',
    });

  return (
    <div data-testid={testId} className="space-y-3 rounded-lg border p-3">
      <div className="grid gap-3 sm:grid-cols-[11rem_1fr_7rem_7rem_auto]">
        <div className="space-y-1.5">
          <Label>Вид</Label>
          <Select
            value={line.kind}
            onValueChange={(value) => changeKind(value as SupplierInvoiceLineKind)}
          >
            <SelectTrigger className="w-full" data-testid={`${testId}-kind`}>
              <SelectValue />
            </SelectTrigger>
            <SelectContent>
              <SelectItem value="RESOURCE" data-testid={`${testId}-kind-resource`}>
                Ресурс
              </SelectItem>
              <SelectItem value="EQUIPMENT" data-testid={`${testId}-kind-equipment`}>
                Майно
              </SelectItem>
              <SelectItem value="UNKNOWN" data-testid={`${testId}-kind-unknown`}>
                Невідома позиція
              </SelectItem>
            </SelectContent>
          </Select>
        </div>
        <div className="space-y-1.5">
          <Label>
            {line.kind === 'UNKNOWN'
              ? 'Назва постачальника'
              : line.kind === 'EQUIPMENT'
                ? 'Модель або комплект'
                : 'Ресурс'}
            <span className="ml-1 text-destructive">*</span>
          </Label>
          <div data-testid={`${testId}-item`}>
            {line.kind === 'UNKNOWN' ? (
              <Input
                data-testid={`${testId}-document-name`}
                placeholder="Як у накладній"
                value={line.documentName}
                onChange={(event) => onChange({ documentName: event.target.value })}
              />
            ) : line.kind === 'RESOURCE' ? (
              <ResourceAutocomplete
                value={line.item}
                onChange={(resource) =>
                  onChange({
                    item: { id: resource.id, name: resource.name },
                    accResourceId: '',
                    accResourceName: '',
                  })
                }
              />
            ) : (
              <Autocomplete<SimpleResponse>
                value={line.item ?? { id: 0, name: '' }}
                placeholder="Оберіть модель або комплект..."
                minChars={0}
                onChange={(model) => onChange({ item: model })}
                onSearch={(query) =>
                  equipmentModelApi
                    .getPage({ page: 0, size: 50, modelName: query || undefined, status: 'ACTIVE' })
                    .then((page) => page.content.map((m) => ({ id: m.id, name: m.name })))
                }
              />
            )}
          </div>
        </div>
        <div className="space-y-1.5">
          <Label>
            Кількість<span className="ml-1 text-destructive">*</span>
          </Label>
          <Input
            data-testid={`${testId}-amount`}
            inputMode="decimal"
            value={line.amount}
            onChange={(event) => onChange({ amount: event.target.value })}
          />
        </div>
        <div className="space-y-1.5">
          <Label>Ціна, грн</Label>
          <Input
            data-testid={`${testId}-price`}
            inputMode="decimal"
            value={line.unitPrice}
            onChange={(event) => onChange({ unitPrice: event.target.value })}
          />
        </div>
        <div className="flex items-end">
          <Button
            data-testid={`${testId}-remove`}
            variant="ghost"
            size="icon"
            title="Видалити позицію"
            disabled={removeDisabled}
            onClick={onRemove}
          >
            <Trash2 className="h-4 w-4 text-gray-500" />
          </Button>
        </div>
      </div>
      {line.kind !== 'RESOURCE' && (
        <div className="grid gap-3 sm:grid-cols-2">
          <div className="space-y-1.5">
            <Label>Серійні номери (за наявності)</Label>
            <Input
              data-testid={`${testId}-serials`}
              placeholder="Наприклад, SN-101; SN-102"
              value={line.serials}
              onChange={(event) => onChange({ serials: event.target.value })}
            />
          </div>
          {line.kind === 'EQUIPMENT' && (
            <div className="space-y-1.5">
              <Label>Бухгалтерська назва</Label>
              <Input
                data-testid={`${testId}-accounting`}
                placeholder="Назва з накладної"
                value={line.documentName}
                onChange={(event) => onChange({ documentName: event.target.value })}
              />
            </div>
          )}
        </div>
      )}
      {line.kind === 'RESOURCE' && (
        <div className="space-y-1.5">
          <Label>Бухгалтерська назва</Label>
          <AccountingReconciliationSelect
            resourceId={line.item?.id || null}
            externalId={line.accResourceId}
            externalName={line.accResourceName}
            testId={`${testId}-accounting`}
            onChange={(externalId, externalName) =>
              onChange({ accResourceId: externalId, accResourceName: externalName })
            }
          />
        </div>
      )}
    </div>
  );
}
