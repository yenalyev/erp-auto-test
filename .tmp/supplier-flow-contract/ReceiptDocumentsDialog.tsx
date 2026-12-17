import { useEffect, useMemo, useRef, useState } from 'react';
import { Link, useNavigate } from 'react-router';
import { Loader2, Plus } from 'lucide-react';
import { toast } from 'sonner';

import type { KitPendingPart } from '@/api/equipmentKit';
import {
  supplierInvoicesApi,
  type ReceiptDocumentsDetail,
  type ReceiptDocumentsKitPart,
  type ReceiptDocumentsLine,
  type ReceiptDocumentsLineLink,
  type ReceiptOpenInvoice,
  type ReceiptOpenInvoiceLine,
  type SupplierInvoiceLine,
  type SupplierInvoiceResponse,
} from '@/api/supplierInvoices';
import { Badge } from '@/components/ui/badge';
import { Button } from '@/components/ui/button';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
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
import { STATUS_BADGE } from '@/lib/statusBadge';
import { ENTITIES } from '@/constants/constants';
import { useLocationPermissions } from '@/hooks/useLocationPermissions';
import { KitPendingPartDialog } from '@/pages/equipment/components/KitPendingPartDialog';
import { getServerErrorMessage } from '@/utils/apiError';
import { formatDateToUI } from '@/utils/dateTimeUtil';
import { InvoicePreviewDialog } from './InvoicePreviewDialog';
import { InvoiceStatusBadge } from './InvoiceStatusBadge';
import { ReceiptDocumentsBadge } from './ReceiptDocumentsBadge';
import { formatAmount, receiptLabel, withUnit } from './invoiceFormat';
import { SupplierInvoiceFormDialog, type InvoicePrefill } from './SupplierInvoiceFormDialog';
import { SupplierInvoiceMatchDialog } from './SupplierInvoiceMatchDialog';

export type ReceiptDocumentsMode = 'details' | 'enter' | 'match';

interface Props {
  relocationId: number | null;
  mode: ReceiptDocumentsMode;
  canMatch: (recipientId: number) => boolean;
  onClose: () => void;
  onChanged: () => void;
}

interface MatchTarget {
  invoiceId: number;
  invoiceTitle: string;
  line: SupplierInvoiceLine;
}

const asInvoiceLine = (line: ReceiptOpenInvoiceLine, unit: string | null): SupplierInvoiceLine => ({
  id: line.lineId,
  position: 0,
  kind: line.kind,
  resourceId: line.resourceId,
  equipmentModelId: line.equipmentModelId,
  itemName: line.itemName,
  unit,
  accResourceId: null,
  amount: line.declared,
  unitPrice: null,
  matched: line.matched,
  matches: [],
  units: [],
});

function prefillOf(detail: ReceiptDocumentsDetail): InvoicePrefill {
  const lines = new Map<string, NonNullable<InvoicePrefill['lines']>[number]>();
  for (const line of detail.lines) {
    const open = line.received - line.covered;
    if (open <= 0) continue;
    const id = line.kind === 'RESOURCE' ? line.resourceId : line.equipmentModelId;
    if (id == null) continue;
    const key = `${line.kind}:${id}:${line.kind === 'RESOURCE' ? (line.accResourceId ?? '') : ''}`;
    const existing = lines.get(key);
    if (existing) {
      existing.amount += open;
      if (line.serialNumber) existing.serials = [...(existing.serials ?? []), line.serialNumber];
    } else {
      lines.set(key, {
        kind: line.kind,
        item: { id, name: line.itemName },
        amount: open,
        serials: line.serialNumber ? [line.serialNumber] : [],
        documentName: line.accResourceId,
        accResourceId: line.accResourceId,
      });
    }
  }
  return {
    supplier: detail.supplier,
    number: detail.invoiceNumber,
    sourceRelocationId: detail.relocationId,
    lines: [...lines.values()],
  };
}

export function ReceiptDocumentsDialog({
  relocationId,
  mode,
  canMatch,
  onClose,
  onChanged,
}: Props) {
  const navigate = useNavigate();
  const loc = useLocationPermissions();
  const [detail, setDetail] = useState<{ id: number; data: ReceiptDocumentsDetail }>();
  const [view, setView] = useState<ReceiptDocumentsMode>(mode);
  const [matchTarget, setMatchTarget] = useState<MatchTarget | null>(null);
  const [previewId, setPreviewId] = useState<number | null>(null);
  const [partsOf, setPartsOf] = useState<{ kitId: number; parts: KitPendingPart[] } | null>(null);
  const [reloadKey, setReloadKey] = useState(0);
  const justEntered = useRef(false);

  useEffect(() => {
    if (relocationId == null) return;
    let cancelled = false;
    supplierInvoicesApi
      .receiptDocuments(relocationId)
      .then((data) => !cancelled && setDetail({ id: relocationId, data }))
      .catch((error) => {
        toast.error(getServerErrorMessage(error, 'Не вдалося завантажити документи надходження'));
        onClose();
      });
    return () => {
      cancelled = true;
    };
  }, [relocationId, onClose, reloadKey]);

  const [shownMode, setShownMode] = useState(mode);
  if (shownMode !== mode) {
    setShownMode(mode);
    setView(mode);
  }

  const data = detail && detail.id === relocationId ? detail.data : null;
  const prefill = useMemo(() => (data ? prefillOf(data) : null), [data]);
  const open = relocationId != null;
  const fullyCovered = data?.summary.status === 'COVERED';
  const linkedInvoices = useMemo(() => {
    const byId = new Map<number, ReceiptDocumentsLineLink>();
    data?.lines.forEach((line) => line.links.forEach((link) => byId.set(link.invoiceId, link)));
    return [...byId.values()];
  }, [data]);

  const unitOf = (line: ReceiptOpenInvoiceLine) =>
    data?.lines.find((receiptLine) =>
      line.kind === 'RESOURCE'
        ? receiptLine.resourceId === line.resourceId
        : receiptLine.equipmentModelId === line.equipmentModelId
    )?.unit ?? null;

  const pickLine = (invoice: ReceiptOpenInvoice, line: ReceiptOpenInvoiceLine) =>
    setMatchTarget({
      invoiceId: invoice.invoiceId,
      invoiceTitle: invoice.number,
      line: asInvoiceLine(line, unitOf(line)),
    });

  const onEntered = (invoice: SupplierInvoiceResponse) => {
    justEntered.current = true;
    onChanged();
    onClose();
    navigate(`/supplier-invoices/${invoice.id}`);
  };

  if (view === 'enter' && data) {
    return (
      <SupplierInvoiceFormDialog
        open={open}
        onOpenChange={(next) => !next && !justEntered.current && onClose()}
        prefill={prefill}
        onSaved={onEntered}
      />
    );
  }

  return (
    <>
      <Dialog open={open && !matchTarget} onOpenChange={(next) => !next && onClose()}>
        <DialogContent
          data-testid="receipt-documents-dialog"
          className="max-h-[90vh] max-w-4xl overflow-y-auto"
        >
          <DialogHeader>
            <DialogTitle className="flex flex-wrap items-center gap-2">
              {view === 'match' ? 'Зіставити з наявною накладною' : 'Документи надходження'}
              {relocationId != null && ` ${receiptLabel(relocationId)}`}
              {data && view !== 'match' && <ReceiptDocumentsBadge documents={data.summary} />}
            </DialogTitle>
            {data && (
              <DialogDescription>
                {data.supplier.name} · {data.recipient.name}
                {data.date && ` · ${formatDateToUI(data.date)}`}
                {data.invoiceNumber && ` · № накладної ${data.invoiceNumber}`}
              </DialogDescription>
            )}
          </DialogHeader>

          {!data ? (
            <div className="flex justify-center p-8">
              <Loader2 className="h-6 w-6 animate-spin text-muted-foreground" />
            </div>
          ) : view === 'match' ? (
            data.openInvoices.length === 0 ? (
              <p
                className="py-4 text-sm text-muted-foreground"
                data-testid="receipt-documents-no-invoices"
              >
                Поки немає накладної цього постачальника з відповідною непокритою позицією.
              </p>
            ) : (
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead>Накладна</TableHead>
                    <TableHead>Позиція</TableHead>
                    <TableHead className="text-right">Зіставлено</TableHead>
                    <TableHead className="w-28" />
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {data.openInvoices.flatMap((invoice) =>
                    invoice.lines.map((line) => (
                      <TableRow
                        key={line.lineId}
                        data-testid={`receipt-documents-open-line-${line.lineId}`}
                      >
                        <TableCell>
                          <div className="font-medium">{invoice.number}</div>
                          <div className="text-xs text-muted-foreground">
                            {formatDateToUI(invoice.documentDate)}
                          </div>
                        </TableCell>
                        <TableCell>{line.itemName}</TableCell>
                        <TableCell className="text-right">
                          {withUnit(line.matched, unitOf(line))} із{' '}
                          {withUnit(line.declared, unitOf(line))}
                        </TableCell>
                        <TableCell className="text-right">
                          <Button
                            data-testid={`receipt-documents-open-line-${line.lineId}-pick`}
                            size="sm"
                            variant="outline"
                            onClick={() => pickLine(invoice, line)}
                          >
                            Перейти до зіставлення
                          </Button>
                        </TableCell>
                      </TableRow>
                    ))
                  )}
                </TableBody>
              </Table>
            )
          ) : (
            <div className="grid gap-4 md:grid-cols-[1fr_16rem]">
              <Card>
                <CardHeader>
                  <CardTitle>Фактично прийнято</CardTitle>
                </CardHeader>
                <CardContent className="divide-y">
                  {data.lines.map((line, index) => (
                    <ReceiptLineView
                      key={`${line.batchId ?? line.equipmentId}-${index}`}
                      line={line}
                      relocationId={data.relocationId}
                      canReceiveParts={
                        loc.canUpdate(ENTITIES.EQUIPMENT, data.recipient.id) &&
                        loc.canCreate(ENTITIES.EQUIPMENT, data.recipient.id)
                      }
                      onReceiveParts={(kitId, parts) => setPartsOf({ kitId, parts })}
                    />
                  ))}
                </CardContent>
              </Card>
              <Card>
                <CardHeader>
                  <CardTitle>Пов’язані накладні</CardTitle>
                </CardHeader>
                <CardContent className="space-y-2">
                  {linkedInvoices.length === 0 ? (
                    <p className="text-sm text-muted-foreground">Зв’язків поки немає.</p>
                  ) : (
                    linkedInvoices.map((link) => (
                      <div key={link.invoiceId} className="flex items-center justify-between gap-2">
                        <button
                          type="button"
                          data-testid={`receipt-documents-invoice-${link.invoiceId}`}
                          className="text-sm text-blue-600 hover:underline"
                          onClick={() => setPreviewId(link.invoiceId)}
                        >
                          {link.number}
                        </button>
                        <InvoiceStatusBadge status={link.status} />
                      </div>
                    ))
                  )}
                </CardContent>
              </Card>
            </div>
          )}

          <DialogFooter className="border-t pt-3">
            {view === 'match' ? (
              <Button
                data-testid="receipt-documents-back"
                variant="outline"
                onClick={() => setView('details')}
              >
                Назад
              </Button>
            ) : (
              data &&
              canMatch(data.recipient.id) &&
              !fullyCovered && (
                <>
                  <Button
                    data-testid="receipt-documents-to-match"
                    variant="outline"
                    onClick={() => setView('match')}
                  >
                    Зіставити з наявною накладною
                  </Button>
                  <Button data-testid="receipt-documents-to-enter" onClick={() => setView('enter')}>
                    Внести накладну
                  </Button>
                </>
              )
            )}
          </DialogFooter>
        </DialogContent>
      </Dialog>
      <SupplierInvoiceMatchDialog
        open={!!matchTarget}
        onOpenChange={(next) => {
          if (!next) {
            setMatchTarget(null);
            onClose();
          }
        }}
        invoiceId={matchTarget?.invoiceId ?? 0}
        invoiceTitle={matchTarget?.invoiceTitle ?? ''}
        line={matchTarget?.line ?? null}
        focusRelocationId={relocationId}
        onMatched={onChanged}
      />
      <InvoicePreviewDialog
        invoiceId={previewId}
        onOpenChange={(next) => !next && setPreviewId(null)}
      />
      {partsOf && (
        <KitPendingPartDialog
          kitId={partsOf.kitId}
          pendingParts={partsOf.parts}
          open
          onOpenChange={(next) => !next && setPartsOf(null)}
          onReceived={() => {
            setPartsOf(null);
            setReloadKey((key) => key + 1);
            onChanged();
          }}
        />
      )}
    </>
  );
}

const KIT_PART_STATE = {
  received: { label: 'Прийнято', className: STATUS_BADGE.green },
  pending: { label: 'Очікується', className: STATUS_BADGE.amber },
  cancelled: { label: 'Не очікується', className: STATUS_BADGE.slate },
};

const kitPartState = (part: ReceiptDocumentsKitPart): keyof typeof KIT_PART_STATE =>
  part.received ? 'received' : part.cancelled ? 'cancelled' : 'pending';

function ReceiptLineView({
  line,
  relocationId,
  canReceiveParts,
  onReceiveParts,
}: {
  line: ReceiptDocumentsLine;
  relocationId: number;
  canReceiveParts: boolean;
  onReceiveParts: (kitId: number, parts: KitPendingPart[]) => void;
}) {
  const covered = line.covered >= line.received;
  const pending = (line.kit?.parts ?? []).filter((part) => !part.received && !part.cancelled);
  const testId = `receipt-documents-line-${line.batchId ?? line.equipmentId}`;
  return (
    <div data-testid={testId} className="space-y-2 py-3 first:pt-0 last:pb-0">
      <div className="flex flex-wrap items-start justify-between gap-2">
        <div className="min-w-0">
          <Link
            to={
              line.batchId
                ? `/supplier-documents/movement?batchId=${line.batchId}`
                : `/supplier-documents/movement?tab=equipment&relocationId=${relocationId}`
            }
            data-testid={`${testId}-movement`}
            className="font-medium text-blue-600 hover:underline"
          >
            {line.itemName}
          </Link>
          <p className="text-sm text-muted-foreground">
            {line.kind === 'RESOURCE' ? 'Ресурс' : line.kit ? 'Майно · комплект' : 'Майно'}
            {line.batchName ? ` · ${line.batchName}` : ''}
            {line.inventoryNumber ? ` · Інв. № ${line.inventoryNumber}` : ''}
            {line.serialNumber && line.serialNumber !== line.inventoryNumber
              ? ` · S/N ${line.serialNumber}`
              : ''}
            {` · ${withUnit(line.received, line.unit)}`}
          </p>
          {line.accResourceId && (
            <p className="text-sm text-muted-foreground">
              Бухгалтерська назва · {line.accResourceId}
            </p>
          )}
        </div>
        <div className="flex flex-wrap items-center gap-2">
          <Badge className={covered ? STATUS_BADGE.green : STATUS_BADGE.amber}>
            {formatAmount(line.covered)} з {formatAmount(line.received)} покрито
          </Badge>
          {pending.length > 0 && canReceiveParts && line.equipmentId && (
            <Button
              size="sm"
              data-testid={`${testId}-receive-part`}
              onClick={() =>
                onReceiveParts(
                  line.equipmentId as number,
                  pending.map((part) => ({
                    id: part.pendingPartId as number,
                    role: part.role ?? part.name,
                    name: part.name,
                    categoryId: null,
                    supplier: null,
                    receivedAt: null,
                    receivedEquipmentId: null,
                    receivedRelocationId: null,
                  }))
                )
              }
            >
              <Plus className="mr-1 h-4 w-4" />
              Прийняти складову
            </Button>
          )}
        </div>
      </div>
      {line.kit && (
        <div className="space-y-1">
          {line.kit.templateVersion != null && (
            <p className="text-sm text-muted-foreground">
              Шаблон{line.kit.templateName ? ` «${line.kit.templateName}»` : ''} · версія{' '}
              {line.kit.templateVersion}
            </p>
          )}
          {line.kit.parts.map((part, index) => (
            <div
              key={`${part.role}-${part.equipmentId ?? part.pendingPartId}-${index}`}
              className="flex items-center justify-between gap-2 text-sm"
            >
              <div className="min-w-0">
                <span>{part.role ?? part.name}</span>
                {(part.inventoryNumber || part.serialNumber) && (
                  <span className="text-xs text-muted-foreground">
                    {' · '}
                    {part.name}
                    {part.inventoryNumber ? ` · Інв. № ${part.inventoryNumber}` : ''}
                    {part.serialNumber ? ` · S/N ${part.serialNumber}` : ''}
                    {part.receivedAt ? ` · ${formatDateToUI(part.receivedAt)}` : ''}
                  </span>
                )}
              </div>
              <Badge className={KIT_PART_STATE[kitPartState(part)].className}>
                {KIT_PART_STATE[kitPartState(part)].label}
              </Badge>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
