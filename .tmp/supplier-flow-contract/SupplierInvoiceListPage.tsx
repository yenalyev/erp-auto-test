import { useCallback, useEffect, useMemo, useState } from 'react';
import { useNavigate } from 'react-router';
import { type ColumnDef } from '@tanstack/react-table';
import { FilterX, PlusIcon } from 'lucide-react';
import { toast } from 'sonner';

import {
  supplierInvoicesApi,
  type SupplierInvoiceListItem,
  type SupplierInvoiceStatus,
} from '@/api/supplierInvoices';
import { ServerTable } from '@/components/server-table';
import { FacetedFilter } from '@/components/faceted-filter';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import { DateRangePicker } from '@/components/ui/date-range-picker';
import { PageHelp } from '@/components/help';
import { supplierInvoiceHelp } from '@/help/supplierInvoice';
import { useDebounce } from '@/hooks/use-debounce';
import { FILTER_CONTROL_CLASS } from '@/lib/filterStyles';
import { cn } from '@/lib/utils';
import type { SimpleResponse } from '@/types/api';
import { getServerErrorMessage } from '@/utils/apiError';
import { formatDateToUI } from '@/utils/dateTimeUtil';
import { InvoiceAttentionBadge, InvoiceStatusBadge } from './InvoiceStatusBadge';
import { INVOICE_STATUS_LABELS, matchedLabel } from './invoiceFormat';
import { SupplierInvoiceFormDialog } from './SupplierInvoiceFormDialog';
import { useCanCreateInvoice } from './useInvoicePermissions';

const STATUS_OPTIONS = (Object.keys(INVOICE_STATUS_LABELS) as SupplierInvoiceStatus[]).map(
  (status) => ({ value: status, label: INVOICE_STATUS_LABELS[status] })
);

const toOptions = (items: SimpleResponse[]) =>
  items.map((item) => ({ value: String(item.id), label: item.name }));

export function SupplierInvoiceListPage() {
  const navigate = useNavigate();
  const canCreate = useCanCreateInvoice();
  const [search, setSearch] = useState('');
  const debouncedSearch = useDebounce(search, 400);
  const [statuses, setStatuses] = useState<SupplierInvoiceStatus[]>([]);
  const [supplierIds, setSupplierIds] = useState<string[]>([]);
  const [serviceIds, setServiceIds] = useState<string[]>([]);
  const [dateFrom, setDateFrom] = useState<string | undefined>();
  const [dateTo, setDateTo] = useState<string | undefined>();
  const [suppliers, setSuppliers] = useState<SimpleResponse[]>([]);
  const [services, setServices] = useState<SimpleResponse[]>([]);
  const [creating, setCreating] = useState(false);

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

  const getData = useCallback(
    (page: number, size: number) =>
      supplierInvoicesApi.list({
        page,
        size,
        search: debouncedSearch.trim() || undefined,
        statuses: statuses.length ? statuses : undefined,
        supplierIds: supplierIds.length ? supplierIds.map(Number) : undefined,
        serviceIds: serviceIds.length ? serviceIds.map(Number) : undefined,
        dateFrom,
        dateTo,
      }),
    [debouncedSearch, statuses, supplierIds, serviceIds, dateFrom, dateTo]
  );

  const columns = useMemo<ColumnDef<SupplierInvoiceListItem>[]>(
    () => [
      {
        id: 'document',
        header: 'Документ',
        enableSorting: false,
        cell: ({ row }) => (
          <div className="flex flex-col">
            <span className="font-medium">{row.original.number}</span>
            <span className="text-xs text-muted-foreground">
              {formatDateToUI(row.original.documentDate)}
            </span>
          </div>
        ),
      },
      {
        id: 'supplier',
        header: 'Постачальник і служба',
        enableSorting: false,
        cell: ({ row }) => (
          <div className="flex flex-col">
            <span>{row.original.supplier.name}</span>
            <span className="text-xs text-muted-foreground">
              {row.original.services.map((service) => service.name).join(' · ') || '—'}
            </span>
          </div>
        ),
      },
      {
        id: 'matched',
        header: 'Зіставлено',
        enableSorting: false,
        cell: ({ row }) => <span className="text-sm">{matchedLabel(row.original)}</span>,
      },
      {
        id: 'status',
        header: 'Статус',
        enableSorting: false,
        cell: ({ row }) => (
          <div className="flex flex-col items-start gap-1">
            <InvoiceStatusBadge status={row.original.status} />
            {row.original.attention && <InvoiceAttentionBadge attention={row.original.attention} />}
          </div>
        ),
      },
      {
        id: 'actions',
        header: 'Дії',
        enableSorting: false,
        cell: ({ row }) => (
          <Button
            variant="outline"
            size="sm"
            data-testid={`supplier-invoice-row-${row.original.id}-open`}
            aria-label={`Відкрити накладну ${row.original.number}`}
            onClick={(event) => {
              event.stopPropagation();
              navigate(`/supplier-invoices/${row.original.id}`);
            }}
          >
            Відкрити накладну
          </Button>
        ),
      },
    ],
    [navigate]
  );

  const hasFilters =
    !!search ||
    statuses.length > 0 ||
    supplierIds.length > 0 ||
    serviceIds.length > 0 ||
    !!dateFrom;

  const resetFilters = () => {
    setSearch('');
    setStatuses([]);
    setSupplierIds([]);
    setServiceIds([]);
    setDateFrom(undefined);
    setDateTo(undefined);
  };

  return (
    <div className="space-y-4">
      <div className="flex items-center justify-between gap-2">
        <div>
          <h1 className="text-xl font-semibold">Накладні постачальників</h1>
          <p className="text-sm text-muted-foreground">Перелік документів і стан зіставлення</p>
        </div>
        <div className="flex items-center gap-2">
          <PageHelp content={supplierInvoiceHelp.list} testIdPrefix="supplier-invoice-list-help" />
          {canCreate && (
            <Button data-testid="supplier-invoice-list-create" onClick={() => setCreating(true)}>
              <PlusIcon className="mr-1 h-4 w-4" />
              Нова накладна
            </Button>
          )}
        </div>
      </div>

      <div className="flex flex-wrap items-center gap-2 rounded-[6px] border border-gray-200 bg-white p-3">
        <div className="w-64">
          <Input
            data-testid="supplier-invoice-list-search"
            placeholder="Номер або постачальник"
            value={search}
            onChange={(event) => setSearch(event.target.value)}
            className={cn(FILTER_CONTROL_CLASS, 'w-full')}
          />
        </div>
        <FacetedFilter
          title="Статус"
          className={cn(FILTER_CONTROL_CLASS, 'w-48 justify-start')}
          testIdPrefix="supplier-invoice-list-filter-status"
          options={STATUS_OPTIONS}
          value={statuses}
          onValueChange={setStatuses}
        />
        <FacetedFilter
          title="Постачальник"
          className={cn(FILTER_CONTROL_CLASS, 'w-56 justify-start')}
          testIdPrefix="supplier-invoice-list-filter-supplier"
          options={toOptions(suppliers)}
          value={supplierIds}
          onValueChange={setSupplierIds}
        />
        <FacetedFilter
          title="Служба"
          className={cn(FILTER_CONTROL_CLASS, 'w-56 justify-start')}
          testIdPrefix="supplier-invoice-list-filter-service"
          options={toOptions(services)}
          value={serviceIds}
          onValueChange={setServiceIds}
        />
        <div className="w-64">
          <DateRangePicker
            data-testid="supplier-invoice-list-filter-date"
            from={dateFrom}
            to={dateTo}
            onChange={(from, to) => {
              setDateFrom(from);
              setDateTo(to);
            }}
            placeholder="Дата документа"
            className={cn(FILTER_CONTROL_CLASS, 'w-full')}
          />
        </div>
        {hasFilters && (
          <Button
            data-testid="supplier-invoice-list-filter-reset"
            variant="outline"
            size="icon"
            title="Скинути фільтри"
            onClick={resetFilters}
          >
            <FilterX className="h-4 w-4" />
          </Button>
        )}
      </div>

      <ServerTable
        tableId="supplier-invoices"
        columns={columns}
        getData={getData}
        deps={[getData]}
        getRowTestId={(row) => `supplier-invoice-row-${row.original.id}`}
        onRowClick={(row) => navigate(`/supplier-invoices/${row.original.id}`)}
        emptyMessage="Накладних за цими умовами немає."
      />

      <SupplierInvoiceFormDialog
        open={creating}
        onOpenChange={setCreating}
        onSaved={(invoice) => navigate(`/supplier-invoices/${invoice.id}`)}
      />
    </div>
  );
}
