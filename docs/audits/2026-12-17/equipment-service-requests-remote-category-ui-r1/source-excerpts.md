# Source excerpts from fetched Forgejo revisions

## src/pages/equipment-category/ServiceCategoriesPanel.tsx

Revision: 5a59a6f972e75f7e4e5c1710197644422079fe25

```text
29: const NEW = 'new';
30: 
31: const equipmentLink = (category: number | 'none') => `/equipment?serviceCategory=${category}`;
32: const unitsWord = (n: number) => pluralUk(n, 'одиниця', 'одиниці', 'одиниць');
284: 
285:       {data != null && (
286:         <p className="text-sm text-muted-foreground">
287:           Майно служби з категорією «{CATEGORY_NOT_SET_LABEL}»:{' '}
288:           {data.withoutCategory > 0 ? (
289:             <Link
290:               to={equipmentLink('none')}
291:               className="text-primary underline underline-offset-2"
292:               data-testid="service-category-without-equipment"
293:             >
294:               {data.withoutCategory} {unitsWord(data.withoutCategory)}
295:             </Link>
296:           ) : (
297:             '0'
298:           )}
299:         </p>
```

## src/pages/equipment/pages/EquipmentListPage.tsx

Revision: 5a59a6f972e75f7e4e5c1710197644422079fe25

```text
648:       <ServerTable
649:         columns={columns}
650:         getData={(page, size, sorting: SortingState) => {
651:           const sort = sorting.map((s) => `${s.id},${s.desc ? 'DESC' : 'ASC'},ignorecase`);
652:           return loadPage({
653:             page,
654:             size,
655:             name: filters.search,
656:             states: filters.states.length ? filters.states : undefined,
657:             ...categoryParams(),
658:             storageIds: selectedStorageIds,
659:             assigneeId: filters.assigneeId !== ALL ? Number(filters.assigneeId) : undefined,
660:             nonSeries: filters.nonSeries,
661:             kinds: filters.kinds.length ? filters.kinds : undefined,
662:             ...providerFilterParams(filters.providers),
663:             ...serviceCategoryParams(),
664:             sort: sort.length ? sort : ['name,ASC,ignorecase'],
665:           });
666:         }}
667:         deps={[filters.search, filters, refreshKey, selectedStorageIds.join(','), serviceId]}
668:         tableId={TABLE_IDS.EQUIPMENT_LIST}
669:         defaultSorting={[{ id: 'name', desc: false }]}
670:         persistSorting
777: 
778:       {editOpen && (
779:         <BulkEditDialog
780:           items={editItems}
781:           canEditProvider={canUpdate}
782:           canRequestService={canRequestService}
783:           categoryServiceId={canUpdate ? serviceId : null}
784:           onServiceCategoryCreated={reloadServiceCategories}
785:           onOpenChange={setEditOpen}
786:           onChanged={() => setRefreshKey((k) => k + 1)}
```

## src/pages/equipment/service-dashboard/assets/ServiceAssetsPage.tsx

Revision: 5a59a6f972e75f7e4e5c1710197644422079fe25

```text
786:         />
787:       )}
788:       <EquipmentDetailDialog
789:         open={viewId != null}
790:         onOpenChange={(o) => !o && patch({ view: null })}
791:         equipmentId={viewId}
792:         onChanged={changed}
793:         extraActions={responsibleAction}
794:       />
```

## src/pages/equipment/components/EquipmentDetailDialog.tsx

Revision: 5a59a6f972e75f7e4e5c1710197644422079fe25

```text
243:   const imgSrc = resolveEquipmentImageUrl(equipment.id, equipment.imagePath);
244: 
245:   const canUpdate = loc.canUpdate(ENTITIES.EQUIPMENT, equipment.storage.id);
246:   const canAssign = loc.canUpdate(ENTITIES.EQUIPMENT_ASSIGNMENT, equipment.storage.id);
247:   // The answer for another unit is not shown under this one.
248:   const preview =
470:                   <Button disabled={inKit} onClick={() => setAssignOpen(true)}>
471:                     <UserPlusIcon className="h-4 w-4 mr-1" />
472:                     Закріпити за користувачем
473:                   </Button>
474:                 </LockedByKit>
475:               )}
476:               {canAssign && isAssigned && !kit && !equipment.hasKitDebt && (
477:                 <LockedByKit locked={inKit} kit={equipment.kit}>
478:                   <Button disabled={inKit} variant="outline" onClick={() => setReturnOpen(true)}>
479:                     <RotateCcwIcon className="h-4 w-4 mr-1" />
480:                     Повернути
481:                   </Button>
482:                 </LockedByKit>
483:               )}
484:               {canUpdate && equipment.hasKitDebt && !kit && (
485:                 <EquipmentDebtCloseAction
486:                   unitId={equipment.id}
487:                   debtId={equipment.kitDebtId ?? null}
488:                   blocker={debtBlocker}
489:                   onDone={() => void reloadUnit()}
490:                 />
491:               )}
492:               {canUpdate && !isInTransit && !isInModification && onEdit && (
493:                 <Button
494:                   variant="outline"
495:                   data-testid="equipment-detail-edit"
```

## src/pages/equipment/hooks/useEquipmentForm.ts

Revision: 5a59a6f972e75f7e4e5c1710197644422079fe25

```text
367:   const categoryServiceId =
368:     formData.storageId && isServiceStorage(Number(formData.storageId))
369:       ? Number(formData.storageId)
370:       : null;
371:   // A new unit there gets no category and no characteristics.
372:   const serviceCreate = !isUpdate && categoryServiceId != null;
373:   const setServiceCategoryId = useCallback((serviceCategoryId: string) => {
```

## src/main/java/org/pm/tk/controller/ServiceCategoryController.java

Revision: ce3be478a26e9ed2bab044d93a2235bd7d3aa00c

```text
79:         return facade.assign(serviceId, request);
80:     }
81: }
```

## Кнопка редагування у detail

src/pages/equipment/components/EquipmentDetailDialog.tsx @ 5a59a6f972e75f7e4e5c1710197644422079fe25

```text
493:                 <Button
494:                   variant="outline"
495:                   data-testid="equipment-detail-edit"
496:                   onClick={() => onEdit(equipment.id)}
497:                 >
498:                   <PencilIcon className="h-4 w-4 mr-1" />
499:                   Редагувати
```
