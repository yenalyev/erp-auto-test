# Отриманий контракт реалізації

Ревізія кожного уривка — forgejo/develop після успішного fetch цього виклику.

## ../tk-ui/src/types/api.ts

SHA: `5a59a6f972e75f7e4e5c1710197644422079fe25`. Рядки 1542–1565.

```
1542: }
1543: 
1544: export type EquipmentProvider =
1545:   | 'GOVERNMENT'
1546:   | 'MARIKEIT'
1547:   | 'BGV'
1548:   | 'ARSENAL'
1549:   | 'VOLUNTEER'
1550:   | 'PERSONAL';
1551: 
1552: export const EQUIPMENT_PROVIDER_LABELS: Record<EquipmentProvider, string> = {
1553:   GOVERNMENT: 'МОУ',
1554:   MARIKEIT: 'МАРІКЕЙТ',
1555:   BGV: 'БГВ',
1556:   ARSENAL: 'АРСЕНАЛ',
1557:   VOLUNTEER: 'Інше (волонтери, тощо)',
1558:   PERSONAL: 'Особисте',
1559: };
1560: 
1561: export const EQUIPMENT_PROVIDER_OPTIONS = (
1562:   Object.keys(EQUIPMENT_PROVIDER_LABELS) as EquipmentProvider[]
1563: ).map((id) => ({ id, name: EQUIPMENT_PROVIDER_LABELS[id] }));
1564: 
1565: /** `NOT_SET`: equipment without a provider. */
```

## ../tk-ui/src/pages/equipment/components/ProviderPicker.tsx

SHA: `5a59a6f972e75f7e4e5c1710197644422079fe25`. Рядки 1–54.

```
1: import { Label } from '@/components/ui/label';
2: import { cn } from '@/lib/utils';
3: import { PILL, PILL_ACTIVE } from '@/pages/equipment-kit/pillClasses';
4: import { EQUIPMENT_PROVIDER_OPTIONS, type EquipmentProvider } from '@/types/api';
5: 
6: interface Props {
7:   /** Null: nothing is chosen yet, the user has to choose. */
8:   value: EquipmentProvider | null;
9:   onChange: (provider: EquipmentProvider) => void;
10:   error?: string;
11:   testIdPrefix: string;
12:   disabled?: boolean;
13:   className?: string;
14: }
15: 
16: /** Who supplied the equipment: all the options in a row. */
17: export function ProviderPicker({
18:   value,
19:   onChange,
20:   error,
21:   testIdPrefix,
22:   disabled,
23:   className,
24: }: Props) {
25:   return (
26:     <div className={cn('space-y-1.5', className)}>
27:       <Label required>Джерело постачання</Label>
28:       <div role="radiogroup" aria-label="Джерело постачання" className="flex flex-wrap gap-2">
29:         {EQUIPMENT_PROVIDER_OPTIONS.map((option) => (
30:           <button
31:             key={option.id}
32:             type="button"
33:             role="radio"
34:             aria-checked={value === option.id}
35:             disabled={disabled}
36:             className={cn(PILL, 'h-8', value === option.id ? PILL_ACTIVE : 'bg-background')}
37:             data-testid={`${testIdPrefix}-provider-${option.id.toLowerCase()}`}
38:             onClick={() => onChange(option.id)}
39:           >
40:             {option.name}
41:           </button>
42:         ))}
43:       </div>
44:       {error && (
45:         <p
46:           role="alert"
47:           className="text-xs text-destructive"
48:           data-testid={`${testIdPrefix}-provider-error`}
49:         >
50:           {error}
51:         </p>
52:       )}
53:     </div>
54:   );
```

## ../tk-ui/src/pages/equipment/hooks/useEquipmentCreate.ts

SHA: `5a59a6f972e75f7e4e5c1710197644422079fe25`. Рядки 893–943.

```
893:         {
894:           storageId: selectedStorageId,
895:           ...(withSupplier
896:             ? {
897:                 senderStorageId: Number(common.senderStorageId),
898:                 invoiceNumber: common.invoiceNumber.trim() || undefined,
899:                 description: common.receiptNote.trim() || undefined,
900:                 isPaidByCash: common.isPaidByCash || undefined,
901:                 paidAmount:
902:                   common.isPaidByCash && common.paidAmount ? Number(common.paidAmount) : undefined,
903:               }
904:             : {}),
905:           items: singles.map((item) => ({
906:             name: item.name.trim(),
907:             inventoryNumber: item.inventoryNumber.trim(),
908:             serialNumber: item.noSerialNumber ? '' : item.serialNumber.trim(),
909:             description: item.description || undefined,
910:             categoryId: item.categoryId ? Number(item.categoryId) : null,
911:             count: item.noSerialNumber ? Number(item.count) : 1,
912:             parameters: item.parameters,
913:             // itemProblem blocks saving without it.
914:             provider: item.provider!,
915:             ...(item.assigneeId != null ? { assigneeId: item.assigneeId } : {}),
916:             ...(isService && item.toService ? { serviceId: selectedStorageId } : {}),
917:             ...(isService && item.toService && item.serviceCategoryId
918:               ? { serviceCategoryId: Number(item.serviceCategoryId) }
919:               : {}),
920:             accResourceId: item.accountingName.trim() || null,
921:             ...lineOf(item),
922:           })),
923:           kits: kitCards.map((item) =>
924:             buildKitReceiptCard({
925:               name: item.name,
926:               description: item.description,
927:               assigneeId: item.assigneeId,
928:               provider: item.provider!,
929:               serviceId: isService && item.toService ? selectedStorageId : null,
930:               kit: item.kit,
931:               accResourceId: item.accountingName.trim() || null,
932:               ...lineOf(item),
933:             })
934:           ),
935:           supplierInvoice,
936:         },
937:         withSupplier ? common.documents.added : [],
938:         singles.map((item) => item.imageFile),
939:         kitCards.map((item) => item.imageFile)
940:       );
941:       const savedInvoiceId = result.supplierInvoiceId;
942:       if (savedInvoiceId != null) {
943:         toast.success('Майно збережено й зіставлено з накладною', {
```

## ../tk/src/main/java/org/pm/tk/entity/EquipmentProvider.java

SHA: `ce3be478a26e9ed2bab044d93a2235bd7d3aa00c`. Рядки 1–10.

```
1: package org.pm.tk.entity;
2: 
3: public enum EquipmentProvider {
4:     GOVERNMENT,
5:     MARIKEIT,
6:     BGV,
7:     VOLUNTEER,
8:     ARSENAL,
9:     PERSONAL
10: }
```

## ../tk/src/main/java/org/pm/tk/facade/EquipmentReceiptFacade.java

SHA: `ce3be478a26e9ed2bab044d93a2235bd7d3aa00c`. Рядки 65–105.

```
65:     private final RelocationFileFacade fileFacade;
66: 
67:     @Transactional
68:     public EquipmentReceiptResponse receive(EquipmentReceiptRequest request, List<MultipartFile> files,
69:                                             List<MultipartFile> itemImages, List<MultipartFile> kitImages) {
70:         validator.validate(request);
71:         var header = request.header();
72:         header.getItems().forEach(item -> item.setBatchRequest(header));
73: 
74:         var received = new ArrayList<Equipment>();
75:         var singles = request.itemList().isEmpty() ? List.<Equipment>of()
76:                 : equipmentFacade.createUnits(header, itemImages);
77:         received.addAll(singles);
78:         var refs = new ArrayList<ReceiptInvoiceRequest.ItemRef>();
79:         Map<Long, String> accountingNames = new HashMap<>();
80:         Map<Long, Long> kitOfPart = new HashMap<>();
81:         var unitIndex = 0;
82:         for (var item : request.itemList()) {
83:             var count = item.getCount() == null ? 1 : item.getCount();
84:             for (var n = 0; n < count; n++) {
85:                 var unit = singles.get(unitIndex++);
86:                 accountingNames.put(unit.getId(), StringUtils.trimToNull(item.getAccResourceId()));
87:                 refs.add(new ReceiptInvoiceRequest.ItemRef(item.getInvoiceLineId(), item.getInvoiceLineIndex(), null,
88:                         unit.getModel().getId()));
89:             }
90:         }
91:         var supplier = request.senderStorageId() == null ? null
92:                 : storageService.getById(request.senderStorageId()).orElseThrow();
93: 
94:         var kits = new ArrayList<Equipment>();
95:         var cards = request.kitList();
96:         for (var j = 0; j < cards.size(); j++) {
97:             var card = cards.get(j);
98:             var specification = specificationOf(card);
99:             var image = j < kitImages.size() ? kitImages.get(j) : null;
100:             for (var kit : card.kitList()) {
101:                 var parts = createParts(header, kit, card, received);
102:                 var created = kitService.create(new EquipmentKitRequest(request.storageId(), null,
103:                         specification.getName(), StringUtils.trimToNull(kit.serialNumber()),
104:                         StringUtils.trimToNull(kit.inventoryNumber()), card.description(), parts, List.of(),
105:                         card.serviceId(), card.provider()),
```

## ../tk/src/main/java/org/pm/tk/config/ExceptionHandlerConfig.java

SHA: `ce3be478a26e9ed2bab044d93a2235bd7d3aa00c`. Рядки 40–57.

```
40: @Slf4j
41: @Configuration
42: @RestControllerAdvice
43: public class ExceptionHandlerConfig {
44:     private static final Set<String> CONCURRENT_STOCK_INDEXES =
45:             Set.of("uq_storage_item_storage_resource", "uq_storage_item_batch");
46:     private static final Map<String, String> DUPLICATE_NUMBER_MESSAGES = Map.of(
47:             "equipment_inventory_number_uidx", "equipment.inventoryNumber.taken",
48:             "equipment_serial_number_uidx", "equipment.serialNumber.taken");
49: 
50:     private final MessageSource messageSource;
51:     @Value("${spring.servlet.multipart.max-file-size}")
52:     private String multipartMaxSize;
53: 
54:     public ExceptionHandlerConfig(MessageSource messageSource) {
55:         this.messageSource = messageSource;
56:     }
57: 
```

