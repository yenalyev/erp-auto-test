import React from 'react';
import { Link } from 'react-router';
import { Alert, AlertDescription } from '@/components/ui/alert';
import { Button } from '@/components/ui/button';
import {
  Card,
  CardAction,
  CardContent,
  CardDescription,
  CardHeader,
  CardTitle,
} from '@/components/ui/card';
import { Input } from '@/components/ui/input';
import { Label } from '@/components/ui/label';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import { type SimpleResponse } from '@/types/api';
import { formatDateToUI, getTodayStr } from '@/utils/dateTimeUtil';
import { outstandingOf, type ReceiptDocument, type ReceiptItem } from '../receiptInvoice';

interface Props {
  document: ReceiptDocument;
  items: ReceiptItem[];
  documentDate: string;
  setDocumentDate: (value: string) => void;
  services: SimpleResponse[];
  serviceId: string;
  setServiceId: (value: string) => void;
  problem: string | null;
  onDetach: () => void;
}

export const ReceiptInvoiceCard: React.FC<Props> = ({
  document,
  items,
  documentDate,
  setDocumentDate,
  services,
  serviceId,
  setServiceId,
  problem,
  onDetach,
}) => {
  if (document.kind === 'import') {
    return (
      <Card data-testid="relocation-input-invoice">
        <CardHeader>
          <CardTitle>Накладна постачальника</CardTitle>
          <CardDescription>
            Під час збереження буде створено накладну й зіставлено прийняті позиції.
          </CardDescription>
          <CardAction>
            <Button
              type="button"
              variant="outline"
              size="sm"
              data-testid="relocation-input-invoice-detach"
              onClick={onDetach}
            >
              Відкріпити накладну
            </Button>
          </CardAction>
        </CardHeader>
        <CardContent className="grid gap-4 sm:grid-cols-2">
          {problem && (
            <Alert
              variant="destructive"
              className="sm:col-span-2"
              data-testid="relocation-input-invoice-problem"
            >
              <AlertDescription>
                {problem} З таким рядком накладну не можна зберегти. Виправте Excel і завантажте
                знову або відкріпіть накладну: отримання збережеться без неї.
              </AlertDescription>
            </Alert>
          )}
          <div className="space-y-1.5">
            <Label htmlFor="relocation-input-invoice-date">
              Дата накладної<span className="ml-1 text-destructive">*</span>
            </Label>
            <Input
              id="relocation-input-invoice-date"
              type="date"
              max={getTodayStr()}
              value={documentDate}
              required
              data-testid="relocation-input-invoice-date"
              onChange={(e) => setDocumentDate(e.target.value)}
            />
          </div>
          <div className="space-y-1.5">
            <Label>
              Служба<span className="ml-1 text-destructive">*</span>
            </Label>
            <Select value={serviceId} onValueChange={setServiceId}>
              <SelectTrigger className="w-full" data-testid="relocation-input-invoice-service">
                <SelectValue placeholder="Оберіть службу" />
              </SelectTrigger>
              <SelectContent>
                {services.map((s) => (
                  <SelectItem
                    key={s.id}
                    value={String(s.id)}
                    data-testid={`relocation-input-invoice-service-${s.id}`}
                  >
                    {s.name}
                  </SelectItem>
                ))}
              </SelectContent>
            </Select>
          </div>
        </CardContent>
      </Card>
    );
  }

  const { invoice } = document;
  const unidentified = invoice.lines.flatMap((line) => {
    const row = items.findIndex((i) => i.invoiceLineId === line.id);
    return line.kind === 'UNKNOWN' && row >= 0 && !items[row].resourceId ? [{ line, row }] : [];
  });

  return (
    <Card data-testid="relocation-input-invoice">
      <CardHeader>
        <CardTitle>
          Накладна постачальника{' '}
          <span className="text-sm font-normal text-muted-foreground">— {invoice.number}</span>
        </CardTitle>
        <CardDescription>
          Прийняті позиції буде зіставлено з цією накладною. Кількості в рядках — те, що ще не
          отримано за нею.
        </CardDescription>
      </CardHeader>
      <CardContent className="space-y-3">
        <div className="grid gap-4 sm:grid-cols-2">
          <div className="space-y-1.5">
            <Label>№ накладної</Label>
            <div className="text-sm">{invoice.number}</div>
          </div>
          <div className="space-y-1.5">
            <Label>Дата накладної</Label>
            <div className="text-sm">{formatDateToUI(invoice.documentDate)}</div>
          </div>
        </div>
        {unidentified.length > 0 && (
          <div className="space-y-1 text-sm">
            <div className="text-muted-foreground">Оберіть ресурс для позицій з накладної:</div>
            <ul className="list-disc space-y-0.5 pl-5">
              {unidentified.map(({ line, row }) => (
                <li key={line.id}>
                  Рядок {row + 1}: «{line.accResourceId || line.itemName}», {outstandingOf(line)}{' '}
                  {line.unit ?? ''}
                </li>
              ))}
            </ul>
          </div>
        )}
        <Link
          to={`/supplier-invoices/${invoice.id}`}
          target="_blank"
          rel="noreferrer"
          className="text-sm text-primary hover:underline"
          data-testid="relocation-input-invoice-open"
        >
          Відкрити накладну
        </Link>
      </CardContent>
    </Card>
  );
};
