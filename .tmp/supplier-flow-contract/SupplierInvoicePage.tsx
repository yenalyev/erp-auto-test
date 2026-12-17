import { useCallback, useEffect, useRef, useState } from 'react';
import { Link, useNavigate, useParams } from 'react-router';
import {
  ArrowLeft,
  Box,
  FileText,
  History,
  Link2,
  Loader2,
  Lock,
  Paperclip,
  Pencil,
  Plus,
  Search,
  Send,
  Trash2,
  XCircle,
} from 'lucide-react';
import { toast } from 'sonner';

import { equipmentKitApi, type KitPendingPart } from '@/api/equipmentKit';
import {
  supplierInvoicesApi,
  type SupplierInvoiceKitIssue,
  type SupplierInvoiceLine,
  type SupplierInvoiceResponse,
} from '@/api/supplierInvoices';
import { ConfirmDialog } from '@/components/confirm-dialog';
import { PageHelp } from '@/components/help';
import { Button } from '@/components/ui/button';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { Tooltip, TooltipContent, TooltipTrigger } from '@/components/ui/tooltip';
import { ENTITIES, OPTIONS } from '@/constants/constants';
import { usePermissions } from '@/contexts/PermissionsContext';
import { supplierInvoiceHelp } from '@/help/supplierInvoice';
import { KitPendingPartDialog } from '@/pages/equipment/components/KitPendingPartDialog';
import { getServerErrorMessage } from '@/utils/apiError';
import { formatDateToUI } from '@/utils/dateTimeUtil';
import { downloadFile } from '@/utils/downloadUtils';
import { InvoiceCandidatesDialog } from './InvoiceCandidatesDialog';
import { InvoiceIdentifyDialog } from './InvoiceIdentifyDialog';
import { InvoicePositionsDialog } from './InvoicePositionsDialog';
import { InvoiceAttentionBadge, InvoiceStatusBadge } from './InvoiceStatusBadge';
import {
  formatAmount,
  LINE_KIND_LABELS,
  outstandingOf,
  receiptLabel,
  withUnit,
} from './invoiceFormat';
import { ReceiptDocumentStatusBadge } from './ReceiptDocumentsBadge';
import { ReceiptDocumentsDialog } from './ReceiptDocumentsDialog';
import { useCanReconcile } from './useInvoicePermissions';
import { SupplierInvoiceFormDialog } from './SupplierInvoiceFormDialog';
import { SupplierInvoiceHistoryDialog } from './SupplierInvoiceHistoryDialog';
import { SupplierInvoiceMatchDialog } from './SupplierInvoiceMatchDialog';
import {
  SupplierInvoiceStatusDialogs,
  type InvoiceStatusAction,
} from './SupplierInvoiceStatusDialogs';

const ACCEPT = 'image/jpeg,image/png,application/pdf';

const CLOSE_HINTS: Record<string, string> = {
  NOT_READY: 'Закрити можна, коли всі позиції визначено й зіставлено, а комплекти повні',
  RECEIPT_ACCESS: 'Закриття потребує доступу до всіх пов’язаних надходжень',
};

interface MatchTarget {
  line: SupplierInvoiceLine;
  relocationId: number | null;
}

export function SupplierInvoicePage() {
  const { id } = useParams();
  const invoiceId = Number(id);
  const navigate = useNavigate();
  const { hasPermission } = usePermissions();
  const canReconcile = useCanReconcile();
  const [invoice, setInvoice] = useState<SupplierInvoiceResponse | null>(null);
  const [editing, setEditing] = useState(false);
  const [positions, setPositions] = useState<'edit' | 'add' | null>(null);
  const [historyOpen, setHistoryOpen] = useState(false);
  const [candidatesOpen, setCandidatesOpen] = useState(false);
  const [statusAction, setStatusAction] = useState<InvoiceStatusAction | null>(null);
  const [matchTarget, setMatchTarget] = useState<MatchTarget | null>(null);
  const [identifyLine, setIdentifyLine] = useState<SupplierInvoiceLine | null>(null);
  const [receiptId, setReceiptId] = useState<number | null>(null);
  const [kitParts, setKitParts] = useState<{ kitId: number; parts: KitPendingPart[] } | null>(null);
  const [deleting, setDeleting] = useState(false);
  const [busy, setBusy] = useState(false);
  const fileInputRef = useRef<HTMLInputElement>(null);

  const load = useCallback(() => {
    supplierInvoicesApi
      .get(invoiceId)
      .then(setInvoice)
      .catch((error) =>
        toast.error(getServerErrorMessage(error, 'Не вдалося завантажити накладну'))
      );
  }, [invoiceId]);

  useEffect(load, [load]);

  const closeReceipt = useCallback(() => setReceiptId(null), []);

  if (!invoice) {
    return (
      <Card>
        <CardContent className="flex min-h-48 items-center justify-center text-muted-foreground">
          <Loader2 className="h-8 w-8 animate-spin" />
        </CardContent>
      </Card>
    );
  }

  const can = (operation: SupplierInvoiceResponse['operations'][number]) =>
    invoice.operations.includes(operation);
  const open = invoice.status === 'DRAFT' || invoice.status === 'ENTERED';
  const canEditFiles = can('EDIT') && open;
  const progress =
    invoice.declared > 0 ? Math.min(100, (invoice.matched / invoice.declared) * 100) : 0;
  const closeHint = invoice.closeBlockedBy ? CLOSE_HINTS[invoice.closeBlockedBy] : null;
  const title = `${invoice.number} · ${invoice.supplier.name}`;
  const uncovered = invoice.lines.filter((line) => outstandingOf(line) > 0);
  const equipmentToReceive = uncovered.some(
    (line) => line.kind === 'EQUIPMENT' || (line.kind === 'UNKNOWN' && line.units.length > 0)
  );
  const resourcesToReceive = uncovered.some(
    (line) => line.kind === 'RESOURCE' || (line.kind === 'UNKNOWN' && line.units.length === 0)
  );
  const lineById = new Map(invoice.lines.map((line) => [line.id, line]));
  const canReceiveParts =
    hasPermission(ENTITIES.EQUIPMENT, null, OPTIONS.UPDATE) &&
    hasPermission(ENTITIES.EQUIPMENT, null, OPTIONS.CREATE);

  const act = async (work: () => Promise<SupplierInvoiceResponse>, success: string) => {
    setBusy(true);
    try {
      setInvoice(await work());
      toast.success(success);
    } catch (error) {
      toast.error(getServerErrorMessage(error, 'Дію не виконано'));
    } finally {
      setBusy(false);
    }
  };

  const unlink = async (matchId: number) => {
    setBusy(true);
    try {
      await supplierInvoicesApi.unlink(invoice.id, matchId);
      toast.success('Зв’язок розірвано');
      load();
    } catch (error) {
      toast.error(getServerErrorMessage(error, 'Не вдалося розірвати зв’язок'));
    } finally {
      setBusy(false);
    }
  };

  const remove = async () => {
    try {
      await supplierInvoicesApi.remove(invoice.id);
      toast.success('Чернетку видалено');
      navigate('/supplier-invoices');
    } catch (error) {
      toast.error(getServerErrorMessage(error, 'Не вдалося видалити чернетку'));
    }
  };

  const download = async (fileId: number, name: string) => {
    try {
      downloadFile(await supplierInvoicesApi.getFile(invoice.id, fileId), name);
    } catch (error) {
      toast.error(getServerErrorMessage(error, 'Не вдалося завантажити файл'));
    }
  };

  const openKitParts = async (issue: SupplierInvoiceKitIssue) => {
    try {
      const kit = await equipmentKitApi.getById(issue.kitId);
      setKitParts({
        kitId: kit.id,
        parts: kit.pendingParts.filter((part) => part.receivedAt == null),
      });
    } catch (error) {
      toast.error(getServerErrorMessage(error, 'Не вдалося завантажити комплект'));
    }
  };

  const addLine = () => (can('EDIT_LINES') ? setPositions('add') : setEditing(true));

  return (
    <div className="mx-auto flex w-full max-w-5xl min-w-0 flex-col gap-4 py-4">
      <div className="flex flex-wrap items-start justify-between gap-3">
        <div className="space-y-1">
          <Link
            to="/supplier-invoices"
            data-testid="supplier-invoice-back"
            className="flex items-center gap-1 text-sm text-muted-foreground hover:underline"
          >
            <ArrowLeft className="h-4 w-4" />
            Накладні
          </Link>
          <h1 className="flex items-center gap-2 text-xl font-semibold">
            Накладна {invoice.number}
            <InvoiceStatusBadge status={invoice.status} />
          </h1>
          <p className="text-sm text-muted-foreground">
            {invoice.supplier.name} · {formatDateToUI(invoice.documentDate)}
          </p>
        </div>
        <div className="flex flex-wrap items-center gap-2">
          <PageHelp content={supplierInvoiceHelp.card} testIdPrefix="supplier-invoice-help" />
          {open && equipmentToReceive && (
            <Button asChild variant="outline" data-testid="supplier-invoice-receive-equipment">
              <Link to={`/equipment/create?invoice=${invoice.id}`}>
                <Box className="mr-1 h-4 w-4" />
                Прийняти майно за накладною
              </Link>
            </Button>
          )}
          {open && resourcesToReceive && (
            <Button asChild variant="outline" data-testid="supplier-invoice-receive-resources">
              <Link to={`/relocation/create-input?invoice=${invoice.id}`}>
                <Box className="mr-1 h-4 w-4" />
                Прийняти ресурси за накладною
              </Link>
            </Button>
          )}
          {can('MATCH') && uncovered.length > 0 && (
            <Button
              data-testid="supplier-invoice-find-receipts"
              variant={invoice.status === 'DRAFT' ? 'default' : 'outline'}
              onClick={() => setCandidatesOpen(true)}
            >
              <Search className="mr-1 h-4 w-4" />
              Знайти надходження
            </Button>
          )}
          <Button
            data-testid="supplier-invoice-history"
            variant="outline"
            onClick={() => setHistoryOpen(true)}
          >
            <History className="mr-1 h-4 w-4" />
            Історія
          </Button>
          {can('EDIT') && (
            <Button
              data-testid="supplier-invoice-edit"
              variant="outline"
              onClick={() => setEditing(true)}
            >
              <Pencil className="mr-1 h-4 w-4" />
              Редагувати накладну
            </Button>
          )}
          {can('ENTER') && (
            <Button
              data-testid="supplier-invoice-enter"
              disabled={busy}
              onClick={() => act(() => supplierInvoicesApi.enter(invoice.id), 'Накладну внесено')}
            >
              <Send className="mr-1 h-4 w-4" />
              Внести накладну
            </Button>
          )}
          {can('CANCEL') && (
            <Button
              data-testid="supplier-invoice-cancel"
              variant="outline"
              className="text-destructive"
              onClick={() => setStatusAction('cancel')}
            >
              Скасувати
            </Button>
          )}
          {can('REOPEN') && (
            <Button
              data-testid="supplier-invoice-reopen"
              variant="outline"
              onClick={() => setStatusAction('reopen')}
            >
              Перевідкрити
            </Button>
          )}
          {can('DELETE') && (
            <Button
              data-testid="supplier-invoice-delete"
              variant="ghost"
              size="icon"
              title="Видалити чернетку"
              onClick={() => setDeleting(true)}
            >
              <Trash2 className="h-4 w-4 text-gray-500" />
            </Button>
          )}
        </div>
      </div>

      <Card>
        <CardContent className="grid gap-4 sm:grid-cols-3">
          <div className="space-y-1">
            <div className="text-xs text-muted-foreground">Служба</div>
            <div className="text-sm">
              {invoice.services.map((service) => service.name).join(', ') || '—'}
            </div>
          </div>
          <div className="space-y-1">
            <div className="text-xs text-muted-foreground">Документ</div>
            <div className="flex flex-wrap items-center gap-1">
              {invoice.files.length === 0 && (
                <span className="text-sm text-muted-foreground">—</span>
              )}
              {invoice.files.map((file) => (
                <span
                  key={file.id}
                  className="flex items-center gap-1 rounded-full bg-gray-100 px-2 py-0.5 text-xs"
                >
                  <button
                    type="button"
                    data-testid={`supplier-invoice-file-${file.id}`}
                    className="flex items-center gap-1 text-blue-600 hover:underline"
                    onClick={() => download(file.id, file.name)}
                  >
                    <FileText className="h-3.5 w-3.5" />
                    {file.name}
                  </button>
                  {canEditFiles && (
                    <button
                      type="button"
                      data-testid={`supplier-invoice-file-${file.id}-remove`}
                      title="Видалити файл"
                      onClick={() =>
                        act(
                          () => supplierInvoicesApi.deleteFile(invoice.id, file.id),
                          'Файл видалено'
                        )
                      }
                    >
                      <XCircle className="h-3.5 w-3.5 text-gray-500" />
                    </button>
                  )}
                </span>
              ))}
              {canEditFiles && (
                <>
                  <input
                    ref={fileInputRef}
                    data-testid="supplier-invoice-file-input"
                    type="file"
                    multiple
                    accept={ACCEPT}
                    className="hidden"
                    onChange={(event) => {
                      const picked = Array.from(event.target.files ?? []);
                      event.target.value = '';
                      if (picked.length) {
                        act(() => supplierInvoicesApi.addFiles(invoice.id, picked), 'Файл додано');
                      }
                    }}
                  />
                  <Button
                    data-testid="supplier-invoice-add-file"
                    variant="ghost"
                    size="sm"
                    onClick={() => fileInputRef.current?.click()}
                  >
                    <Paperclip className="mr-1 h-4 w-4" />
                    Додати скан
                  </Button>
                </>
              )}
            </div>
          </div>
          <div className="space-y-1">
            <div className="text-xs text-muted-foreground">Зіставлено</div>
            <div className="text-sm">
              {invoice.status === 'DRAFT' || invoice.status === 'CANCELLED'
                ? '—'
                : invoice.unit
                  ? `${formatAmount(invoice.matched)} із ${withUnit(invoice.declared, invoice.unit)}`
                  : `${invoice.lines.filter((line) => outstandingOf(line) === 0).length} із ${invoice.lines.length} поз.`}
            </div>
            <div className="h-2 w-full overflow-hidden rounded-full bg-gray-100">
              <div className="h-full bg-green-500" style={{ width: `${progress}%` }} />
            </div>
          </div>
          {invoice.sourceReceipt && (
            <div className="space-y-1">
              <div className="text-xs text-muted-foreground">Внесено з надходження</div>
              <div className="flex flex-wrap items-center gap-2 text-sm">
                <button
                  type="button"
                  data-testid="supplier-invoice-source-receipt"
                  className="text-blue-600 hover:underline"
                  onClick={() => setReceiptId(invoice.sourceReceipt?.relocationId ?? null)}
                >
                  {receiptLabel(invoice.sourceReceipt.relocationId)}
                </button>
                {invoice.sourceReceipt.documentStatus && (
                  <ReceiptDocumentStatusBadge status={invoice.sourceReceipt.documentStatus} />
                )}
              </div>
            </div>
          )}
          {invoice.comment && (
            <div className="space-y-1 sm:col-span-2">
              <div className="text-xs text-muted-foreground">Коментар</div>
              <div className="text-sm">{invoice.comment}</div>
            </div>
          )}
        </CardContent>
      </Card>

      <Card>
        <CardHeader className="flex flex-row items-center justify-between gap-2">
          <CardTitle>Позиції накладної</CardTitle>
          {(can('EDIT_LINES') || can('EDIT')) && (
            <div className="flex items-center gap-2">
              {can('EDIT_LINES') && (
                <Button
                  data-testid="supplier-invoice-edit-lines"
                  variant="outline"
                  size="sm"
                  onClick={() => setPositions('edit')}
                >
                  Редагувати позиції
                </Button>
              )}
              <Button data-testid="supplier-invoice-add-line" size="sm" onClick={addLine}>
                <Plus className="mr-1 h-4 w-4" />
                Додати позицію
              </Button>
            </div>
          )}
        </CardHeader>
        <CardContent>
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Товар</TableHead>
                <TableHead className="text-right">Заявлено</TableHead>
                <TableHead className="text-right">Зіставлено</TableHead>
                <TableHead>Надходження</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {invoice.lines.map((line) => (
                <LineRow
                  key={line.id}
                  line={line}
                  invoice={invoice}
                  busy={busy}
                  onOpenReceipt={setReceiptId}
                  onUnlink={unlink}
                  onMatch={() => setMatchTarget({ line, relocationId: null })}
                  onIdentify={() => setIdentifyLine(line)}
                />
              ))}
            </TableBody>
          </Table>
          {invoice.lines.some(
            (line) => line.matches.reduce((sum, match) => sum + match.amount, 0) < line.matched
          ) && (
            <p className="pt-2 text-xs text-muted-foreground">
              Пов’язані надходження в межах доступу.
            </p>
          )}
        </CardContent>
      </Card>

      {(invoice.status === 'ENTERED' || invoice.status === 'CLOSED') && (
        <Card data-testid="supplier-invoice-review">
          <CardHeader>
            <CardTitle>Перевірка закриття</CardTitle>
          </CardHeader>
          <CardContent className="space-y-3">
            {invoice.review.attention.map((entry) => (
              <div
                key={entry.kind}
                className="space-y-1"
                data-testid={`supplier-invoice-review-${entry.kind}`}
              >
                <InvoiceAttentionBadge attention={entry.kind} />
                {entry.lineIds.map((lineId) => {
                  const line = lineById.get(lineId);
                  return line ? (
                    <p key={lineId} className="text-sm text-muted-foreground">
                      {line.itemName} · до зіставлення {withUnit(outstandingOf(line), line.unit)}
                    </p>
                  ) : null;
                })}
                {entry.kind === 'KIT_INCOMPLETE' &&
                  invoice.review.incompleteKits.map((issue) => (
                    <p key={issue.kitId} className="text-sm text-muted-foreground">
                      {issue.serialNumber ?? issue.inventoryNumber} · бракує:{' '}
                      {issue.missingParts.join(', ')}.{' '}
                      {canReceiveParts && (
                        <button
                          type="button"
                          data-testid={`supplier-invoice-review-kit-${issue.kitId}-receive`}
                          className="text-blue-600 hover:underline"
                          onClick={() => openKitParts(issue)}
                        >
                          Прийняти складову
                        </button>
                      )}
                    </p>
                  ))}
              </div>
            ))}
            {invoice.review.ready && (
              <p className="text-sm" data-testid="supplier-invoice-review-ready">
                Усі рядки зіставлено. Комплектацію перевірено.
              </p>
            )}
            {invoice.status === 'ENTERED' && invoice.closeBlockedBy !== 'FORBIDDEN' && (
              <Tooltip>
                <TooltipTrigger asChild>
                  <span className="inline-block">
                    <Button
                      data-testid="supplier-invoice-close"
                      disabled={!can('CLOSE') || busy}
                      onClick={() => setStatusAction('close')}
                    >
                      <Lock className="mr-1 h-4 w-4" />
                      Закрити накладну
                    </Button>
                  </span>
                </TooltipTrigger>
                {closeHint && <TooltipContent>{closeHint}</TooltipContent>}
              </Tooltip>
            )}
            {invoice.status === 'CLOSED' && invoice.closeBlockedBy === 'RECEIPT_ACCESS' && (
              <p className="text-sm text-muted-foreground">{closeHint}</p>
            )}
          </CardContent>
        </Card>
      )}

      <SupplierInvoiceFormDialog
        open={editing}
        onOpenChange={setEditing}
        invoice={invoice}
        onSaved={setInvoice}
      />
      <InvoicePositionsDialog
        invoice={invoice}
        mode={positions}
        onOpenChange={(next) => !next && setPositions(null)}
        onSaved={setInvoice}
      />
      <SupplierInvoiceHistoryDialog
        open={historyOpen}
        onOpenChange={setHistoryOpen}
        invoiceId={invoice.id}
        title={title}
      />
      <SupplierInvoiceStatusDialogs
        action={statusAction}
        invoice={invoice}
        onOpenChange={(next) => !next && setStatusAction(null)}
        onDone={setInvoice}
        onBackToMatching={() => {
          const line = invoice.lines.find((candidate) => outstandingOf(candidate) > 0);
          if (line) setMatchTarget({ line, relocationId: null });
        }}
      />
      <InvoiceCandidatesDialog
        invoice={invoice}
        open={candidatesOpen && !matchTarget && !identifyLine}
        onOpenChange={setCandidatesOpen}
        onMatch={(line, relocationId) => setMatchTarget({ line, relocationId })}
        onIdentify={setIdentifyLine}
        onOpenReceipt={setReceiptId}
      />
      <SupplierInvoiceMatchDialog
        open={!!matchTarget}
        onOpenChange={(next) => !next && setMatchTarget(null)}
        invoiceId={invoice.id}
        invoiceTitle={invoice.number}
        line={matchTarget?.line ?? null}
        focusRelocationId={matchTarget?.relocationId}
        draft={invoice.status === 'DRAFT'}
        needsScan={invoice.files.length === 0 && !invoice.sourceReceipt}
        onMatched={load}
      />
      <InvoiceIdentifyDialog
        invoice={invoice}
        line={identifyLine}
        onOpenChange={(next) => !next && setIdentifyLine(null)}
        onDone={setInvoice}
      />
      <ReceiptDocumentsDialog
        relocationId={receiptId}
        mode="details"
        canMatch={canReconcile}
        onClose={closeReceipt}
        onChanged={load}
      />
      {kitParts && (
        <KitPendingPartDialog
          kitId={kitParts.kitId}
          pendingParts={kitParts.parts}
          open
          onOpenChange={(next) => !next && setKitParts(null)}
          onReceived={() => {
            setKitParts(null);
            load();
          }}
        />
      )}
      <ConfirmDialog
        open={deleting}
        onOpenChange={setDeleting}
        title="Видалити чернетку?"
        description={`${invoice.number} від ${formatDateToUI(invoice.documentDate)}`}
        confirmLabel="Видалити"
        destructive
        testId="supplier-invoice-delete-dialog"
        onConfirm={remove}
      />
    </div>
  );
}

interface LineRowProps {
  line: SupplierInvoiceLine;
  invoice: SupplierInvoiceResponse;
  busy: boolean;
  onOpenReceipt: (relocationId: number) => void;
  onUnlink: (matchId: number) => void;
  onMatch: () => void;
  onIdentify: () => void;
}

function LineRow({
  line,
  invoice,
  busy,
  onOpenReceipt,
  onUnlink,
  onMatch,
  onIdentify,
}: LineRowProps) {
  const can = (operation: SupplierInvoiceResponse['operations'][number]) =>
    invoice.operations.includes(operation);
  const matchable = invoice.status === 'DRAFT' || invoice.status === 'ENTERED';
  const unknown = line.kind === 'UNKNOWN';
  const outstanding = outstandingOf(line);
  const serials = line.units
    .map((unit) => unit.serialNumber ?? unit.inventoryNumber)
    .filter(Boolean)
    .join(', ');
  const showAccounting = !unknown && line.accResourceId && line.accResourceId !== line.itemName;

  return (
    <TableRow data-testid={`supplier-invoice-line-${line.id}`}>
      <TableCell>
        <div className="font-medium">{line.itemName}</div>
        <div className="text-xs text-muted-foreground">
          {LINE_KIND_LABELS[line.kind]}
          {line.unitPrice != null ? ` · ${formatAmount(line.unitPrice)} грн/од.` : ''}
        </div>
        {showAccounting && (
          <div className="text-xs text-muted-foreground">
            Бухгалтерська назва · {line.accResourceId}
          </div>
        )}
        {serials && <div className="text-xs text-muted-foreground">Серійні номери · {serials}</div>}
        {!unknown && matchable && can('IDENTIFY') && (
          <button
            type="button"
            data-testid={`supplier-invoice-line-${line.id}-change`}
            className="text-sm text-blue-600 hover:underline"
            onClick={onIdentify}
          >
            Змінити позицію
          </button>
        )}
      </TableCell>
      <TableCell className="text-right whitespace-nowrap">
        {withUnit(line.amount, line.unit)}
      </TableCell>
      <TableCell className="text-right whitespace-nowrap">
        {invoice.status === 'DRAFT' || invoice.status === 'CANCELLED'
          ? '—'
          : withUnit(line.matched, line.unit)}
      </TableCell>
      <TableCell>
        <div className="flex flex-col gap-1">
          {line.matches.map((match) => (
            <span key={match.id} className="flex flex-wrap items-center gap-2 text-sm">
              <button
                type="button"
                data-testid={`supplier-invoice-match-${match.id}-receipt`}
                className="text-blue-600 hover:underline"
                onClick={() => onOpenReceipt(match.relocationId)}
              >
                {receiptLabel(match.relocationId)}
              </button>
              <span className="text-muted-foreground">
                · {match.date ? formatDateToUI(match.date) : '—'} ·{' '}
                {match.inventoryNumber
                  ? `Інв. № ${match.inventoryNumber}`
                  : withUnit(match.amount, line.unit)}
              </span>
              {invoice.status === 'ENTERED' && can('MATCH') && (
                <button
                  type="button"
                  data-testid={`supplier-invoice-match-${match.id}-unlink`}
                  className="text-xs text-blue-600 hover:underline"
                  disabled={busy}
                  onClick={() => onUnlink(match.id)}
                >
                  Розірвати зв’язок
                </button>
              )}
            </span>
          ))}
          {line.matches.length === 0 && !(matchable && outstanding > 0) && (
            <span className="text-sm text-muted-foreground">—</span>
          )}
          {matchable && outstanding > 0 && unknown && can('IDENTIFY') && (
            <Button
              data-testid={`supplier-invoice-line-${line.id}-identify`}
              size="sm"
              variant="outline"
              className="self-start"
              onClick={onIdentify}
            >
              Визначити позицію
            </Button>
          )}
          {matchable && outstanding > 0 && !unknown && can('MATCH') && (
            <Button
              data-testid={`supplier-invoice-line-${line.id}-match`}
              size="sm"
              className="self-start"
              onClick={onMatch}
            >
              <Link2 className="mr-1 h-4 w-4" />
              Зіставити
            </Button>
          )}
        </div>
      </TableCell>
    </TableRow>
  );
}
