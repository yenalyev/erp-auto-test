import { useCallback, useEffect, useMemo, useState } from 'react';
import { Link } from 'react-router';
import { type ColumnDef } from '@tanstack/react-table';
import { FilterX } from 'lucide-react';
import { toast } from 'sonner';

import {
  supplierDocumentsApi,
  type OpenInvoiceLineRow,
  type UncoveredReceiptRow,
} from '@/api/supplierDocuments';
import { supplierInvoicesApi } from '@/api/supplierInvoices';
import { FacetedFilter } from '@/components/faceted-filter';
import { PageHelp } from '@/components/help';
import { ServerTable } from '@/components/server-table';
import { Button } from '@/components/ui/button';
import { DateRangePicker } from '@/components/ui/date-range-picker';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { useCanReconcile } from './useInvoicePermissions';
import { useStorage } from '@/contexts/StorageContext';
import { supplierInvoiceHelp } from '@/help/supplierInvoice';
import { FILTER_CONTROL_CLASS } from '@/lib/filterStyles';
import { cn } from '@/lib/utils';
import { LocationKind, StorageRelation, type SimpleResponse } from '@/types/api';
import { getServerErrorMessage } from '@/utils/apiError';
import { formatDateToUI } from '@/utils/dateTimeUtil';
import { receiptLabel, withUnit } from './invoiceFormat';
import { ReceiptDocumentsDialog } from './ReceiptDocumentsDialog';

type Tab = 'receipts' | 'invoices';

const EMPTY = 'За цими умовами непокритих надходжень немає.';

const toOptions = (items: SimpleResponse[]) =>
  items.map((item) => ({ value: String(item.id), label: item.name }));

function AgeBadge({ days }: { days: number }) {
  return (
    <span
      className={cn(
        'rounded-full px-2 py-0.5 text-xs font-medium',
        days > 14
          ? 'bg-red-50 text-red-700'
          : days >= 7
            ? 'bg-amber-50 text-amber-700'
            : 'bg-gray-100 text-gray-700'
      )}
    >
      {days} {days % 10 === 1 && days % 100 !== 11 ? 'день' : 'днів'}
    </span>
  );
}

export function DocumentsControlPage() {
  const { storages } = useStorage();
  const canReconcile = useCanReconcile();
  const [tab, setTab] = useState<Tab>('receipts');
  const [entering, setEntering] = useState<number | null>(null);
  const [refreshKey, setRefreshKey] = useState(0);
  const [suppliers, setSuppliers] = useState<SimpleResponse[]>([]);
  const [services, setServices] = useState<SimpleResponse[]>([]);
  const [supplierIds, setSupplierIds] = useState<string[]>([]);
  const [locationIds, setLocationIds] = useState<string[]>([]);
  const [serviceIds, setServiceIds] = useState<string[]>([]);
  const [dateFrom, setDateFrom] = useState<string | undefined>();
  const [dateTo, setDateTo] = useState<string | undefined>();

  useEffect(() => {
    Promise.all([supplierInvoicesApi.suppliers(), supplierInvoicesApi.services()])
      .then(([supplierList, serviceList]) => {
        setSuppliers(supplierList);
        setServices(serviceList);
      })
      .catch((error) =>
        toast.error(getServerErrorMessage(error, 'Не вдалося завантажити фільтри'))
      );
  }, []);

  const locations = useMemo(
    () =>
      storages.filter(
        (storage) =>
          storage.kind === LocationKind.LOCATION && storage.relation !== StorageRelation.EXTERNAL
      ),
    [storages]
  );

  const filters = useMemo(
    () => ({
      supplierIds: supplierIds.length ? supplierIds.map(Number) : undefined,
      dateFrom,
      dateTo,
    }),
    [supplierIds, dateFrom, dateTo]
  );

  const getReceipts = useCallback(
    (page: number, size: number) =>
      supplierDocumentsApi.uncoveredReceipts({
        page,
        size,
        ...filters,
        locationIds: locationIds.length ? locationIds.map(Number) : undefined,
      }),
    [filters, locationIds]
  );

  const closeEntering = useCallback(() => setEntering(null), []);

  const getInvoiceLines = useCallback(
    (page: number, size: number) =>
      supplierDocumentsApi.openInvoiceLines({
        page,
        size,
        ...filters,
        serviceIds: serviceIds.length ? serviceIds.map(Number) : undefined,
      }),
    [filters, serviceIds]
  );

  const receiptColumns = useMemo<ColumnDef<UncoveredReceiptRow>[]>(
    () => [
      {
        id: 'receipt',
        header: 'Постачальник і надходження',
        enableSorting: false,
        cell: ({ row }) => (
          <div className="flex flex-col">
            <span>{row.original.supplier.name}</span>
            <Link
              to={`/relocations?tab=receivedRelocations&documentsFor=${row.original.relocationId}`}
              data-testid={`documents-control-receipt-${row.original.relocationId}`}
              className="text-xs text-blue-600 hover:underline"
            >
              {receiptLabel(row.original.relocationId)} · {formatDateToUI(row.original.date)} ·{' '}
              {row.original.recipient.name}
            </Link>
          </div>
        ),
      },
      {
        id: 'item',
        header: 'Позиція',
        enableSorting: false,
        cell: ({ row }) => (
          <div className="flex flex-col">
            <Link
              to={
                row.original.batchId
                  ? `/supplier-documents/movement?batchId=${row.original.batchId}`
                  : `/supplier-documents/movement?tab=equipment&relocationId=${row.original.relocationId}`
              }
              data-testid={`documents-control-movement-${row.original.relocationId}-${row.original.batchId ?? row.original.equipmentId}`}
              className="text-blue-600 hover:underline"
            >
              {row.original.itemName}
            </Link>
            <span className="text-xs text-muted-foreground">
              {row.original.inventoryNumber
                ? `Інв. № ${row.original.inventoryNumber}`
                : (row.original.batchName ?? '')}
            </span>
          </div>
        ),
      },
      {
        id: 'received',
        header: 'Прийнято',
        enableSorting: false,
        cell: ({ row }) => withUnit(row.original.received, row.original.unit),
      },
      {
        id: 'uncovered',
        header: 'Без документів',
        enableSorting: false,
        cell: ({ row }) => (
          <span className="font-medium">{withUnit(row.original.uncovered, row.original.unit)}</span>
        ),
      },
      {
        id: 'age',
        header: 'Вік',
        enableSorting: false,
        cell: ({ row }) => <AgeBadge days={row.original.ageDays} />,
      },
      {
        id: 'actions',
        header: 'Дії',
        enableSorting: false,
        cell: ({ row }) =>
          canReconcile(row.original.recipient.id) ? (
            <Button
              size="sm"
              variant="outline"
              data-testid={`documents-control-receipt-row-${row.original.relocationId}-${row.original.batchId ?? row.original.equipmentId}-enter`}
              onClick={() => setEntering(row.original.relocationId)}
            >
              Внести накладну
            </Button>
          ) : null,
      },
    ],
    [canReconcile]
  );

  const invoiceColumns = useMemo<ColumnDef<OpenInvoiceLineRow>[]>(
    () => [
      {
        id: 'invoice',
        header: 'Накладна',
        enableSorting: false,
        cell: ({ row }) => (
          <div className="flex flex-col">
            <Link
              to={`/supplier-invoices/${row.original.invoiceId}`}
              data-testid={`documents-control-invoice-${row.original.invoiceId}-${row.original.lineId}`}
              className="font-medium text-blue-600 hover:underline"
            >
              {row.original.number}
            </Link>
            <span className="text-xs text-muted-foreground">
              {row.original.supplier.name} · {formatDateToUI(row.original.documentDate)}
            </span>
          </div>
        ),
      },
      {
        id: 'item',
        header: 'Позиція',
        enableSorting: false,
        cell: ({ row }) => row.original.itemName,
      },
      {
        id: 'service',
        header: 'Служба',
        enableSorting: false,
        cell: ({ row }) => row.original.services.map((service) => service.name).join(', ') || '—',
      },
      {
        id: 'expected',
        header: 'До зіставлення',
        enableSorting: false,
        cell: ({ row }) => (
          <span className="font-medium">{withUnit(row.original.expected, row.original.unit)}</span>
        ),
      },
      {
        id: 'age',
        header: 'Вік',
        enableSorting: false,
        cell: ({ row }) => <AgeBadge days={row.original.ageDays} />,
      },
    ],
    []
  );

  const hasFilters =
    supplierIds.length > 0 || locationIds.length > 0 || serviceIds.length > 0 || !!dateFrom;

  return (
    <div className="space-y-4">
      <div className="flex items-center justify-between gap-2">
        <div>
          <h1 className="text-xl font-semibold">Контроль документів</h1>
          <p className="text-sm text-muted-foreground">
            Надходження постачальників з документарним обліком і накладні, що чекають товар
          </p>
        </div>
        <PageHelp content={supplierInvoiceHelp.control} testIdPrefix="documents-control-help" />
      </div>

      <Tabs value={tab} onValueChange={(value) => setTab(value as Tab)}>
        <TabsList>
          <TabsTrigger value="receipts" data-testid="documents-control-tab-receipts">
            Прийнято без документів
          </TabsTrigger>
          <TabsTrigger value="invoices" data-testid="documents-control-tab-invoices">
            Документи без товару
          </TabsTrigger>
        </TabsList>

        <div className="mt-3 flex flex-wrap items-center gap-2 rounded-[6px] border border-gray-200 bg-white p-3">
          <FacetedFilter
            title="Постачальник"
            className={cn(FILTER_CONTROL_CLASS, 'w-56 justify-start')}
            testIdPrefix="documents-control-filter-supplier"
            options={toOptions(suppliers)}
            value={supplierIds}
            onValueChange={setSupplierIds}
          />
          {tab === 'receipts' ? (
            <FacetedFilter
              title="Локація"
              className={cn(FILTER_CONTROL_CLASS, 'w-56 justify-start')}
              testIdPrefix="documents-control-filter-location"
              options={toOptions(locations)}
              value={locationIds}
              onValueChange={setLocationIds}
            />
          ) : (
            <FacetedFilter
              title="Служба"
              className={cn(FILTER_CONTROL_CLASS, 'w-56 justify-start')}
              testIdPrefix="documents-control-filter-service"
              options={toOptions(services)}
              value={serviceIds}
              onValueChange={setServiceIds}
            />
          )}
          <div className="w-64">
            <DateRangePicker
              data-testid="documents-control-filter-date"
              from={dateFrom}
              to={dateTo}
              onChange={(from, to) => {
                setDateFrom(from);
                setDateTo(to);
              }}
              placeholder="Дата"
              className={cn(FILTER_CONTROL_CLASS, 'w-full')}
            />
          </div>
          {hasFilters && (
            <Button
              data-testid="documents-control-filter-reset"
              variant="outline"
              size="icon"
              title="Скинути фільтри"
              onClick={() => {
                setSupplierIds([]);
                setLocationIds([]);
                setServiceIds([]);
                setDateFrom(undefined);
                setDateTo(undefined);
              }}
            >
              <FilterX className="h-4 w-4" />
            </Button>
          )}
        </div>

        <TabsContent value="receipts" className="mt-3">
          <ServerTable
            tableId="documents-control-receipts"
            columns={receiptColumns}
            getData={getReceipts}
            deps={[getReceipts, refreshKey]}
            getRowTestId={(row) =>
              `documents-control-receipt-row-${row.original.relocationId}-${row.original.batchId ?? row.original.equipmentId}`
            }
            emptyMessage={EMPTY}
          />
        </TabsContent>
        <TabsContent value="invoices" className="mt-3">
          <ServerTable
            tableId="documents-control-invoices"
            columns={invoiceColumns}
            getData={getInvoiceLines}
            deps={[getInvoiceLines]}
            getRowTestId={(row) => `documents-control-invoice-row-${row.original.lineId}`}
            emptyMessage="За цими умовами накладних, що чекають товар, немає."
          />
        </TabsContent>
      </Tabs>
      <ReceiptDocumentsDialog
        relocationId={entering}
        mode="enter"
        canMatch={canReconcile}
        onClose={closeEntering}
        onChanged={() => setRefreshKey((key) => key + 1)}
      />
    </div>
  );
}
