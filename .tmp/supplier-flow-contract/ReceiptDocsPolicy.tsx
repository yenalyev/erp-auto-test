import { Badge } from '@/components/ui/badge';
import { StorageRelation, type StorageSimpleResponse } from '@/types/api';

interface Props {
  supplier: StorageSimpleResponse | null | undefined;
  date: string | null | undefined;
  testId: string;
}

const docsRequiredFor = (
  supplier: Pick<StorageSimpleResponse, 'docsTracking' | 'docsTrackingFrom'>,
  date: string | null | undefined
) =>
  !!supplier.docsTracking &&
  !!supplier.docsTrackingFrom &&
  !!date &&
  date >= supplier.docsTrackingFrom;

export function ReceiptDocsPolicy({ supplier, date, testId }: Props) {
  if (!supplier || supplier.relation !== StorageRelation.EXTERNAL) return null;
  const required = docsRequiredFor(supplier, date);
  return (
    <div className="flex flex-wrap items-center gap-2 text-sm" data-testid={testId}>
      <Badge
        variant="outline"
        className={
          required
            ? 'border-amber-200 bg-amber-50 text-amber-800'
            : 'border-gray-200 bg-gray-50 text-gray-700'
        }
      >
        {required ? 'Накладна обов’язкова' : 'Накладна опційна'}
      </Badge>
      <span className="text-muted-foreground">
        {required
          ? 'Постачальник з накладними. Можна зберегти надходження без документа й зіставити його пізніше.'
          : 'Накладна опційна. Номер і фото допомагають знайти накладну після збереження.'}
      </span>
    </div>
  );
}
