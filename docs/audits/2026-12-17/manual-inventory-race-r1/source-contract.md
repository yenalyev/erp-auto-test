# Контракт і реалізація Forgejo develop

Прочитані фрагменти отриманої backend ревізії `ce3be478a26e9ed2bab044d93a2235bd7d3aa00c`. Вони не доводять розгортання; runtime докази зберігаються окремо.

## src/main/java/org/pm/tk/config/ExceptionHandlerConfig.java:45

```java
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
```

## src/main/java/org/pm/tk/config/ExceptionHandlerConfig.java:116

```java
116:             }
117:         }
118:         return path.isEmpty() ? null : path.toString();
119:     }
120: 
121:     @ExceptionHandler(Exception.class)
122:     public ResponseEntity handleException(Exception ex) {
123:         if (isConcurrentStockInsert(ex)) {
124:             return handleConflict(ex);
125:         }
126:         var duplicate = ConstraintViolationUtil.violatedConstraint(ex)
127:                 .map(String::toLowerCase)
128:                 .map(DUPLICATE_NUMBER_MESSAGES::get);
129:         if (duplicate.isPresent()) {
130:             return handleConflict(ConflictException.byCode(duplicate.get()));
131:         }
132:         ResponseEntity response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
133:         log(response, ex);
134:         return response;
135:     }
136: 
137:     // A lock taken through the EntityManager in a service is not translated to Spring's exception.
138:     @ExceptionHandler({ConflictException.class, OptimisticLockingFailureException.class,
139:             OptimisticLockException.class})
140:     public ResponseEntity<Errors> handleConflict(Exception ex) {
141:         String message;
142:         if (!(ex instanceof ConflictException conflict)) {
143:             message = messageSource.getMessage("common.concurrentModification", null, LocaleContextHolder.getLocale());
144:         } else if (conflict.getErrorCode() == null) {
145:             message = conflict.getMessage();
146:         } else {
147:             message = resolve(conflict.getErrorCode(), conflict.getArgs());
148:         }
149:         Error error = new Error();
150:         error.setMessages(List.of(message));
151:         ResponseEntity<Errors> response = new ResponseEntity<>(new Errors(List.of(error)), HttpStatus.CONFLICT);
152:         log(response, ex);
153:         return response;
154:     }
```

## src/main/resources/messages.properties:410

```java
410: equipment.inventoryNumber.duplicated = Інвентарний номер «{0}» вже існує
411: equipment.count.invalid = Кількість має бути не менше 1
412: equipment.count.withSerialNumber = Кількість більше 1 неможлива для майна із серійним номером
413: equipment.serialNumber.duplicated = Серійний номер «{0}» вже існує
414: equipment.inventoryNumber.taken = Інвентарний номер вже використовується в іншому отриманні. Вкажіть інший номер і повторіть
415: equipment.serialNumber.taken = Серійний номер вже використовується в іншому отриманні. Вкажіть інший номер і повторіть
416: equipment.id.invalid = Майно не існує
```

## src/main/java/org/pm/tk/facade/EquipmentReceiptFacade.java:64

```java
64:     private final SupplierInvoiceFacade invoiceFacade;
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
```

## src/main/java/org/pm/tk/facade/EquipmentReceiptFacade.java:120

```java
120:         received.addAll(kits);
121: 
122:         Long invoiceId = null;
123:         if (supplier != null && !received.isEmpty()) {
124:             var receipt = relocationService.createInitialEquipmentTransfer(received, supplier, header);
125:             fileFacade.attach(receipt, files);
126:             for (var item : receipt.getItems()) {
127:                 var unitId = item.getEquipment().getId();
128:                 item.setAccResourceId(accountingNames.get(unitId));
129:                 item.setInKitId(kitOfPart.get(unitId));
130:             }
131:             if (request.supplierInvoice() != null) {
132:                 invoiceId = invoiceFacade.attachToReceipt(receipt, request.supplierInvoice(), refs, files);
133:             }
134:         }
135:         log.info("Receive equipment [storageId={},units={},kits={},invoiceId={}]", request.storageId(), singles.size(),
136:                 kits.size(), invoiceId);
137:         return new EquipmentReceiptResponse(
138:                 singles.stream().map(unit -> equipmentFacade.getById(unit.getId())).toList(),
```

