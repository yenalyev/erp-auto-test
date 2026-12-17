import React from 'react';
import axios from 'axios';
import { FileSpreadsheet, Loader2 } from 'lucide-react';
import { toast } from 'sonner';
import { type StorageSimpleResponse } from '@/types/api';
import { Button } from '@/components/ui/button';
import {
  relocationInvoiceImportApi,
  type InvoiceParseResponse,
} from '@/api/relocationInvoiceImport';
import { InvoiceImportDialog, type InvoiceImportResult } from './InvoiceImportDialog';

interface Props {
  recipientId: string;
  fromStorages: StorageSimpleResponse[];
  current: { number: string; date: string; description: string; fromStorageId: string };
  onApply: (result: InvoiceImportResult, parsed: InvoiceParseResponse) => void | Promise<void>;
}

const MAX_SIZE = 25 * 1024 * 1024;

function errorText(err: unknown): string {
  if (axios.isAxiosError(err)) {
    const message = err.response?.data?.errors?.[0]?.messages?.[0];
    if (message) return message;
  }
  return 'Не вдалося обробити файл';
}

export const InvoiceImportButton: React.FC<Props> = ({
  recipientId,
  fromStorages,
  current,
  onApply,
}) => {
  const inputRef = React.useRef<HTMLInputElement>(null);
  const [data, setData] = React.useState<InvoiceParseResponse | null>(null);
  const [open, setOpen] = React.useState(false);
  const [loading, setLoading] = React.useState(false);

  const handleFile = async (e: React.ChangeEvent<HTMLInputElement>) => {
    const picked = e.target.files?.[0];
    e.target.value = '';
    if (!picked) return;
    if (!/\.xlsx?$/i.test(picked.name)) {
      toast.error('Оберіть файл Excel (.xlsx або .xls)');
      return;
    }
    if (picked.size > MAX_SIZE) {
      toast.error('Файл занадто великий (макс. 25MB)');
      return;
    }
    try {
      setLoading(true);
      const parsed = await relocationInvoiceImportApi.parse(Number(recipientId), picked);
      setData(parsed);
      setOpen(true);
    } catch (err) {
      toast.error(errorText(err));
    } finally {
      setLoading(false);
    }
  };

  return (
    <>
      <input
        ref={inputRef}
        type="file"
        accept=".xlsx,.xls"
        className="hidden"
        data-testid="invoice-import-file"
        onChange={handleFile}
      />
      <Button
        type="button"
        variant="outline"
        disabled={loading || !recipientId}
        data-testid="invoice-import-open"
        onClick={() => inputRef.current?.click()}
      >
        {loading ? <Loader2 className="animate-spin" /> : <FileSpreadsheet />}
        Імпорт з Excel накладної
      </Button>
      <InvoiceImportDialog
        open={open}
        onOpenChange={setOpen}
        data={data}
        fromStorages={fromStorages}
        current={current}
        onApply={async (result) => {
          if (data) await onApply(result, data);
          setOpen(false);
        }}
      />
    </>
  );
};
