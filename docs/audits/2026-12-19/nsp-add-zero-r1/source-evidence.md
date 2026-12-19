# Прочитаний SUT

Fetch forgejo успішний для обох репозиторіїв. Checkout/merge не виконано через dirty tree.

## Backend
URL: https://forgejo.faita.army/CandyShop/candyshop-backend.git
Checkout: codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b
Fetched/read: 95fb2fcbca2021196264ed01b66856eb5e4164b7
develop...forgejo/develop: 0 / 493

## Frontend
URL: https://forgejo.faita.army/CandyShop/candyshop-frontend.git
Checkout: codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9
Fetched/read: 41d25c31f4c184c614a2d65963ed42423e9506d6
develop...forgejo/develop: 0 / 590

## Frontend: джерело, рецепт, кандидати
```tsx
        requestedRawBatches.current = new Set();
        setRawBatchOptions({});
        const [storageData, batchSelectionIds] = await Promise.all([
          storagesApi.getStorageItem(selectedStorageId),
          batchSelectionApi.getResourceIds(selectedStorageId),
        ]);
        setAvailableResources(storageData);
        setRawBatchResourceIds(new Set(batchSelectionIds));

        if (!isEdit) {
          const [unitData, categoryData, equipmentCategoryData, equipmentModelData] =
            await Promise.all([
              measurementUnitsApi.getAll(),
              resourceCategoriesApi.getAll(),
              nonSeriesProductionApi.getEquipmentCategories(),
              nonSeriesProductionApi.getEquipmentModels(),
            ]);
          setUnits(unitData);
          setCategories(categoryData);
          setEquipmentCategories(equipmentCategoryData);
          setEquipmentModels(equipmentModelData);
        }

        if (isEdit && id) {
          const item = await nonSeriesProductionApi.getById(id, selectedStorageId);
          if (item) {
            setInitialItem(item);
            setProductKind(item.productKind);
            setProductName(item.product);
            setAmount(item.amount);
            setWorkerQty(item.workerQty);
            setStart(item.start.split('T')[0]);
            setEnd(item.end ? item.end.split('T')[0] : '');
            setDescription(item.description || '');
            setRows(
              item.resourceUsageList.map((r) => ({
                resource: { id: r.resource.id, name: r.resource.name },
                amount: String(r.amount),
                totalAmount: String(r.amount * item.amount),
                unit: r.unit,
              }))
            );
            const picks: Record<number, string> = {};
            item.resourceUsageList.forEach((r) => {
              if (r.batchUuid) picks[r.resource.id] = r.batchUuid;
            });
            setRawBatchPicks(picks);
          }
        }
      } catch (e) {
        console.error(e);
        let message = 'Не вдалося завантажити дані для форми';
        if (axios.isAxiosError(e) && e?.response?.status === 400) {
          message = e.response?.data?.errors[0]?.messages[0];
        }
        setError(message);
      } finally {
        setLoading(false);
      }
    }
    init();
  }, [id, isEdit, selectedStorageId]);

  const getOriginalAmount = (resourceId: number): number => {
    if (!isEdit || !initialItem) return 0;
    const originalRow = initialItem.resourceUsageList.find((r) => r.resource.id === resourceId);
    return originalRow ? originalRow.amount * initialItem.amount : 0;
  };

  // The product cannot be its own raw material.
  const productResourceId = isEdit
    ? initialItem?.productResource?.id
    : productKind === 'STOCK' && productMode === 'existing'
      ? productResource?.id
      : undefined;

  const [nextBatchName, setNextBatchName] = useState<string | null>(null);
  useEffect(() => {
    setNextBatchName(null);
    if (isEdit || !productResourceId || !end) return;
    let cancelled = false;
    nonSeriesProductionApi
      .getBatchNumber(selectedStorageId, productResourceId, end)
      .then((res) => {
        if (!cancelled) setNextBatchName(res.batchNumber);
      })
      .catch((e) => console.error(e));
    return () => {
      cancelled = true;
    };
  }, [isEdit, productResourceId, end, selectedStorageId]);

  const resourceOptions = useMemo<ResourceOption[]>(() => {
    return availableResources
      .filter((item) => item.resource.id !== productResourceId)
      .map((item) => ({
        item,
        displayedAvailable: roundFloat(item.amount + getOriginalAmount(item.resource.id)),
      }))
      .filter(({ item, displayedAvailable }) => item.amount > 0 || displayedAvailable > 0)
      .map(({ item, displayedAvailable }) => ({
        label: `${item.resource.name} - доступно: ${displayedAvailable}${item.resource.unit.shortName}`,
        value: item.resource,
        inStock: item.amount > 0,
      }));
  }, [availableResources, initialItem, isEdit, productResourceId]);

  const addResource = (): void => {
    setRows((prev) => [
      ...prev,
```

## Frontend: фільтр нового та збереженого рядків
```tsx
            {rows.map((row, index) => {
              const stock = availableResources.find((s) => s.resource.id === row.resource.id);
              const originalAmount = getOriginalAmount(row.resource.id);
              const maxAllowed = (stock?.amount || 0) + originalAmount;
              const isOverLimit = row.resource.id !== 0 && Number(row.amount) > maxAllowed;
              const rawBatchLine = rawBatchLines.get(row.resource.id);
              const rowOptions = resourceOptions.filter(
                (opt) => opt.inStock || opt.value.id === row.resource.id
              );

              return (
                <div key={index} className="flex flex-col gap-1">
                  <div className="flex flex-col md:flex-row gap-3 items-center p-1.5 rounded-[6px] border border-gray-300 transition-all duration-200">
                    <div className="flex-1 w-full">
                      <Combobox
                        items={rowOptions}
                        itemToStringValue={(opt) => opt.label}
                        value={rowOptions.find((opt) => opt.value.id === row.resource.id) || null}
                        onValueChange={(opt) =>
                          updateResourceRow(index, 'resource', opt?.value ?? null)
                        }
                        virtualized
```
