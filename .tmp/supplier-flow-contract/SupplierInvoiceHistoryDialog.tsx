import { useEffect, useState } from 'react';
import { format } from 'date-fns';
import { Loader2 } from 'lucide-react';
import { toast } from 'sonner';

import {
  supplierInvoicesApi,
  type SupplierInvoiceAction,
  type SupplierInvoiceEvent,
} from '@/api/supplierInvoices';
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogHeader,
  DialogTitle,
} from '@/components/ui/dialog';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { getServerErrorMessage } from '@/utils/apiError';
import { receiptLabel } from './invoiceFormat';

interface Props {
  open: boolean;
  onOpenChange: (open: boolean) => void;
  invoiceId: number;
  title: string;
}

const ACTION_LABELS: Record<SupplierInvoiceAction, string> = {
  CREATED: 'Чернетку створено',
  ENTERED: 'Накладну внесено',
  UPDATED: 'Накладну змінено',
  FILE_ADDED: 'Файл додано',
  FILE_REMOVED: 'Файл видалено',
  MATCH_ADDED: 'Зіставлено',
  MATCH_REMOVED: 'Зв’язок розірвано',
  CLOSED: 'Накладну закрито',
  REOPENED: 'Накладну перевідкрито',
  CANCELLED: 'Накладну скасовано',
  LINE_ITEM_CHANGED: 'Позицію визначено',
  LINE_ADDED: 'Додано позицію',
  LINE_REMOVED: 'Видалено позицію',
  PART_RECEIVED: 'Прийнято складову комплекту',
  PART_CANCELLED: 'Складова комплекту більше не очікується',
};

const FIELD_LABELS: Record<string, string> = {
  supplier: 'Постачальник',
  number: 'Номер',
  documentDate: 'Дата документа',
  comment: 'Коментар',
  services: 'Служби',
  item: 'Товар',
  amount: 'Кількість',
  unitPrice: 'Ціна',
  documentName: 'Назва за документом',
  accResourceId: 'Бухгалтерська назва',
};

type Change = {
  field?: string | null;
  change?: string;
  item?: string;
  before?: string | null;
  after?: string | null;
};
type MatchDetail = { receiptId?: number; item?: string; amount?: string; unit?: string };

const value = (text: string | null | undefined) => text || '—';

const formatTime = (at: string) => format(new Date(at), 'dd.MM.yyyy · HH:mm');

function describeMatch(detail: MatchDetail) {
  const target = detail.unit ? `од. ${detail.unit}` : detail.amount;
  return `${detail.receiptId ? receiptLabel(detail.receiptId) : ''} · ${detail.item ?? ''} · ${target ?? ''}`;
}

function details(event: SupplierInvoiceEvent): string[] {
  const data = (event.details ?? {}) as Record<string, unknown>;
  switch (event.action) {
    case 'CREATED':
      return [
        ...(data.sourceReceiptId
          ? [`З надходження ${receiptLabel(Number(data.sourceReceiptId))}`]
          : []),
        ...((data.files as string[]) ?? []),
      ];
    case 'FILE_ADDED':
      return ((data.files as string[]) ?? []).map((file) => file);
    case 'FILE_REMOVED':
      return data.file ? [String(data.file)] : [];
    case 'ENTERED':
      return [((data.services as string[]) ?? []).join(', ')].filter(Boolean);
    case 'UPDATED':
      return [
        ...((data.fields as Change[]) ?? []).map(
          (change) =>
            `${FIELD_LABELS[change.field ?? ''] ?? change.field}: ${value(change.before)} → ${value(change.after)}`
        ),
        ...((data.lines as Change[]) ?? []).map((change) =>
          change.change === 'ADDED'
            ? `Додано позицію «${change.item}»: ${value(change.after)}`
            : change.change === 'REMOVED'
              ? `Видалено позицію «${change.item}» (${value(change.before)})`
              : `«${change.item}» · ${FIELD_LABELS[change.field ?? ''] ?? change.field}: ${value(change.before)} → ${value(change.after)}`
        ),
      ];
    case 'MATCH_ADDED':
    case 'MATCH_REMOVED':
      return [describeMatch(data as MatchDetail)];
    case 'CANCELLED':
      return ((data.removedMatches as MatchDetail[]) ?? []).map(
        (match) => `Розірвано: ${describeMatch(match)}`
      );
    case 'LINE_ITEM_CHANGED':
      return [
        data.after
          ? `«${value(data.before as string)}» → «${data.after}»${data.onReceipt ? ' під час приймання' : ''}`
          : `«${value(data.before as string)}» повернуто на ідентифікацію`,
        ...((data.removedMatches as MatchDetail[]) ?? []).map(
          (match) => `Знято зіставлення: ${describeMatch(match)}`
        ),
      ];
    case 'LINE_ADDED':
      return [`«${data.item}» · ${value(data.amount as string)}`];
    case 'LINE_REMOVED':
      return [
        `«${data.item}» · ${value(data.amount as string)}`,
        ...(data.released ? [`Знову доступно для зіставлення: ${data.released}`] : []),
      ];
    case 'PART_RECEIVED':
    case 'PART_CANCELLED':
      return [`Комплект ${value(data.kit as string)} · ${value(data.part as string)}`];
    case 'CLOSED':
      return data.auto ? ['Закрито автоматично після зіставлення'] : [];
    default:
      return [];
  }
}

export function SupplierInvoiceHistoryDialog({ open, onOpenChange, invoiceId, title }: Props) {
  const [loaded, setLoaded] = useState<{ invoiceId: number; events: SupplierInvoiceEvent[] }>();

  useEffect(() => {
    if (!open) return;
    let cancelled = false;
    supplierInvoicesApi
      .history(invoiceId)
      .then((events) => !cancelled && setLoaded({ invoiceId, events }))
      .catch((error) =>
        toast.error(getServerErrorMessage(error, 'Не вдалося завантажити історію'))
      );
    return () => {
      cancelled = true;
    };
  }, [open, invoiceId]);
  const events = loaded?.invoiceId === invoiceId ? loaded.events : null;

  return (
    <Dialog open={open} onOpenChange={onOpenChange}>
      <DialogContent
        data-testid="supplier-invoice-history-dialog"
        className="max-h-[90vh] max-w-3xl overflow-y-auto"
      >
        <DialogHeader>
          <DialogTitle>Історія накладної</DialogTitle>
          <DialogDescription>{title}</DialogDescription>
        </DialogHeader>
        {events === null ? (
          <div className="flex justify-center p-8">
            <Loader2 className="h-6 w-6 animate-spin text-muted-foreground" />
          </div>
        ) : (
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Дата й час</TableHead>
                <TableHead>Дія</TableHead>
                <TableHead>Виконавець</TableHead>
                <TableHead>Деталі</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {events.map((event) => (
                <TableRow key={event.id} data-testid={`supplier-invoice-history-row-${event.id}`}>
                  <TableCell className="whitespace-nowrap text-sm">
                    {formatTime(event.at)}
                  </TableCell>
                  <TableCell className="text-sm">{ACTION_LABELS[event.action]}</TableCell>
                  <TableCell className="text-sm">{event.by ?? '—'}</TableCell>
                  <TableCell className="text-sm">
                    <div className="flex flex-col gap-0.5">
                      {details(event).map((line, index) => (
                        <span key={index}>{line}</span>
                      ))}
                      {event.reason && <span>Причина: {event.reason}</span>}
                    </div>
                  </TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        )}
      </DialogContent>
    </Dialog>
  );
}
