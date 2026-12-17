import { useEffect, useState } from 'react';
import { Link } from 'react-router';
import { Loader2 } from 'lucide-react';
import { toast } from 'sonner';

import { supplierInvoicesApi, type SupplierInvoiceResponse } from '@/api/supplierInvoices';
import { Button } from '@/components/ui/button';
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogFooter,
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
import { formatDateToUI } from '@/utils/dateTimeUtil';
import { InvoiceStatusBadge } from './InvoiceStatusBadge';
import { withUnit } from './invoiceFormat';

interface Props {
  invoiceId: number | null;
  onOpenChange: (open: boolean) => void;
}

export function InvoicePreviewDialog({ invoiceId, onOpenChange }: Props) {
  const [loaded, setLoaded] = useState<SupplierInvoiceResponse | null>(null);
  const invoice = loaded && loaded.id === invoiceId ? loaded : null;

  useEffect(() => {
    if (invoiceId == null) return;
    let cancelled = false;
    supplierInvoicesApi
      .get(invoiceId)
      .then((found) => !cancelled && setLoaded(found))
      .catch((error) =>
        toast.error(getServerErrorMessage(error, 'Не вдалося завантажити накладну'))
      );
    return () => {
      cancelled = true;
    };
  }, [invoiceId]);

  return (
    <Dialog open={invoiceId != null} onOpenChange={onOpenChange}>
      <DialogContent data-testid="supplier-invoice-preview-dialog" className="max-w-2xl">
        <DialogHeader>
          <DialogTitle className="flex items-center gap-2">
            Накладна {invoice?.number ?? ''}
            {invoice && <InvoiceStatusBadge status={invoice.status} />}
          </DialogTitle>
          <DialogDescription>
            {invoice ? `${invoice.supplier.name} · ${formatDateToUI(invoice.documentDate)}` : ' '}
          </DialogDescription>
        </DialogHeader>
        {!invoice ? (
          <div className="flex justify-center p-6">
            <Loader2 className="h-6 w-6 animate-spin text-muted-foreground" />
          </div>
        ) : (
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Позиція</TableHead>
                <TableHead className="text-right">Заявлено</TableHead>
                <TableHead className="text-right">Зіставлено</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {invoice.lines.map((line) => (
                <TableRow key={line.id} data-testid={`supplier-invoice-preview-line-${line.id}`}>
                  <TableCell>{line.itemName}</TableCell>
                  <TableCell className="text-right">{withUnit(line.amount, line.unit)}</TableCell>
                  <TableCell className="text-right">{withUnit(line.matched, line.unit)}</TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        )}
        <DialogFooter className="border-t pt-3">
          <Button
            data-testid="supplier-invoice-preview-back"
            variant="outline"
            onClick={() => onOpenChange(false)}
          >
            Назад
          </Button>
          {invoice && (
            <Button asChild data-testid="supplier-invoice-preview-open">
              <Link to={`/supplier-invoices/${invoice.id}`}>Відкрити накладну</Link>
            </Button>
          )}
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}
