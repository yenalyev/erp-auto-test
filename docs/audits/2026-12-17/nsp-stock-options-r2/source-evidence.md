# Прочитані джерела та fetch

Fetch Forgejo успішний у цьому виклику; checkout не змінювався через dirty worktrees.

```json
{
  "url": "https://forgejo.faita.army/CandyShop/candyshop-backend.git",
  "branch": "codex/planerka",
  "workingHead": "6a68b563ff5365ac38b79e34ad2c56f1e898ae7b",
  "localDevelop": "eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a",
  "fetchedAndReadSha": "9340d4c783f4ff825eff8cbeebcd7ac3e07c5d93",
  "localCommitsOutsideForgejoDevelop": 0,
  "dirtyPaths": 102,
  "fetch": "PASS",
  "checkoutUpdate": "Not performed: dirty worktree"
}
```

## ../tk: src/main/java/org/pm/tk/controller/InventoryController.java:286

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

```json
{
  "url": "https://forgejo.faita.army/CandyShop/candyshop-frontend.git",
  "branch": "codex/planerka",
  "workingHead": "06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9",
  "localDevelop": "3d7bbc089eb320b8918e7a43f79492023f13a836",
  "fetchedAndReadSha": "b229a255c44298090114f542ba5382248e091e26",
  "localCommitsOutsideForgejoDevelop": 0,
  "dirtyPaths": 78,
  "fetch": "PASS",
  "checkoutUpdate": "Not performed: dirty worktree"
}
```

## ../tk-ui: src/pages/non-series-production/NonSeriesProductionFormPage.tsx:130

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
145:           const [unitData, categoryData, equipmentCategoryData, equipmentModelData] =
146:             await Promise.all([
147:               measurementUnitsApi.getAll(),
148:               resourceCategoriesApi.getAll(),
149:               nonSeriesProductionApi.getEquipmentCategories(),
150:               nonSeriesProductionApi.getEquipmentModels(),
151:             ]);
152:           setUnits(unitData);
153:           setCategories(categoryData);
154:           setEquipmentCategories(equipmentCategoryData);
155:           setEquipmentModels(equipmentModelData);
156:         }
157: 
158:         if (isEdit && id) {
159:           const item = await nonSeriesProductionApi.getById(id, selectedStorageId);
160:           if (item) {
161:             setInitialItem(item);
162:             setProductKind(item.productKind);
163:             setProductName(item.product);
164:             setAmount(item.amount);
165:             setWorkerQty(item.workerQty);
166:             setStart(item.start.split('T')[0]);
167:             setEnd(item.end ? item.end.split('T')[0] : '');
168:             setDescription(item.description || '');
169:             setRows(
170:               item.resourceUsageList.map((r) => ({
171:                 resource: { id: r.resource.id, name: r.resource.name },
172:                 amount: String(r.amount),
173:                 totalAmount: String(r.amount * item.amount),
174:                 unit: r.unit,
175:               }))
176:             );
```

## ../tk-ui: src/pages/non-series-production/NonSeriesProductionFormPage.tsx:224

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
```

## ../tk-ui: src/pages/non-series-production/NonSeriesProductionFormPage.tsx:801

```text
801:               return (
802:                 <div key={index} className="flex flex-col gap-1">
803:                   <div className="flex flex-col md:flex-row gap-3 items-center p-1.5 rounded-[6px] border border-gray-300 transition-all duration-200">
804:                     <div className="flex-1 w-full">
805:                       <Combobox
806:                         items={resourceOptions}
807:                         itemToStringValue={(opt) => opt.label}
808:                         value={
809:                           resourceOptions.find((opt) => opt.value.id === row.resource.id) || null
810:                         }
811:                         onValueChange={(opt) =>
812:                           updateResourceRow(index, 'resource', opt?.value ?? null)
813:                         }
814:                         virtualized
815:                       >
816:                         <ComboboxInput placeholder="Оберіть сировину..." className="bg-white h-9" />
817:                         <ComboboxContent className="max-h-80">
818:                           <ComboboxEmpty>Нічого не знайдено</ComboboxEmpty>
819:                           <ComboboxList>
820:                             {(opt: ResourceOption) => (
821:                               <ComboboxItem key={opt.value.id} value={opt}>
822:                                 {opt.label}
823:                               </ComboboxItem>
824:                             )}
825:                           </ComboboxList>
826:                         </ComboboxContent>
827:                       </Combobox>
828:                     </div>
```
