import { useEffect, useState } from 'react';
import { format } from 'date-fns';
import { Link, useSearchParams } from 'react-router';
import { Loader2 } from 'lucide-react';
import { toast } from 'sonner';

import {
  supplierDocumentsApi,
  type BatchMovement,
  type BatchMovementKind,
} from '@/api/supplierDocuments';
import { supplierInvoicesApi, type ReceiptDocumentsDetail } from '@/api/supplierInvoices';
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
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { supplierInvoiceHelp } from '@/help/supplierInvoice';
import { EquipmentDetailDialog } from '@/pages/equipment/components/EquipmentDetailDialog';
import { EquipmentStatusBadge } from '@/pages/equipment/components/EquipmentStatusBadge';
import { equipmentApi } from '@/services/api';
import type { EquipmentResponse } from '@/types/api';
import { getServerErrorMessage } from '@/utils/apiError';
import { receiptLabel, withUnit } from './invoiceFormat';

const KIND_LABELS: Record<BatchMovementKind, string> = {
  STOCK: 'На залишку',
  IN_TRANSIT: 'В дорозі',
  HANDED_OUT: 'Видано зовнішньому одержувачу',
  PRODUCTION: 'Використано у виробництві',
  NON_SERIES: 'Використано в несерійному виробництві',
  PROJECT: 'Використано в проєктному виробництві',
  DEFECT: 'Брак',
  INCIDENT: 'Надзвичайна подія',
  LOST_IN_TRANSIT: 'Втрачено в дорозі',
  LOW_VALUE_WRITE_OFF: 'Списано як МШП',
};

const dateOf = (value: string | null) => (value ? format(new Date(value), 'dd.MM.yyyy') : '');

function BatchView({ batchId }: { batchId: string }) {
  const [movement, setMovement] = useState<{ id: string; data: BatchMovement }>();

  useEffect(() => {
    let cancelled = false;
    supplierDocumentsApi
      .batchMovement(batchId)
      .then((data) => !cancelled && setMovement({ id: batchId, data }))
      .catch((error) =>
        toast.error(getServerErrorMessage(error, 'Не вдалося завантажити рух партії'))
      );
    return () => {
      cancelled = true;
    };
  }, [batchId]);

  const data = movement?.id === batchId ? movement.data : null;
  if (!data) {
    return (
      <div className="flex justify-center p-12">
        <Loader2 className="h-8 w-8 animate-spin text-muted-foreground" />
      </div>
    );
  }
  const unit = data.unit;

  return (
    <div className="space-y-3" data-testid="movement-batch">
      <div className="flex flex-wrap items-center gap-2">
        <h2 className="text-lg font-semibold">
          {data.resource?.name ?? ''} · партія {data.batchName}
        </h2>
        {data.shared && (
          <Badge variant="outline" className="border-amber-200 bg-amber-50 text-amber-800">
            Спільна партія
          </Badge>
        )}
      </div>
      {data.shared && (
        <p className="text-sm text-muted-foreground">
          На екрані показано стан усієї партії. Частка в розрізі окремих накладних невідома.
        </p>
      )}
      <p className="text-sm">
        Отримано {withUnit(data.received, unit)} · покрито накладними {withUnit(data.covered, unit)}{' '}
        · у системі {withUnit(data.inSystem, unit)}
      </p>

      <div className="overflow-hidden rounded-[6px] border border-gray-200 bg-white">
        <Table>
          <TableHeader>
            <TableRow className="bg-gray-50/50">
              <TableHead className="pl-4">Надходження</TableHead>
              <TableHead className="text-right">Прийнято</TableHead>
              <TableHead className="text-right">Покрито</TableHead>
              <TableHead>Накладні</TableHead>
            </TableRow>
          </TableHeader>
          <TableBody>
            {data.receipts.map((receipt) => (
              <TableRow
                key={receipt.relocationId}
                data-testid={`movement-receipt-${receipt.relocationId}`}
              >
                <TableCell className="pl-4">
                  <div>
                    {receiptLabel(receipt.relocationId)} · {dateOf(receipt.date)}
                  </div>
                  <div className="text-xs text-muted-foreground">
                    {receipt.supplier.name} → {receipt.recipient.name}
                  </div>
                </TableCell>
                <TableCell className="text-right">{withUnit(receipt.amount, unit)}</TableCell>
                <TableCell className="text-right">{withUnit(receipt.covered, unit)}</TableCell>
                <TableCell>
                  {receipt.invoices.length === 0 ? (
                    <span className="text-sm text-muted-foreground">—</span>
                  ) : (
                    <div className="flex flex-col">
                      {receipt.invoices.map((invoice) => (
                        <Link
                          key={invoice.invoiceId}
                          to={`/supplier-invoices/${invoice.invoiceId}`}
                          data-testid={`movement-receipt-${receipt.relocationId}-invoice-${invoice.invoiceId}`}
                          className="text-sm text-blue-600 hover:underline"
                        >
                          {invoice.number} ({withUnit(invoice.amount, unit)})
                        </Link>
                      ))}
                    </div>
                  )}
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </div>

      <div className="overflow-hidden rounded-[6px] border border-gray-200 bg-white">
        <Table>
          <TableHeader>
            <TableRow className="bg-gray-50/50">
              <TableHead className="pl-4">Локація або використання</TableHead>
              <TableHead className="text-right">Кількість</TableHead>
              <TableHead>Стан</TableHead>
            </TableRow>
          </TableHeader>
          <TableBody>
            {data.rows.length === 0 && (
              <TableRow>
                <TableCell colSpan={3} className="p-6 text-center text-sm text-muted-foreground">
                  Партії вже немає в системі.
                </TableCell>
              </TableRow>
            )}
            {data.rows.map((row, index) => (
              <TableRow
                key={`${row.kind}-${row.refId ?? row.location?.id}-${index}`}
                data-testid={`movement-row-${row.kind}-${row.refId ?? row.location?.id}`}
              >
                <TableCell className="pl-4">
                  <div>
                    {row.location?.name}
                    {(row.kind === 'IN_TRANSIT' || row.kind === 'HANDED_OUT') && row.target
                      ? ` → ${row.target.name}`
                      : row.target
                        ? ` · ${row.target.name}`
                        : ''}
                  </div>
                  {row.date && (
                    <div className="text-xs text-muted-foreground">{dateOf(row.date)}</div>
                  )}
                </TableCell>
                <TableCell className="text-right">{withUnit(row.amount, unit)}</TableCell>
                <TableCell>{KIND_LABELS[row.kind] ?? row.kind}</TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </div>
    </div>
  );
}

function EquipmentView({ relocationId }: { relocationId: number }) {
  const [state, setState] = useState<{
    id: number;
    detail: ReceiptDocumentsDetail;
    units: Record<number, EquipmentResponse | null>;
  }>();
  const [openUnit, setOpenUnit] = useState<number | null>(null);

  useEffect(() => {
    let cancelled = false;
    supplierInvoicesApi
      .receiptDocuments(relocationId)
      .then(async (detail) => {
        const ids = detail.lines.map((line) => line.equipmentId).filter((id): id is number => !!id);
        const loaded = await Promise.all(
          ids.map((id) =>
            equipmentApi
              .getById(id)
              .then((unit) => [id, unit] as const)
              .catch(() => [id, null] as const)
          )
        );
        if (!cancelled) setState({ id: relocationId, detail, units: Object.fromEntries(loaded) });
      })
      .catch((error) =>
        toast.error(getServerErrorMessage(error, 'Не вдалося завантажити надходження'))
      );
    return () => {
      cancelled = true;
    };
  }, [relocationId]);

  const data = state?.id === relocationId ? state : null;
  if (!data) {
    return (
      <div className="flex justify-center p-12">
        <Loader2 className="h-8 w-8 animate-spin text-muted-foreground" />
      </div>
    );
  }
  const units = data.detail.lines.filter((line) => line.equipmentId);

  return (
    <div className="space-y-3" data-testid="movement-equipment">
      <h2 className="text-lg font-semibold">
        {units[0]?.itemName ?? 'Майно'} · {receiptLabel(relocationId)} · покрито{' '}
        {data.detail.summary.covered} із {data.detail.summary.received}
      </h2>
      <div className="overflow-hidden rounded-[6px] border border-gray-200 bg-white">
        <Table>
          <TableHeader>
            <TableRow className="bg-gray-50/50">
              <TableHead className="pl-4">Інвентарний №</TableHead>
              <TableHead>Локація або закріплення</TableHead>
              <TableHead>Стан</TableHead>
              <TableHead>Накладна</TableHead>
            </TableRow>
          </TableHeader>
          <TableBody>
            {units.map((line) => {
              const unit = line.equipmentId ? data.units[line.equipmentId] : null;
              return (
                <TableRow
                  key={line.equipmentId}
                  data-testid={`movement-unit-${line.equipmentId}`}
                  className="cursor-pointer"
                  onClick={() => setOpenUnit(line.equipmentId)}
                >
                  <TableCell className="pl-4 font-medium">{line.inventoryNumber ?? '—'}</TableCell>
                  <TableCell>
                    {unit ? (
                      <div>
                        <div>{unit.storage.name}</div>
                        {unit.currentAssignee && (
                          <div className="text-xs text-muted-foreground">
                            {unit.currentAssignee.name}
                          </div>
                        )}
                      </div>
                    ) : (
                      <span className="text-sm text-muted-foreground">—</span>
                    )}
                  </TableCell>
                  <TableCell>
                    {unit ? <EquipmentStatusBadge status={unit.status} /> : '—'}
                  </TableCell>
                  <TableCell className="text-sm">
                    {line.links.map((link) => link.number).join(', ') || 'Без документів'}
                  </TableCell>
                </TableRow>
              );
            })}
          </TableBody>
        </Table>
      </div>
      <EquipmentDetailDialog
        open={openUnit != null}
        onOpenChange={(open) => !open && setOpenUnit(null)}
        equipmentId={openUnit}
      />
    </div>
  );
}

export function MovementPage() {
  const [searchParams, setSearchParams] = useSearchParams();
  const batchId = searchParams.get('batchId');
  const relocationId = Number(searchParams.get('relocationId')) || null;
  const tab =
    searchParams.get('tab') === 'equipment' || (!batchId && relocationId)
      ? 'equipment'
      : 'resources';

  return (
    <div className="space-y-4">
      <div className="flex items-center justify-between gap-2">
        <div>
          <h1 className="text-xl font-semibold">Рух ресурсів та майна</h1>
          <p className="text-sm text-muted-foreground">
            Місцезнаходження, використання й пов’язані надходження
          </p>
        </div>
        <PageHelp content={supplierInvoiceHelp.movement} testIdPrefix="movement-help" />
      </div>
      <Tabs
        value={tab}
        onValueChange={(value) =>
          setSearchParams(
            (prev) => {
              const params = new URLSearchParams(prev);
              params.set('tab', value);
              return params;
            },
            { replace: true }
          )
        }
      >
        <TabsList>
          <TabsTrigger value="resources" data-testid="movement-tab-resources">
            Ресурси
          </TabsTrigger>
          <TabsTrigger value="equipment" data-testid="movement-tab-equipment">
            Майно
          </TabsTrigger>
        </TabsList>
        <TabsContent value="resources" className="mt-3">
          {batchId ? (
            <BatchView batchId={batchId} />
          ) : (
            <p className="p-6 text-sm text-muted-foreground">
              Відкрийте партію з картки накладної, контролю документів чи журналу «Отримано».
            </p>
          )}
        </TabsContent>
        <TabsContent value="equipment" className="mt-3">
          {relocationId ? (
            <EquipmentView relocationId={relocationId} />
          ) : (
            <p className="p-6 text-sm text-muted-foreground">
              Відкрийте надходження майна з картки накладної чи контролю документів.
            </p>
          )}
        </TabsContent>
      </Tabs>
    </div>
  );
}
