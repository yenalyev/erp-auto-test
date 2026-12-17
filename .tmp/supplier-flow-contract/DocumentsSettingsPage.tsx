import { useEffect, useState } from 'react';
import { Link } from 'react-router';
import { Loader2 } from 'lucide-react';
import { toast } from 'sonner';

import { supplierDocumentsApi, type TrackedSupplier } from '@/api/supplierDocuments';
import { PageHelp } from '@/components/help';
import { Badge } from '@/components/ui/badge';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { supplierInvoiceHelp } from '@/help/supplierInvoice';
import { getServerErrorMessage } from '@/utils/apiError';
import { formatDateToUI } from '@/utils/dateTimeUtil';

export function DocumentsSettingsPage() {
  const [suppliers, setSuppliers] = useState<TrackedSupplier[] | null>(null);

  useEffect(() => {
    supplierDocumentsApi
      .trackedSuppliers()
      .then(setSuppliers)
      .catch((error) =>
        toast.error(getServerErrorMessage(error, 'Не вдалося завантажити постачальників'))
      );
  }, []);

  return (
    <div className="space-y-4">
      <div className="flex items-center justify-between gap-2">
        <div>
          <h1 className="text-xl font-semibold">Налаштування обліку</h1>
          <p className="text-sm text-muted-foreground">
            Постачальники з документарним обліком. Змінює адміністратор у формі постачальника.
          </p>
        </div>
        <PageHelp content={supplierInvoiceHelp.settings} testIdPrefix="documents-settings-help" />
      </div>
      <div className="overflow-hidden rounded-[6px] border border-gray-200 bg-white">
        {suppliers === null ? (
          <div className="flex justify-center p-12">
            <Loader2 className="h-8 w-8 animate-spin text-muted-foreground" />
          </div>
        ) : suppliers.length === 0 ? (
          <p className="p-12 text-center text-sm text-muted-foreground">
            Документарний облік не ввімкнено для жодного постачальника.
          </p>
        ) : (
          <Table>
            <TableHeader>
              <TableRow className="bg-gray-50/50">
                <TableHead className="pl-4">Постачальник</TableHead>
                <TableHead>Дата початку</TableHead>
                <TableHead>Списання без документів</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {suppliers.map((supplier) => (
                <TableRow key={supplier.id} data-testid={`documents-settings-row-${supplier.id}`}>
                  <TableCell className="pl-4">
                    <Link
                      to={`/storage/update/${supplier.id}`}
                      data-testid={`documents-settings-row-${supplier.id}-open`}
                      className="text-blue-600 hover:underline"
                    >
                      {supplier.name}
                    </Link>
                  </TableCell>
                  <TableCell>
                    {supplier.docsTrackingFrom ? formatDateToUI(supplier.docsTrackingFrom) : '—'}
                  </TableCell>
                  <TableCell>
                    {supplier.docsWriteOffUncovered ? (
                      <Badge variant="outline">Дозволено</Badge>
                    ) : (
                      <Badge
                        variant="outline"
                        className="border-amber-200 bg-amber-50 text-amber-800"
                      >
                        Заборонено
                      </Badge>
                    )}
                  </TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        )}
      </div>
    </div>
  );
}
