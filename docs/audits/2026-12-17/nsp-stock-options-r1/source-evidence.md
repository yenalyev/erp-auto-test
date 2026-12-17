# Прочитаний контракт Forgejo

## ../tk: src/main/java/org/pm/tk/controller/InventoryController.java:286

Ревізія `9340d4c783f4ff825eff8cbeebcd7ac3e07c5d93`.

```text

286:     @GetMapping("/{id}/storage-item")
287:     @PreAuthorize("hasPermission(#id, 'inventory-list', 'read')")
288:     public Collection<StorageItemResponse> getStorageItems(
289:             @PathVariable(value = "id", required = false) Collection<Long> id,
290:             @RequestParam(value = "assetCategory", required = false) ResourceAssetCategory assetCategory
291:     ) {
292:         return facade.getStorageItems(id, assetCategory).stream()
293:                 .filter(row -> row.getAmount().compareTo(BigDecimal.ZERO) > 0)
294:                 .toList();
295:     }
296: 

```

## ../tk-ui: src/pages/non-series-production/NonSeriesProductionFormPage.tsx:130

Ревізія `b229a255c44298090114f542ba5382248e091e26`.

```text

130:   useEffect(() => {
131:     async function init(): Promise<void> {
132:       try {
133:         setLoading(true);
134:         setError(null);
135:         requestedRawBatches.current = new Set();
136:         setRawBatchOptions({});
137:         const [storageData, batchSelectionIds] = await Promise.all([
138:           storagesApi.getStorageItem(selectedStorageId),
139:           batchSelectionApi.getResourceIds(selectedStorageId),
140:         ]);
141:         setAvailableResources(storageData);
142:         setRawBatchResourceIds(new Set(batchSelectionIds));
143: 
144:         if (!isEdit) {

```

## ../tk-ui: src/pages/non-series-production/NonSeriesProductionFormPage.tsx:224

Ревізія `b229a255c44298090114f542ba5382248e091e26`.

```text

224:     };
225:   }, [isEdit, productResourceId, end, selectedStorageId]);
226: 
227:   const resourceOptions = useMemo<ResourceOption[]>(() => {
228:     return availableResources
229:       .filter((item) => item.resource.id !== productResourceId)
230:       .map((item) => {
231:         const originalAmount = getOriginalAmount(item.resource.id);
232:         const displayedAvailable = roundFloat(item.amount + originalAmount);
233: 
234:         return {
235:           label: `${item.resource.name} - доступно: ${displayedAvailable}${item.resource.unit.shortName}`,
236:           value: item.resource,
237:         };
238:       });
239:   }, [availableResources, initialItem, isEdit, productResourceId]);
240: 
241:   const addResource = (): void => {

```

## ../tk-ui: src/services/api.ts:314

Ревізія `b229a255c44298090114f542ba5382248e091e26`.

```text

314:       .then((res) => res.data),
315:   getStorageItem: (id: number) =>
316:     api.get<StorageItemResponse[]>(`/storages/${id}/storage-item`).then((res) => res.data),
317: 

```
