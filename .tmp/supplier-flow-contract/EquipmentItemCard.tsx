import { ProviderPicker } from './ProviderPicker';
import { useEffect, useRef, useState } from 'react';
import {
  BriefcaseIcon,
  ChevronDown,
  ChevronUp,
  Copy,
  Lock,
  MonitorIcon,
  PackageIcon,
  Trash2,
  UploadCloud,
  X,
} from 'lucide-react';
import { toast } from 'sonner';
import { Button } from '@/components/ui/button';
import { Card, CardContent, CardHeader } from '@/components/ui/card';
import { Checkbox } from '@/components/ui/checkbox';
import { Input } from '@/components/ui/input';
import { Switch } from '@/components/ui/switch';
import { Label } from '@/components/ui/label';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import { Textarea } from '@/components/ui/textarea';
import { Tooltip, TooltipContent, TooltipTrigger } from '@/components/ui/tooltip';
import { FieldHint } from '@/components/help';
import { LocationPersonPicker } from '@/components/LocationPersonPicker';
import {
  EquipmentCategoryParameterType,
  type EquipmentCategoryResponse,
  type EquipmentSuggestionResponse,
} from '@/types/api';
import type { KitSpecification } from '@/api/equipmentKitSpecification';
import type { EquipmentItemState } from '../hooks/useEquipmentCreate';
import { KitCountStepper } from '../receipt/KitCountStepper';
import { KitReceiptSection } from '../receipt/KitReceiptSection';
import { type KitCardState, withTemplate } from '../receipt/kitReceiptState';
import { normalizeName, useKitNameConflict } from '../receipt/useKitNameConflict';
import { EquipmentKindHint } from './EquipmentKindHint';
import { EquipmentNameAutocomplete } from './EquipmentNameAutocomplete';
import { SerialNumberMatchHint } from './SerialNumberMatchHint';

interface Props {
  item: EquipmentItemState;
  index: number;
  isExpanded: boolean;
  categories: EquipmentCategoryResponse[];
  canAssign: boolean;
  storageId: number;
  // The name of the location when it is a service; null otherwise.
  serviceName: string | null;
  onToggle: () => void;
  onClone: () => void;
  onRemove: () => void;
  onUpdate: (updates: Partial<EquipmentItemState>) => void;
  onApplySuggestion: (suggestion: EquipmentSuggestionResponse) => void;
  onSetCategory: (categoryId: string) => void;
  onReceivedBack: () => void;
  // The kit part of the form. Without the feature the toggle is not shown.
  kitsEnabled: boolean;
  canChangeTemplates: boolean;
  templates: KitSpecification[];
  repeatedSerials: Set<string>;
  repeatedInventory: Set<string>;
  takenInventory: Set<string>;
  // Server errors by path, relative to the card.
  errors: Record<string, string>;
  onSetIsKit: (isKit: boolean) => void;
  onSetKit: (kit: KitCardState) => void;
  // Without a template the card becomes a «Без шаблону» kit of that name.
  onConvertToKit: (template: KitSpecification | null, name: string) => void;
  onInventoryCheck: (values: string[]) => void;
  onTemplatesChanged: () => void;
  onTemplateChanged: (templateId: number, saved: KitSpecification | null) => void;
}

export function EquipmentItemCard({
  item,
  index,
  isExpanded,
  categories,
  canAssign,
  storageId,
  serviceName,
  onToggle,
  onClone,
  onRemove,
  onUpdate,
  onApplySuggestion,
  onSetCategory,
  onReceivedBack,
  kitsEnabled,
  canChangeTemplates,
  templates,
  repeatedSerials,
  repeatedInventory,
  takenInventory,
  errors,
  onSetIsKit,
  onSetKit,
  onConvertToKit,
  onInventoryCheck,
  onTemplatesChanged,
  onTemplateChanged,
}: Readonly<Props>) {
  const fileInputRef = useRef<HTMLInputElement>(null);
  const [previewUrl, setPreviewUrl] = useState<string | null>(() =>
    item.imageFile ? URL.createObjectURL(item.imageFile) : null
  );

  useEffect(
    () => () => {
      if (previewUrl?.startsWith('blob:')) URL.revokeObjectURL(previewUrl);
    },
    [previewUrl]
  );

  const multiple = item.noSerialNumber && Number(item.count) > 1;
  const templateLocked = item.isKit && item.kit.mode === 'template';
  const nameConflict = useKitNameConflict(item.name, kitsEnabled && !item.isKit);
  const kitCount = item.kit.kits.length;

  // A single unit cannot have the name of a kit: once the name is entered, the card becomes that kit.
  const [nameFocused, setNameFocused] = useState(false);
  useEffect(() => {
    if (!nameConflict || nameFocused) return;
    if (nameConflict.specificationId == null) {
      // No active template has this name: the kit is received without one.
      onConvertToKit(null, nameConflict.name);
      return;
    }
    const template = templates.find((t) => t.id === nameConflict.specificationId);
    if (template) onConvertToKit(template, template.name);
  }, [nameConflict, nameFocused, templates, onConvertToKit]);

  // A kit card with no choice yet takes the template that has the entered name.
  useEffect(() => {
    if (!item.isKit || item.kit.mode !== 'unset' || nameFocused) return;
    const name = normalizeName(item.name);
    const template = templates.find((t) => normalizeName(t.name) === name);
    if (!template) return;
    onSetKit(withTemplate(template, Math.max(item.kit.kits.length, 1), categories));
    onUpdate({ name: template.name });
  }, [item.isKit, item.kit, item.name, nameFocused, templates, categories, onSetKit, onUpdate]);

  const selectedCategory = categories.find((c) => String(c.id) === item.categoryId) ?? null;

  const handleFileChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0];
    if (!file) return;
    const ext = file.name.split('.').pop()?.toLowerCase();
    if (
      !['image/jpeg', 'image/jpg', 'image/png'].includes(file.type) &&
      !['jpg', 'jpeg', 'png'].includes(ext ?? '')
    ) {
      toast.error('Допустимі формати: JPG, JPEG, PNG.');
      e.target.value = '';
      return;
    }
    if (file.size > 5 * 1024 * 1024) {
      toast.error('Максимальний розмір файлу — 5 МБ.');
      e.target.value = '';
      return;
    }
    const url = URL.createObjectURL(file);
    setPreviewUrl(url);
    onUpdate({ imageFile: file });
  };

  const handleRemoveImage = () => {
    setPreviewUrl(null);
    onUpdate({ imageFile: null });
    if (fileInputRef.current) fileInputRef.current.value = '';
  };

  return (
    <Card id={`equipment-item-${item.id}`} className="overflow-hidden pt-1">
      <CardHeader
        onClick={onToggle}
        className={`[.border-b]:pb-1 cursor-pointer transition-colors ${isExpanded ? 'border-b' : ''}`}
      >
        <div className="flex items-start justify-between">
          <div className="flex items-start gap-3 mt-1">
            {item.isKit ? (
              <PackageIcon className="mt-0.5 h-5 w-5 text-primary" />
            ) : (
              <MonitorIcon className="mt-0.5 h-5 w-5 text-primary" />
            )}
            <div>
              <h3 className="text-base font-semibold">
                <span className="mr-2 text-muted-foreground">{index + 1}.</span>
                {item.name || 'Нова позиція...'}
                {item.isKit && (
                  <span
                    className="ml-3 rounded-full bg-indigo-50 px-2.5 py-0.5 align-middle text-xs font-semibold text-indigo-800"
                    data-testid={`equipment-create-item-${item.id}-kit-badge`}
                  >
                    Комплект{kitCount > 1 ? ` ×${kitCount}` : ''}
                  </span>
                )}
              </h3>
              {!isExpanded && !item.isKit && selectedCategory && (
                <div className="mt-1 text-sm text-muted-foreground">{selectedCategory.name}</div>
              )}
            </div>
          </div>
          <div className="flex items-center gap-2">
            <Button
              type="button"
              variant="ghost"
              size="icon"
              title="Копіювати"
              data-testid={`equipment-create-item-${item.id}-clone`}
              onClick={(e) => {
                e.stopPropagation();
                onClone();
              }}
            >
              <Copy className="h-4 w-4" />
            </Button>
            <Button
              type="button"
              variant="ghost"
              size="icon"
              title="Видалити"
              data-testid={`equipment-create-item-${item.id}-delete`}
              onClick={(e) => {
                e.stopPropagation();
                onRemove();
              }}
            >
              <Trash2 className="h-4 w-4 text-destructive" />
            </Button>
            {isExpanded ? (
              <ChevronUp className="h-4 w-4 text-muted-foreground" />
            ) : (
              <ChevronDown className="h-4 w-4 text-muted-foreground" />
            )}
          </div>
        </div>
      </CardHeader>

      {isExpanded && (
        <CardContent className="space-y-6 animate-in fade-in slide-in-from-top-2">
          {item.importNote && (
            <p
              className="rounded-lg border border-blue-200 bg-blue-50 px-3 py-2 text-sm text-blue-900"
              data-testid={`equipment-create-item-${item.id}-import-note`}
            >
              {item.importNote}
            </p>
          )}
          <div className="flex flex-col gap-6 sm:flex-row sm:items-stretch">
            <div className="flex shrink-0 flex-col gap-2">
              <Label>Фото</Label>
              <div className="relative w-32 h-32">
                <button
                  type="button"
                  data-testid={`equipment-create-item-${item.id}-image-upload`}
                  className="absolute inset-0 w-full h-full border-2 border-dashed border-border rounded-xl flex items-center justify-center bg-muted hover:bg-muted/80 transition-all overflow-hidden"
                  onClick={() => fileInputRef.current?.click()}
                >
                  {previewUrl ? (
                    <img src={previewUrl} alt="Preview" className="w-full h-full object-cover" />
                  ) : (
                    <div className="text-center p-2">
                      <UploadCloud className="w-8 h-8 text-muted-foreground mx-auto" />
                      <span className="text-[10px] text-muted-foreground font-medium">
                        Завантажити
                      </span>
                    </div>
                  )}
                </button>
                {previewUrl && (
                  <Button
                    type="button"
                    variant="secondary"
                    size="icon"
                    title="Видалити фото"
                    data-testid={`equipment-create-item-${item.id}-image-remove`}
                    className="absolute top-1 right-1 h-6 w-6 rounded-full text-red-600 shadow"
                    onClick={handleRemoveImage}
                  >
                    <X className="h-3.5 w-3.5" />
                  </Button>
                )}
                <input
                  type="file"
                  ref={fileInputRef}
                  className="hidden"
                  accept=".jpg,.jpeg,.png,image/jpeg,image/png"
                  onChange={handleFileChange}
                />
              </div>
            </div>

            <div className="grid flex-1 grid-cols-1 sm:grid-cols-2 gap-4">
              <div
                className={item.isKit ? 'sm:col-span-2' : undefined}
                onFocus={() => setNameFocused(true)}
                onBlur={(e) => {
                  if (!e.currentTarget.contains(e.relatedTarget)) setNameFocused(false);
                }}
              >
                <Label required className="mb-1">
                  {item.isKit ? 'Назва комплекту' : 'Назва'}
                  {templateLocked && (
                    <span className="ml-2 inline-flex items-center gap-1 text-xs font-medium text-muted-foreground">
                      <Lock className="h-3 w-3" />з шаблону
                    </span>
                  )}
                </Label>
                <EquipmentNameAutocomplete
                  value={item.name}
                  includeKits={kitsEnabled && !item.isKit}
                  disabled={templateLocked}
                  data-testid={`equipment-create-item-${item.id}-name`}
                  onChange={(value) => onUpdate({ name: value })}
                  onSelect={(suggestion) => {
                    if (suggestion.kind !== 'KIT') {
                      onApplySuggestion(suggestion);
                      return;
                    }
                    if (suggestion.specificationId == null) {
                      onConvertToKit(null, suggestion.name);
                      return;
                    }
                    const template = templates.find((t) => t.id === suggestion.specificationId);
                    if (template) onConvertToKit(template, template.name);
                  }}
                />
                {errors.name && (
                  <div
                    role="alert"
                    className="mt-1 text-xs text-destructive"
                    data-testid={`equipment-create-item-${item.id}-name-error`}
                  >
                    {errors.name}
                  </div>
                )}
              </div>
              {!item.isKit && (
                <div>
                  <Label className="mb-1">Інвентарний номер</Label>
                  <Tooltip>
                    <TooltipTrigger asChild>
                      <span className="block">
                        <Input
                          value={item.inventoryNumber}
                          disabled={multiple}
                          onChange={(e) => onUpdate({ inventoryNumber: e.target.value })}
                          placeholder="Згенерується автоматично"
                        />
                      </span>
                    </TooltipTrigger>
                    {multiple && (
                      <TooltipContent>
                        Для групи майна інвентарні номера генеруються автоматично
                      </TooltipContent>
                    )}
                  </Tooltip>
                </div>
              )}
              <ProviderPicker
                className="sm:col-span-2"
                value={item.provider}
                error={errors.provider}
                testIdPrefix={`equipment-create-item-${item.id}`}
                onChange={(provider) => onUpdate({ provider })}
              />
              {kitsEnabled && (
                <div
                  className="flex flex-wrap items-center gap-3 rounded-lg border bg-muted/30 px-3.5 py-2.5 sm:col-span-2"
                  data-testid={`equipment-create-item-${item.id}-kit-toggle-row`}
                >
                  <Switch
                    checked={item.isKit}
                    aria-label="Це комплект"
                    data-testid={`equipment-create-item-${item.id}-kit-toggle`}
                    onCheckedChange={onSetIsKit}
                  />
                  <div className="flex flex-col">
                    <span className="text-sm font-semibold">Це комплект</span>
                    <span className="text-xs text-muted-foreground">
                      Кілька складових (антена, роутер, кабель…) під одним інвентарним номером
                    </span>
                  </div>
                  {item.isKit && (
                    <div className="ml-auto">
                      <KitCountStepper
                        card={item.kit}
                        onChange={onSetKit}
                        testId={`equipment-create-item-${item.id}-kit-count`}
                      />
                    </div>
                  )}
                </div>
              )}
              <EquipmentKindHint />
              {!item.isKit && (
                <>
                  <div>
                    <Label required={!item.noSerialNumber} className="mb-1">
                      Серійний номер
                    </Label>
                    {!item.noSerialNumber && (
                      <Input
                        value={item.serialNumber}
                        onChange={(e) => onUpdate({ serialNumber: e.target.value })}
                      />
                    )}
                    {!item.noSerialNumber && (
                      <SerialNumberMatchHint
                        serialNumber={item.serialNumber}
                        storageId={storageId}
                        onReceivedBack={onReceivedBack}
                      />
                    )}
                    <div className="mt-2 flex items-center space-x-2">
                      <Checkbox
                        id={`no-serial-${item.id}`}
                        checked={item.noSerialNumber}
                        onCheckedChange={(checked) => {
                          const next = !!checked;
                          onUpdate({
                            noSerialNumber: next,
                            ...(next ? { serialNumber: '' } : { count: '1' }),
                          });
                        }}
                      />
                      <Label htmlFor={`no-serial-${item.id}`}>Без серійного номера</Label>
                    </div>
                  </div>
                  <div className="grid grid-cols-[6rem_1fr] gap-4">
                    <div>
                      <Label required className="mb-1">
                        Кількість
                        {!item.noSerialNumber && (
                          <FieldHint
                            text="Доступно при внесенні без серійного номера"
                            className="ml-1.5"
                            data-testid={`equipment-create-item-${item.id}-hint-count`}
                          />
                        )}
                      </Label>
                      <Input
                        type="number"
                        min={1}
                        step={1}
                        inputMode="numeric"
                        disabled={!item.noSerialNumber}
                        value={item.noSerialNumber ? item.count : '1'}
                        onChange={(e) => {
                          const value = e.target.value;
                          onUpdate(
                            Number(value) > 1
                              ? { count: value, inventoryNumber: '' }
                              : { count: value }
                          );
                        }}
                        onBlur={() => {
                          const n = Number(item.count);
                          if (!item.count || !Number.isInteger(n) || n < 1) {
                            onUpdate({ count: '1' });
                          }
                        }}
                        data-testid={`equipment-create-item-${item.id}-count`}
                      />
                    </div>
                    <div>
                      <Label required className="mb-1">
                        Категорія
                      </Label>
                      <Select value={item.categoryId} onValueChange={onSetCategory}>
                        <SelectTrigger className="w-full">
                          <SelectValue placeholder="Оберіть категорію" />
                        </SelectTrigger>
                        <SelectContent>
                          {categories.map((c) => (
                            <SelectItem key={c.id} value={String(c.id)}>
                              {c.name}
                            </SelectItem>
                          ))}
                        </SelectContent>
                      </Select>
                    </div>
                  </div>
                </>
              )}
              <div className="sm:col-span-2">
                <Label className="mb-1" htmlFor={`accounting-name-${item.id}`}>
                  Назва в накладній
                </Label>
                <Input
                  id={`accounting-name-${item.id}`}
                  value={item.accountingName}
                  placeholder="Назва з накладної"
                  data-testid={`equipment-create-item-${item.id}-accounting-name`}
                  onChange={(e) => onUpdate({ accountingName: e.target.value })}
                />
                {item.isKit && item.kit.kits.length > 1 && (
                  <p className="mt-1 text-xs text-muted-foreground">
                    Однакова для всіх комплектів цієї позиції.
                  </p>
                )}
              </div>
            </div>
          </div>

          {!item.isKit &&
            Object.entries(errors)
              .filter(([path]) => path !== 'name')
              .map(([path, message]) => (
                <p
                  key={path}
                  className="text-xs text-destructive"
                  data-testid={`equipment-create-item-${item.id}-error-${path}`}
                >
                  {message}
                </p>
              ))}

          {item.isKit && (
            <KitReceiptSection
              itemId={item.id}
              name={item.name}
              card={item.kit}
              templates={templates}
              categories={categories}
              canChangeTemplates={canChangeTemplates}
              repeatedSerials={repeatedSerials}
              repeatedInventory={repeatedInventory}
              takenInventory={takenInventory}
              errors={errors}
              onChange={onSetKit}
              onNameChange={(name) => onUpdate({ name })}
              onTemplatesChanged={onTemplatesChanged}
              onTemplateChanged={onTemplateChanged}
              onInventoryCheck={onInventoryCheck}
            />
          )}

          {!item.isKit && selectedCategory && selectedCategory.parameters.length > 0 && (
            <div className="space-y-3 border-t pt-4">
              <div className="text-sm font-semibold text-foreground">
                Характеристики категорії «{selectedCategory.name}»
              </div>
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                {selectedCategory.parameters.map((param) => {
                  const value = item.parameters[param.name] ?? '';
                  if (param.type === EquipmentCategoryParameterType.ENUM) {
                    return (
                      <div key={param.name}>
                        <Label className="mb-1">{param.name}</Label>
                        <Select
                          value={value}
                          onValueChange={(v) =>
                            onUpdate({ parameters: { ...item.parameters, [param.name]: v } })
                          }
                        >
                          <SelectTrigger className="w-full">
                            <SelectValue placeholder="Оберіть значення" />
                          </SelectTrigger>
                          <SelectContent>
                            {(param.options ?? []).map((opt) => (
                              <SelectItem key={opt} value={opt}>
                                {opt}
                              </SelectItem>
                            ))}
                          </SelectContent>
                        </Select>
                      </div>
                    );
                  }
                  return (
                    <div key={param.name}>
                      <Label className="mb-1">{param.name}</Label>
                      <Input
                        value={value}
                        onChange={(e) =>
                          onUpdate({
                            parameters: { ...item.parameters, [param.name]: e.target.value },
                          })
                        }
                      />
                    </div>
                  );
                })}
              </div>
            </div>
          )}

          <div>
            <Label className="mb-1">Опис</Label>
            <Textarea
              value={item.description}
              onChange={(e) => onUpdate({ description: e.target.value })}
              rows={2}
            />
          </div>

          {(canAssign || serviceName != null) && (
            <div className="space-y-3 border-t pt-4">
              <div className="text-sm font-semibold text-foreground">Закріплення</div>
              <div className="grid gap-4 sm:grid-cols-2">
                {canAssign && (
                  <div className="flex flex-col justify-between gap-1.5">
                    <p className="text-xs text-muted-foreground">
                      Кому одразу видати {item.isKit ? 'комплект' : 'майно'}.
                    </p>
                    <LocationPersonPicker
                      storageId={storageId}
                      selectedId={item.assigneeId}
                      onSelect={(id) => onUpdate({ assigneeId: id })}
                      data-testid={`equipment-item-${index}-assignee`}
                    />
                  </div>
                )}
                {serviceName != null && (
                  <div className="flex flex-col justify-between gap-1.5">
                    <p className="text-xs text-muted-foreground">
                      Служба стане власником {item.isKit ? 'комплекту та його частин' : 'майна'}.
                      Змінити на іншу службу потім може лише адміністратор.
                    </p>
                    <Select
                      value={item.toService ? 'service' : 'none'}
                      onValueChange={(value) => onUpdate({ toService: value === 'service' })}
                    >
                      <SelectTrigger
                        aria-label="Служба"
                        className="w-full"
                        data-testid={`equipment-item-${index}-service`}
                      >
                        <SelectValue />
                      </SelectTrigger>
                      <SelectContent>
                        <SelectItem
                          value="none"
                          data-testid={`equipment-item-${index}-service-none`}
                        >
                          <span className="text-muted-foreground">Без служби</span>
                        </SelectItem>
                        <SelectItem
                          value="service"
                          data-testid={`equipment-item-${index}-service-own`}
                        >
                          <BriefcaseIcon className="h-4 w-4 text-muted-foreground" />
                          {serviceName}
                        </SelectItem>
                      </SelectContent>
                    </Select>
                  </div>
                )}
              </div>
            </div>
          )}
        </CardContent>
      )}
    </Card>
  );
}
