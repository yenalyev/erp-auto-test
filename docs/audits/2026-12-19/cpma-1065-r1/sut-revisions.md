# SUT revision evidence

Fetch backend: authentication failed. Fetch frontend: no credentials, non-interactive authentication failed. Neither checkout updated: both dirty, branch codex/planerka. Freshness NOT confirmed.

## ../tk

https://forgejo.faita.army/CandyShop/candyshop-backend.git

```
git branch --show-current
codex/planerka
git rev-parse HEAD
6a68b563ff5365ac38b79e34ad2c56f1e898ae7b
git rev-parse forgejo/develop
95fb2fcbca2021196264ed01b66856eb5e4164b7
git rev-list --left-right --count develop...forgejo/develop
0	493
```

Read revision: existing forgejo/develop shown above (cached ref, not freshly fetched).

### src/main/java/org/pm/tk/service/resourceviewer/TechMapIndex.java

```java
package org.pm.tk.service.resourceviewer;

import org.pm.tk.service.TechnologicalMapService.RecipeInputRow;
import org.pm.tk.service.TechnologicalMapService.RecipeOutputRow;
import org.pm.tk.service.TechnologicalMapService.RecipeRows;
import org.pm.tk.service.resourceviewer.BatchTrace.ConsumedBatch;
import org.pm.tk.service.resourceviewer.BatchTrace.RunKey;
import org.pm.tk.service.resourceviewer.BatchTrace.SharedRun;

import java.math.BigDecimal;
import java.math.MathContext;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static java.util.Comparator.comparing;

/**
 * PRODUCTION tech maps: which maps output each resource (newest first) and, per map, the effective
 * (default-alternative) inputs normalised per one output unit, as consumed batches of an unknown batch. Built from
 * flat projection rows — the index needs only scalars, and hydrating the catalog as entities was the dominant cost
 * of this phase (targeted loading did not help: versioning makes ~84% of the catalog reachable from any broad
 * filter). One per BOM computation: it also memoises the map in force per resource and date.
 */
final class TechMapIndex {
    private final Map<Long, List<TmRef>> mapsByOutput = new HashMap<>();
    private final Map<Long, Map<Long, List<ConsumedBatch>>> inputsByMap = new HashMap<>();
    private final Map<Long, Set<Long>> outputsByMap = new HashMap<>();
    private final Map<DateKey, Long> mapOnDate = new HashMap<>();

    TechMapIndex(RecipeRows rows) {
        Map<Long, List<RecipeInputRow>> rawInputsByMap = new HashMap<>();
        for (RecipeInputRow in : rows.inputs()) {
            rawInputsByMap.computeIfAbsent(in.mapId(), k -> new ArrayList<>()).add(in);
        }
        for (RecipeOutputRow out : rows.outputs()) {
            mapsByOutput.computeIfAbsent(out.resourceId(), k -> new ArrayList<>())
                    .add(new TmRef(out.mapId(), out.createdAt()));
            outputsByMap.computeIfAbsent(out.mapId(), k -> new HashSet<>()).add(out.resourceId());
            List<RecipeInputRow> rawInputs = rawInputsByMap.getOrDefault(out.mapId(), List.of());
            if (!rawInputs.isEmpty()) {
                BigDecimal outputAmt = (out.amount() != null && out.amount().compareTo(BigDecimal.ZERO) > 0)
                        ? out.amount() : BigDecimal.ONE;
                List<ConsumedBatch> normalized = rawInputs.stream()
                        .map(in -> new ConsumedBatch(in.resourceId(), null,
                                in.amount().divide(outputAmt, MathContext.DECIMAL128)))
                        .toList();
                inputsByMap.computeIfAbsent(out.mapId(), k -> new HashMap<>()).put(out.resourceId(), normalized);
            }
        }
        Comparator<TmRef> newestFirst = comparing(TmRef::createdAt, Comparator.nullsLast(Comparator.reverseOrder()))
                .thenComparing(TmRef::id, Comparator.reverseOrder());
        mapsByOutput.values().forEach(list -> list.sort(newestFirst));
    }

    /**
     * Most recent tech map that already existed on the date. None existed → null: the resource stays
     * atomic, so a map created after the date is never used.
     */
    Long mapOn(Long resourceId, Instant date) {
        return mapOnDate.computeIfAbsent(new DateKey(resourceId, date), key -> {
            List<TmRef> candidates = mapsByOutput.get(resourceId);
            if (candidates == null) {
                return null;
            }
            for (TmRef ref : candidates) {
                if (!ref.createdAt().isAfter(date)) {
                    return ref.id();
                }
            }
            return null;
        });
    }

    /** The inputs of one output of a map per one output unit; none for no map. */
    List<ConsumedBatch> inputsOf(Long techMapId, Long resourceId) {
        if (techMapId == null) {
            return List.of();
        }
        return inputsByMap.getOrDefault(techMapId, Map.of()).getOrDefault(resourceId, List.of());
    }

    SharedRun sharedRunOf(Long techMapId) {
        Set<Long> outputIds = techMapId == null ? Set.of() : outputsByMap.getOrDefault(techMapId, Set.of());
        return outputIds.size() > 1 ? new SharedRun(new RunKey(null, techMapId), outputIds) : null;
    }

    private record TmRef(Long id, Instant createdAt) { }

    private record DateKey(Long resourceId, Instant date) { }
}

```

### src/test/java/org/pm/tk/service/ResourceViewerTechMapFallbackTest.java

```java
package org.pm.tk.service;

import org.junit.jupiter.api.Test;
import org.pm.tk.dto.resourceviewer.ResourceViewerFilterRequest;
import org.pm.tk.entity.ProductionProcess;
import org.pm.tk.entity.Relocation;
import org.pm.tk.entity.RelocationItem;
import org.pm.tk.entity.TechnologicalMap;
import org.pm.tk.entity.resource.Resource;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.pm.tk.utils.DateTimeUtil.defaultZone;
import static org.pm.tk.utils.DateTimeUtil.startOfDayInDefaultZone;
import static org.pm.tk.utils.DateTimeUtil.todayInDefaultZone;

class ResourceViewerTechMapFallbackTest {

    private final ResourceViewerBom bom = new ResourceViewerBom();

    @Test
    void batchWithoutRecordedProductionFallsBackToTechMapDefault() {
        Resource product = bom.resource(1L, "Product");
        Resource techDefault = bom.resource(5L, "TechDefault");

        Relocation relocation = bom.relocationOf(product, "10", "BP");
        // No production recorded at all → level one must come from the tech map.
        TechnologicalMap productTechMap = bom.techMap(100L, product, techDefault, "3");

        bom.stub(relocation, List.of(), List.of(productTechMap), product, techDefault);

        Map<Long, BigDecimal> byResource = bom.sum();

        assertThat(byResource.get(5L)).isEqualByComparingTo("30"); // 3 * 10 from tech-map default
        assertThat(byResource.get(1L)).isEqualByComparingTo("10");
    }

    @Test
    void relocationItemWithoutBatchUsesTechMap() {
        Resource product = bom.resource(1L, "Product");
        Resource techDefault = bom.resource(5L, "TechDefault");

        RelocationItem item = RelocationItem.builder()
                .id(10L).resource(product).amount(new BigDecimal("10")).build(); // no batches
        Relocation relocation = Relocation.builder()
                .id(1L).dateTime(Instant.now()).items(List.of(item)).build();
        TechnologicalMap productTechMap = bom.techMap(100L, product, techDefault, "2");

        bom.stub(relocation, List.of(), List.of(productTechMap), product, techDefault);

        Map<Long, BigDecimal> byResource = bom.sum();

        assertThat(byResource.get(5L)).isEqualByComparingTo("20"); // 2 * 10
        assertThat(byResource.get(1L)).isEqualByComparingTo("10");
    }

    @Test
    void techMapCreatedAfterRelocationDoesNotExplodeIt() {
        Resource product = bom.resource(1L, "Product");
        Resource component = bom.resource(5L, "Component");

        Relocation relocation = bom.relocationOf(product, "10", "BP");
        TechnologicalMap laterTechMap = bom.techMap(100L, product, component, "2");
        laterTechMap.setCreatedAt(startOfDayInDefaultZone(todayInDefaultZone().plusDays(1)));

        bom.stub(relocation, List.of(), List.of(laterTechMap), product, component);

        ResourceViewerFilterRequest byComponent = ResourceViewerFilterRequest.builder()
                .resourceIds(List.of(5L)).build();
        assertThat(bom.rows(byComponent)).isEmpty();
        assertThat(bom.sums(byComponent)).singleElement()
                .satisfies(s -> assertThat(s.getAmount()).isEqualByComparingTo("0"));

        ResourceViewerFilterRequest byProduct = ResourceViewerFilterRequest.builder()
                .resourceIds(List.of(1L)).build();
        assertThat(bom.rows(byProduct)).singleElement()
                .satisfies(r -> assertThat(r.getIsProduct()).isFalse());
        assertThat(bom.sum()).containsOnlyKeys(1L);
    }

    @Test
    void techMapCreatedBeforeRelocationStillExplodesIt() {
        Resource product = bom.resource(1L, "Product");
        Resource component = bom.resource(5L, "Component");

        Relocation relocation = bom.relocationOf(product, "10", "BP");
        TechnologicalMap earlierTechMap = bom.techMap(100L, product, component, "2");
        earlierTechMap.setCreatedAt(relocation.getDateTime().minusSeconds(3600));

        bom.stub(relocation, List.of(), List.of(earlierTechMap), product, component);

        assertThat(bom.sum().get(5L)).isEqualByComparingTo("20"); // 2 * 10
    }

    @Test
    void techMapCreatedLaterOnRelocationDayExplodesIt() {
        Resource product = bom.resource(1L, "Product");
        Resource component = bom.resource(5L, "Component");

        LocalDate day = todayInDefaultZone().minusDays(3);
        Relocation relocation = bom.relocationOf(product, "4", "INV");
        relocation.setDateTime(startOfDayInDefaultZone(day));
        TechnologicalMap sameDayTechMap = bom.techMap(100L, product, component, "2");
        sameDayTechMap.setCreatedAt(day.atTime(10, 15).atZone(defaultZone()).toInstant());

        bom.stub(relocation, List.of(), List.of(sameDayTechMap), product, component);

        ResourceViewerFilterRequest byComponent = ResourceViewerFilterRequest.builder()
                .resourceIds(List.of(5L)).build();
        assertThat(bom.rows(byComponent)).singleElement()
                .satisfies(r -> assertThat(r.getIsProduct()).isTrue());
        assertThat(bom.sums(byComponent)).singleElement()
                .satisfies(s -> assertThat(s.getAmount()).isEqualByComparingTo("8")); // 2 * 4
    }

    @Test
    void deeperTechMapCreatedAfterRelocationStopsTheExplosionThere() {
        Resource product = bom.resource(1L, "Product");
        Resource component = bom.resource(2L, "Component");
        Resource raw = bom.resource(6L, "Raw");

        Relocation relocation = bom.relocationOf(product, "10", "BP");
        TechnologicalMap productTechMap = bom.techMap(100L, product, component, "2");
        productTechMap.setCreatedAt(relocation.getDateTime().minusSeconds(3600));
        TechnologicalMap laterComponentTechMap = bom.techMap(101L, component, raw, "3");
        laterComponentTechMap.setCreatedAt(startOfDayInDefaultZone(todayInDefaultZone().plusDays(1)));

        bom.stub(relocation, List.of(), List.of(productTechMap, laterComponentTechMap), product, component, raw);

        Map<Long, BigDecimal> byResource = bom.sum();

        assertThat(byResource.get(2L)).isEqualByComparingTo("20");
        assertThat(byResource).doesNotContainKey(6L);
    }

    @Test
    void belowRealProductionTechMapIsTakenOnProductionDateNotRelocationDate() {
        Resource product = bom.resource(1L, "Product");
        Resource component = bom.resource(2L, "Component");
        Resource oldRaw = bom.resource(6L, "OldRaw");
        Resource newRaw = bom.resource(7L, "NewRaw");

        Relocation relocation = bom.relocationOf(product, "10", "BP");
        ProductionProcess productionOfProduct = bom.production(product, "BP", "1", bom.legacyInput(component, "1"));
        productionOfProduct.setDate(todayInDefaultZone().minusDays(10));
        TechnologicalMap oldComponentTechMap = bom.techMap(100L, component, oldRaw, "2");
        oldComponentTechMap.setCreatedAt(Instant.now().minus(20, ChronoUnit.DAYS));
        // a newer version, made after the product but before it was relocated
        TechnologicalMap newComponentTechMap = bom.techMap(101L, component, newRaw, "5");
        newComponentTechMap.setCreatedAt(Instant.now().minus(5, ChronoUnit.DAYS));

        bom.stub(relocation, List.of(productionOfProduct), List.of(oldComponentTechMap, newComponentTechMap),
                product, component, oldRaw, newRaw);

        Map<Long, BigDecimal> byResource = bom.sum();

        assertThat(byResource.get(2L)).isEqualByComparingTo("10");
        assertThat(byResource.get(6L)).isEqualByComparingTo("20"); // 2 * 10, the version in force on production
        assertThat(byResource).doesNotContainKey(7L);
    }

    @Test
    void belowRealProductionTechMapCreatedAfterProductionLeavesComponentAtomic() {
        Resource product = bom.resource(1L, "Product");
        Resource component = bom.resource(2L, "Component");
        Resource raw = bom.resource(6L, "Raw");

        Relocation relocation = bom.relocationOf(product, "10", "BP");
        ProductionProcess productionOfProduct = bom.production(product, "BP", "1", bom.legacyInput(component, "1"));
        productionOfProduct.setDate(todayInDefaultZone().minusDays(10));
        TechnologicalMap componentTechMap = bom.techMap(100L, component, raw, "3");
        componentTechMap.setCreatedAt(Instant.now().minus(5, ChronoUnit.DAYS));

        bom.stub(relocation, List.of(productionOfProduct), List.of(componentTechMap), product, component, raw);

        Map<Long, BigDecimal> byResource = bom.sum();

        assertThat(byResource.get(2L)).isEqualByComparingTo("10");
        assertThat(byResource).doesNotContainKey(6L);
    }

    @Test
    void batchProducedOnSeveralDatesUsesTheLatestOne() {
        Resource product = bom.resource(1L, "Product");
        Resource component = bom.resource(2L, "Component");
        Resource raw = bom.resource(6L, "Raw");

        Relocation relocation = bom.relocationOf(product, "10", "BP");
        ProductionProcess earlier = bom.production(product, "BP", "1", bom.legacyInput(component, "1"));
        earlier.setDate(todayInDefaultZone().minusDays(10));
        ProductionProcess later = bom.production(product, "BP", "1", bom.legacyInput(component, "1"));
        later.setDate(todayInDefaultZone().minusDays(3));
        TechnologicalMap componentTechMap = bom.techMap(100L, component, raw, "5");
        componentTechMap.setCreatedAt(Instant.now().minus(5, ChronoUnit.DAYS));

        bom.stub(relocation, List.of(earlier, later), List.of(componentTechMap), product, component, raw);

        Map<Long, BigDecimal> byResource = bom.sum();

        assertThat(byResource.get(2L)).isEqualByComparingTo("10");
        assertThat(byResource.get(6L)).isEqualByComparingTo("50"); // 5 * 10
    }

    @Test
    void productionRecordedAfterRelocationDoesNotMoveTheDatePastIt() {
        Resource product = bom.resource(1L, "Product");
        Resource component = bom.resource(2L, "Component");
        Resource raw = bom.resource(6L, "Raw");

        Relocation relocation = bom.relocationOf(product, "10", "BP");
        relocation.setDateTime(Instant.now().minus(10, ChronoUnit.DAYS));
        ProductionProcess beforeRelocation = bom.production(product, "BP", "1", bom.legacyInput(component, "1"));
        beforeRelocation.setDate(todayInDefaultZone().minusDays(15));
        // the same batch got another record after it had been relocated
        ProductionProcess afterRelocation = bom.production(product, "BP", "1", bom.legacyInput(component, "1"));
        afterRelocation.setDate(todayInDefaultZone().minusDays(3));
        TechnologicalMap componentTechMap = bom.techMap(100L, component, raw, "5");
        componentTechMap.setCreatedAt(Instant.now().minus(7, ChronoUnit.DAYS));

        bom.stub(relocation, List.of(beforeRelocation, afterRelocation), List.of(componentTechMap),
                product, component, raw);

        Map<Long, BigDecimal> byResource = bom.sum();

        assertThat(byResource.get(2L)).isEqualByComparingTo("10");
        assertThat(byResource).doesNotContainKey(6L);
    }

    @Test
    void techMapCreatedLateOnProductionDayInKyivCountsForIt() {
        Resource product = bom.resource(1L, "Product");
        Resource component = bom.resource(2L, "Component");
        Resource sameDayRaw = bom.resource(6L, "SameDayRaw");
        Resource nextDayRaw = bom.resource(7L, "NextDayRaw");

        LocalDate productionDay = todayInDefaultZone().minusDays(10);
        Relocation relocation = bom.relocationOf(product, "10", "BP");
        ProductionProcess productionOfProduct = bom.production(product, "BP", "1", bom.legacyInput(component, "1"));
        productionOfProduct.setDate(productionDay);
        TechnologicalMap sameDayTechMap = bom.techMap(100L, component, sameDayRaw, "2");
        sameDayTechMap.setCreatedAt(productionDay.atTime(23, 30).atZone(defaultZone()).toInstant());
        // still the production day in UTC, but already the next day in Kyiv
        TechnologicalMap nextDayTechMap = bom.techMap(101L, component, nextDayRaw, "5");
        nextDayTechMap.setCreatedAt(productionDay.plusDays(1).atTime(0, 30).atZone(defaultZone()).toInstant());

        bom.stub(relocation, List.of(productionOfProduct), List.of(sameDayTechMap, nextDayTechMap),
                product, component, sameDayRaw, nextDayRaw);

        Map<Long, BigDecimal> byResource = bom.sum();

        assertThat(byResource.get(6L)).isEqualByComparingTo("20"); // 2 * 10
        assertThat(byResource).doesNotContainKey(7L);
    }

    @Test
    void legacyInputWithoutBatchesUsesPerUnitAmountAndTechMapDeeper() {
        Resource product = bom.resource(1L, "Product");
        Resource intermediate = bom.resource(2L, "Intermediate");
        Resource deepDefault = bom.resource(6L, "DeepDefault");

        Relocation relocation = bom.relocationOf(product, "10", "BP");
        // Production that predates batch tracking: an input line with amount but no consumed batches.
        ProductionProcess productionOfProduct = bom.production(product, "BP", "2",
                bom.legacyInput(intermediate, "5"));
        // Deeper level (Intermediate) has no batch to follow → tech-map default is used.
        TechnologicalMap intermediateTechMap = bom.techMap(100L, intermediate, deepDefault, "2");

        bom.stub(relocation, List.of(productionOfProduct), List.of(intermediateTechMap),
                product, intermediate, deepDefault);

        Map<Long, BigDecimal> byResource = bom.sum();

        assertThat(byResource.get(2L)).isEqualByComparingTo("50");  // per-unit 5 * 10
        assertThat(byResource.get(6L)).isEqualByComparingTo("100"); // 5 * 2 * 10 via tech map
        assertThat(byResource.get(1L)).isEqualByComparingTo("10");
    }
}

```

## ../tk-ui

https://forgejo.faita.army/CandyShop/candyshop-frontend.git

```
git branch --show-current
codex/planerka
git rev-parse HEAD
06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9
git rev-parse forgejo/develop
41d25c31f4c184c614a2d65963ed42423e9506d6
git rev-list --left-right --count develop...forgejo/develop
0	590
```

Read revision: existing forgejo/develop shown above (cached ref, not freshly fetched).

### src/pages/resource-viewer/ResourceRelocationViewPage.tsx

```tsx
import { Fragment, useEffect, useState, useMemo, useCallback } from 'react';
import { storagesApi, resourcesApi, resourceCategoriesApi } from '@/services/api';
import {
  type StorageSimpleResponse,
  type ResourceCategory,
  type SimpleResponse,
  LocationKind,
  StorageRelation,
} from '@/types/api';
import { useAppConfig } from '@/contexts/AppConfigContext';
import { usePermissions } from '@/contexts/PermissionsContext';
import { batchInspectorPath } from '@/pages/production/batch-inspector/batchInspectorPath';
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuTrigger,
} from '@/components/ui/dropdown-menu';

import { Button } from '@/components/ui/button';
import { DateRangePicker } from '@/components/ui/date-range-picker';
import { Card } from '@/components/ui/card';
import { Checkbox } from '@/components/ui/checkbox';
import { TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table';
import {
  Loader2,
  XCircle,
  FileText,
  Download,
  PackageSearch,
  ChevronUp,
  ChevronDown,
  Copy,
  Check,
  Search,
  ListChecks,
  FileSearch,
  TriangleAlert,
} from 'lucide-react';
import { ExpandableListWithPopover } from '@/components/expandable-list';
import { Badge } from '@/components/ui/badge';
import { RelocationState } from '@/constants/relocation-constants';
import MultipleSelector, { type Option } from '@/components/ui/multi-select';
import { AutocompleteMultiple } from '@/components/ui/autocomplete-multiple';
import { CategoryMultiSelect } from '@/components/CategoryMultiSelect';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import { getFirstDayOfMonth, getLastDayOfMonth } from '@/utils/dateTimeUtil';
import { invoiceApi } from '@/api/invoice';
import { buildReceiverTree, OTHERS_ROOT, PM_414_ROOT, SBS_ROOT } from '@/utils/receiverTree';
import {
  type DisassembledPartResponse,
  type ResourceIngredientResponse,
  type ResourceRelocationViewerResponse,
  type ResourceRelocationSumViewerResponse,
  type ResourceViewerReceiverGroupResponse,
  type ResourceViewerQuery,
  resourcesViewerApi,
} from '@/api/relocationResourcesViewer';
import { StorageTreeMultiSelect } from '@/components/ui/storage-tree-multi-select';
import { resourceViewerListApi } from '@/api/resourceViewerList';
import { getApiErrorMessage } from '@/utils/apiError';
import { ResourceViewerListsDialog } from './ResourceViewerListsDialog';
import { InvoiceSearchDialog } from './InvoiceSearchDialog';
import { hasGoneStale, type InvoicePick, lookupInvoice } from './invoiceSearch';
import { toast } from 'sonner';
import { downloadFile } from '@/utils/downloadUtils';
import { Label } from '@/components/ui/label';
import { Tooltip, TooltipContent, TooltipTrigger } from '@/components/ui/tooltip';
import { SharedRunMark } from '@/components/shared-run-mark';
import { Pagination } from '@/pages/production/components/Pagination';
import { usePageSize } from '@/hooks/usePageSize';
import { useColumnVisibility } from '@/hooks/useColumnVisibility';
import { ColumnToggle, type ColumnOption } from '@/components/column-toggle';
import { getItemsLabel } from '@/pages/production/groupHeaderLabels';
import { TABLE_IDS } from '@/constants/constants';

const statusMap: Record<string, { label: string; className: string }> = {
  [RelocationState.CREATED]: {
    label: 'В дорозі',
    className: 'text-blue-600 border-blue-200 bg-blue-50',
  },
  [RelocationState.FINISHED]: {
    label: 'Видано',
    className: 'text-green-600 border-green-200 bg-green-50',
  },
  [RelocationState.AUTO_FINISHED]: {
    label: 'Видано',
    className: 'text-green-600 border-green-200 bg-green-50',
  },
};

type FilterState = {
  /** Picked invoices replace the senders, the receivers and the period. */
  invoices: InvoicePick[];
  selectedSenders: Option[];
  /** Receiver tree picks: storage ids, or the negative ids of the unit filter roots. */
  selectedReceivers: number[];
  excludedReceivers: number[];
  selectedResources: Array<{ id: number; name: string }>;
  selectedCategories: number[];
  selectedSupplier: string;
  groupByLowestComponents: boolean;
  startDate: string;
  endDate: string;
};

/** Receivers as they were saved before the tree: three unit checkboxes, a flat list and battalions. */
type LegacyReceiverFilters = {
  isPm414?: boolean;
  isSbsWithoutPm414?: boolean;
  isOthers?: boolean;
  selectedBattalions?: unknown[];
};

const VIEWER_STATES = [
  RelocationState.CREATED,
  RelocationState.FINISHED,
  RelocationState.AUTO_FINISHED,
];

/** Receiver roots go as unit filters, the rest as storage ids; the backend joins them. */
function viewerQuery(filters: FilterState): ResourceViewerQuery {
  return {
    relocationIds: filters.invoices.flatMap((invoice) => invoice.selectedIds),
    start: filters.startDate || undefined,
    end: filters.endDate || undefined,
    senderIds: filters.selectedSenders.map((o) => Number(o.value)),
    receiverIds: filters.selectedReceivers.filter((id) => id > 0),
    excludedReceiverIds: filters.excludedReceivers,
    states: VIEWER_STATES,
    resourceIds: filters.selectedResources.map((r) => r.id),
    categoryIds: filters.selectedCategories,
    isPm414: filters.selectedReceivers.includes(PM_414_ROOT),
    isSbsWithoutPm414: filters.selectedReceivers.includes(SBS_ROOT),
    isOthers: filters.selectedReceivers.includes(OTHERS_ROOT),
    supplier: filters.selectedSupplier || undefined,
    groupByLowestComponents: filters.groupByLowestComponents,
  };
}

const MAX_SUMMARY_ITEMS = 5;

const INVOICE_COLUMN = 'invoice';
const STATE_COLUMN = 'state';

/** Only the two optional columns; the rest of the table is always shown. */
const TOGGLEABLE_COLUMNS: readonly ColumnOption[] = [
  { id: INVOICE_COLUMN, label: 'Накладна' },
  { id: STATE_COLUMN, label: 'Статус' },
];

const ALWAYS_VISIBLE_COLUMN_COUNT = 5;

/** Marks a resource that the other end of its "made of" chain was folded into, naming what was folded. */
function GroupedMark({ groupedFrom, byLowest }: { groupedFrom?: string[]; byLowest: boolean }) {
  if (!groupedFrom?.length) {
    return null;
  }
  return (
    <Tooltip>
      <TooltipTrigger asChild>
        <Badge
          variant="outline"
          className="ml-1.5 shrink-0 text-[9px] font-bold uppercase px-1.5 py-0 text-amber-700 border-amber-200 bg-amber-50 cursor-help"
        >
          Згруповано
        </Badge>
      </TooltipTrigger>
      <TooltipContent className="max-w-70">
        {byLowest ? 'Включає вищі компоненти: ' : 'Включає нижні компоненти: '}
        {groupedFrom.join(', ')}
      </TooltipContent>
    </Tooltip>
  );
}

/**
 * An item taken apart down the chain is counted by the parts of it that were used, so its amount is
 * approximate. One behind the batches of components inside an item taken apart has no amount at all.
 */
function IngredientAmount({ ingredient }: { ingredient: ResourceIngredientResponse }) {
  if (ingredient.totallyUsage == null) {
    return <span className="ml-1 italic text-violet-700">з розбору</span>;
  }
  return (
    <span className="ml-1 font-bold text-gray-900">
      {ingredient.parts?.length ? '≈ ' : ''}
      {formatAmount(wholeItems(ingredient.totallyUsage, ingredient.parts))} {ingredient.unit}
    </span>
  );
}

const formatAmount = (amount: number) =>
  amount.toLocaleString('uk-UA', { maximumFractionDigits: 5 });

/**
 * Items taken apart are whole: the share of the goods gives a fraction, which is rounded. A share below one
 * item keeps five decimals, so it is neither lost nor shown as a whole item. Rounding up instead would add
 * one item to each share of one batch.
 */
const wholeItems = (amount: number, parts?: DisassembledPartResponse[]) => {
  if (!parts?.length) {
    return amount;
  }
  return amount >= 1 ? Math.round(amount) : Math.round(amount * 1e5) / 1e5;
};

/**
 * The used parts of an item taken apart, one line each under the item. When the goods hold more of a part
 * than came out of the item, the whole is named, so the rest is not taken for missing. A part taken apart
 * too (a layer out of a cake) is counted by its own parts, which go one step further in. The summary keeps
 * such items unrounded, as it does the item above them.
 */
function PartLines({
  parts,
  depth = 1,
  unrounded = false,
}: {
  parts?: DisassembledPartResponse[];
  depth?: number;
  unrounded?: boolean;
}) {
  return parts?.map((part) => (
    <Fragment key={part.resourceId}>
      <span
        className="flex items-center text-xs text-gray-500"
        style={{ paddingLeft: `${depth * 0.875}rem` }}
      >
        ↳ {part.name}
        <span className="ml-1 font-bold text-gray-700">
          {part.parts?.length ? '≈ ' : ''}
          {formatAmount(unrounded ? part.amount : wholeItems(part.amount, part.parts))} {part.unit}
        </span>
        {part.totalAmount != null && (
          <span className="ml-1">
            (з {formatAmount(part.totalAmount)} {part.unit} у переміщенні)
          </span>
        )}
      </span>
      <PartLines parts={part.parts} depth={depth + 1} unrounded={unrounded} />
    </Fragment>
  ));
}

/** "Шар 0,2 шт (→ Корж 1 шт), Крем 1 кг": the used parts, with what was used out of a part taken apart too. */
const partsText = (
  parts: DisassembledPartResponse[] | undefined,
  amount: (part: DisassembledPartResponse) => string
): string =>
  (parts ?? [])
    .map((part) => {
      const text = `${part.name} ${amount(part)} ${part.unit}`;
      const nested = partsText(part.parts, amount);
      return nested ? `${text} (→ ${nested})` : text;
    })
    .join(', ');

/**
 * Names the used parts behind the amount of an item taken apart, and how that amount was counted. The
 * amounts are as in the lines under the item: whole items in the rows, unrounded in the summary.
 */
function PartsMark({
  parts,
  unrounded = false,
}: {
  parts?: DisassembledPartResponse[];
  unrounded?: boolean;
}) {
  if (!parts?.length) {
    return null;
  }
  const used = partsText(parts, (part) =>
    formatAmount(unrounded ? part.amount : wholeItems(part.amount, part.parts))
  );
  return (
    <Tooltip>
      <TooltipTrigger asChild>
        <Badge
          variant="outline"
          className="ml-1.5 shrink-0 text-[9px] font-bold uppercase px-1.5 py-0 text-violet-700 border-violet-200 bg-violet-50 cursor-help"
        >
          З розбору
        </Badge>
      </TooltipTrigger>
      <TooltipContent className="max-w-70">
        Використано частин: {used}. Кількість — скільки виробів треба розібрати на частину, якої
        пішло найбільше.
      </TooltipContent>
    </Tooltip>
  );
}

/**
 * The moved product's name, opening its batch in the batch inspector (admin only, like the inspector) in a
 * new tab, so the viewer keeps its filters. Several batches are picked from a menu.
 */
function ProductName({
  item,
  canInspect,
}: {
  item: ResourceRelocationViewerResponse;
  canInspect: boolean;
}) {
  const label = <span className="font-semibold text-gray-900">{item.product.name}</span>;
  const batches = item.batches ?? [];
  if (!canInspect || batches.length === 0) {
    return label;
  }
  const linkClass = 'font-semibold text-blue-700 hover:underline';
  if (batches.length === 1) {
    return (
      <a
        href={batchInspectorPath(batches[0].name, batches[0].id)}
        target="_blank"
        rel="noopener noreferrer"
        className={linkClass}
        data-testid={`resource-viewer-row-${item.relocationId}-${item.product.id}-inspect`}
      >
        {item.product.name}
      </a>
    );
  }
  return (
    <DropdownMenu>
      <DropdownMenuTrigger asChild>
        <button
          type="button"
          className={`${linkClass} cursor-pointer`}
          data-testid={`resource-viewer-row-${item.relocationId}-${item.product.id}-inspect`}
        >
          {item.product.name}
        </button>
      </DropdownMenuTrigger>
      <DropdownMenuContent align="start">
        {batches.map((batch) => (
          <DropdownMenuItem key={batch.id} asChild>
            <a
              href={batchInspectorPath(batch.name, batch.id)}
              target="_blank"
              rel="noopener noreferrer"
              data-testid={`resource-viewer-row-${item.relocationId}-${item.product.id}-inspect-${batch.id}`}
            >
              Партія {batch.name}
            </a>
          </DropdownMenuItem>
        ))}
      </DropdownMenuContent>
    </DropdownMenu>
  );
}

export function ResourceRelocationViewPage() {
  const [data, setData] = useState<ResourceRelocationViewerResponse[]>([]);
  const [summaryData, setSummaryData] = useState<ResourceRelocationSumViewerResponse[]>([]);
  const [storages, setStorages] = useState<StorageSimpleResponse[]>([]);
  const [receiverGroups, setReceiverGroups] = useState<ResourceViewerReceiverGroupResponse[]>([]);
  const [resourceLists, setResourceLists] = useState<SimpleResponse[]>([]);
  const [listsDialogOpen, setListsDialogOpen] = useState(false);
  const [invoiceDialogOpen, setInvoiceDialogOpen] = useState(false);
  const [applyingList, setApplyingList] = useState(false);
  const [categories, setCategories] = useState<ResourceCategory[]>([]);
  const { resourceTrackingCategoryIds, categoryPropertyOptions } = useAppConfig();
  const { isAdmin } = usePermissions();
  const [loading, setLoading] = useState(true);
  const [downloadingId, setDownloadingId] = useState<number | null>(null);
  const [exporting, setExporting] = useState(false);
  const [totalPages, setTotalPages] = useState(0);
  const [page, setPage] = useState(0);
  const [pageSize, setPageSize] = usePageSize({ tableId: TABLE_IDS.RESOURCE_RELOCATION_VIEW });
  const { isColumnVisible, setColumnVisible } = useColumnVisibility({
    tableId: TABLE_IDS.RESOURCE_RELOCATION_VIEW,
  });
  const showInvoice = isColumnVisible(INVOICE_COLUMN);
  const showState = isColumnVisible(STATE_COLUMN);
  const columnCount = ALWAYS_VISIBLE_COLUMN_COUNT + Number(showInvoice) + Number(showState);
  const [isExpanded, setIsExpanded] = useState(false);
  const [copied, setCopied] = useState(false);
  const hasMore = summaryData.length > MAX_SUMMARY_ITEMS;
  const visibleItems = isExpanded ? summaryData : summaryData.slice(0, MAX_SUMMARY_ITEMS);
  const totalsByUnit = useMemo(() => {
    const totals = new Map<string, number>();
    // An item taken apart is counted by its used parts, which have totals of their own already.
    summaryData
      .filter((item) => !item.parts?.length)
      .forEach((item) =>
        totals.set(item.shortName, (totals.get(item.shortName) ?? 0) + item.amount)
      );
    return [...totals];
  }, [summaryData]);

  const handleCopySummary = useCallback(async () => {
    // Fourth column only when something was grouped, so an ungrouped copy keeps its old three-column
    // shape; without it a pasted summary gives no hint that a value covers folded-in components.
    // The same for a shared run: the column names the products the amount was consumed together with.
    const anyGrouped = summaryData.some((item) => item.groupedFrom?.length);
    const anyShared = summaryData.some((item) => item.sharedWith?.length);
    const anyParts = summaryData.some((item) => item.parts?.length);
    const tsv = summaryData
      .map((item) => {
        let row = `${item.resourceName}\t${item.amount}\t${item.shortName}`;
        if (anyGrouped) row += `\t${item.groupedFrom?.join(', ') ?? ''}`;
        if (anyShared) row += `\t${item.sharedWith?.join(', ') ?? ''}`;
        if (anyParts) {
          row += `\t${partsText(item.parts, (part) => String(part.amount))}`;
        }
        return row;
      })
      .join('\n');
    await navigator.clipboard.writeText(tsv);
    setCopied(true);
    setTimeout(() => setCopied(false), 2000);
  }, [summaryData]);

  const defaultFilters = {
    invoices: [],
    selectedSenders: [],
    selectedReceivers: [PM_414_ROOT],
    excludedReceivers: [],
    selectedResources: [],
    selectedCategories: [],
    selectedSupplier: '',
    groupByLowestComponents: true,
    startDate: getFirstDayOfMonth(),
    endDate: getLastDayOfMonth(),
  };

  const [filters, setFilters] = useState<FilterState>(() => {
    const savedFilters = localStorage.getItem('resourceRelocationFilters');
    let filterValues: FilterState = defaultFilters;
    if (savedFilters) {
      try {
        const parsed = JSON.parse(savedFilters);
        filterValues = {
          ...filterValues,
          ...parsed,
        };
      } catch (err) {
        console.error('Помилка при завантаженні збережених фільтрів:', err);
        toast.error(`Помилка при завантаженні збережених фільтрів: ${err}`);
      }
    }
    // Receivers saved before the tree (20.10.2026): the hand-picked ones win, as they were the narrower
    // pick, otherwise the checked units become roots. Remove on 20.12.
    const { isPm414, isSbsWithoutPm414, isOthers, selectedBattalions, ...current } =
      filterValues as FilterState & LegacyReceiverFilters;
    const savedReceivers = (current.selectedReceivers ?? []) as unknown[];
    if (isPm414 !== undefined || savedReceivers.some((r) => typeof r !== 'number')) {
      const picked = [...savedReceivers, ...(selectedBattalions ?? [])]
        .map((o) => Number((o as { value?: string }).value))
        .filter((id) => Number.isFinite(id) && id > 0);
      current.selectedReceivers = picked.length
        ? picked
        : [
            ...(isPm414 ? [PM_414_ROOT] : []),
            ...(isSbsWithoutPm414 ? [SBS_ROOT] : []),
            ...(isOthers ? [OTHERS_ROOT] : []),
          ];
      current.excludedReceivers = [];
    }
    return current;
  });
  const [appliedFilters, setAppliedFilters] = useState<FilterState>(filters);

  const updateFilters = (newFilters: Partial<FilterState>) => {
    setFilters((prev) => {
      const updated = { ...prev, ...newFilters };
      localStorage.setItem('resourceRelocationFilters', JSON.stringify(updated));
      return updated;
    });
  };

  const handleSearch = () => {
    setAppliedFilters(filters);
    setPage(0);
  };

  const applyInvoices = (invoices: InvoicePick[]) => {
    updateFilters({ invoices });
    setAppliedFilters({ ...filters, invoices });
    setPage(0);
  };

  const byInvoices = filters.invoices.length > 0;

  // Invoices saved on an earlier visit are checked once: one cancelled or renumbered since would
  // otherwise narrow or empty the journal without a word.
  const [savedInvoices] = useState(filters.invoices);
  const [staleInvoices, setStaleInvoices] = useState<string[]>([]);
  useEffect(() => {
    if (!savedInvoices.length) {
      return;
    }
    let cancelled = false;
    (async () => {
      const results = await Promise.all(
        savedInvoices.map(async (pick) => {
          try {
            return hasGoneStale(pick, await lookupInvoice(pick.number, pick.selectedIds));
          } catch {
            // the dialog says so when opened; a failed check is no reason to flag the invoice here
            return false;
          }
        })
      );
      if (!cancelled) {
        setStaleInvoices(savedInvoices.filter((_, i) => results[i]).map((pick) => pick.number));
      }
    })();
    return () => {
      cancelled = true;
    };
  }, [savedInvoices]);
  // The check speaks for the saved invoices only, not for any applied since.
  const shownStaleInvoices = filters.invoices === savedInvoices ? staleInvoices : [];

  const storageOptions = useMemo(
    () => storages.map((s) => ({ label: s.name, value: s.id.toString() })),
    [storages]
  );

  const receiverTree = useMemo(() => buildReceiverTree(receiverGroups), [receiverGroups]);

  const onSearchResources = useCallback(
    async (query: string) => {
      const data = await resourcesApi.autocomplete(
        query,
        50,
        false,
        undefined,
        filters.selectedCategories.length ? filters.selectedCategories : undefined,
        0
      );
      return data.map((r) => ({ id: r.id, name: r.name }));
    },
    [filters.selectedCategories]
  );

  const filteredCategories = useMemo(() => {
    const allowed = new Set(resourceTrackingCategoryIds);
    return categories.filter((c) => allowed.has(c.id));
  }, [categories, resourceTrackingCategoryIds]);

  const supplierOptions = useMemo(
    () => (categoryPropertyOptions['Постачальник'] ?? []).map((s) => ({ label: s, value: s })),
    [categoryPropertyOptions]
  );

  // The backend groups a pure category search only — hand-picked resources are never hidden. Mirror
  // that here instead of offering a toggle that does nothing.
  const groupingUnavailable =
    filters.selectedResources.length > 0 || filters.selectedCategories.length === 0;
  // The mark describes the applied result, not what the checkbox currently says.
  const groupedByLowest = appliedFilters.groupByLowestComponents;

  const handleDownload = async (item: ResourceRelocationViewerResponse) => {
    try {
      setDownloadingId(item.relocationId);
      const resp = await invoiceApi.downloadInvoice(
        item.relocationId,
        item.sender.id,
        item.recipient.id
      );
      const fileName = `Накладна_${item.invoiceNumber || item.relocationId}_${item.date}.pdf`;
      downloadFile(resp.data, fileName);
    } catch (error) {
      console.error('Помилка завантаження накладної:', error);
      toast.error(`Помилка завантаження накладної: ${error}`);
    } finally {
      setDownloadingId(null);
    }
  };

  const handleExport = async () => {
    try {
      setExporting(true);
      const response: Blob = await resourcesViewerApi.export(viewerQuery(appliedFilters));

      // the period does not apply to a search by invoices
      const fileName = appliedFilters.invoices.length
        ? `Експорт_по_накладних_${appliedFilters.invoices.map((invoice) => invoice.number).join('_')}.xlsx`
        : `Експорт_переміщень_${appliedFilters.startDate}_${appliedFilters.endDate}.xlsx`;

      downloadFile(response, fileName);
    } catch (err) {
      console.error('Помилка при експорті:', err);
      toast.error(`Помилка при експорті: ${err}`);
    } finally {
      setExporting(false);
    }
  };

  useEffect(() => {
    (async () => {
      try {
        const [storageData, categoryData, receiverData] = await Promise.all([
          // senders only: the receivers come as a tree of their own
          storagesApi.getNames([], [LocationKind.LOCATION], undefined, StorageRelation.INTERNAL),
          resourceCategoriesApi.getAll(),
          resourcesViewerApi.getReceiverTree(),
        ]);
        setStorages(storageData);
        setCategories(categoryData);
        setReceiverGroups(receiverData);
      } catch (err) {
        console.error('Помилка завантаження даних', err);
        toast.error(`Помилка завантаження даних: ${err}`);
      }
    })();
  }, []);

  const loadResourceLists = useCallback(async () => {
    try {
      setResourceLists(await resourceViewerListApi.getNames());
    } catch (err) {
      toast.error(getApiErrorMessage(err, 'Не вдалося завантажити списки ресурсів'));
    }
  }, []);

  useEffect(() => {
    loadResourceLists();
  }, [loadResourceLists]);

  // The list's resources replace the picked ones and clear the categories, so the list alone defines
  // what is tracked; the user can adjust the fields by hand afterwards.
  const handleApplyList = async (listId: string) => {
    try {
      setApplyingList(true);
      const list = await resourceViewerListApi.getById(Number(listId));
      updateFilters({ selectedResources: list.resources, selectedCategories: [] });
    } catch (err) {
      toast.error(getApiErrorMessage(err, 'Не вдалося завантажити список'));
    } finally {
      setApplyingList(false);
    }
  };

  const loadData = useCallback(async () => {
    try {
      setLoading(true);
      const res = await resourcesViewerApi.getRelocatedResourcesPage(
        viewerQuery(appliedFilters),
        page,
        pageSize
      );
      setData(res.content);
      setTotalPages(res.page.totalPages);
      // sums are derived from the same BOM and returned alongside the page — no separate request
      setSummaryData(res.sums);
    } catch (err) {
      console.error('Помилка завантаження даних переміщень', err);
      toast.error(`Помилка завантаження даних: ${err}`);
    } finally {
      setLoading(false);
    }
  }, [appliedFilters, page, pageSize]);

  useEffect(() => {
    loadData();
  }, [loadData]);

  return (
    <div className="space-y-4 w-full xl:max-w-410.5 mx-auto overflow-hidden">
      <div className="flex items-center justify-between">
        <h1 className="text-2xl font-bold tracking-tight text-gray-800">
          Журнал переміщень ресурсів
        </h1>

        <div className="flex items-center gap-2">
          <ColumnToggle
            columns={TOGGLEABLE_COLUMNS}
            isColumnVisible={isColumnVisible}
            onToggle={setColumnVisible}
            className="h-9"
          />

          <Button
            onClick={handleExport}
            disabled={exporting || loading || data.length === 0}
            variant="outline"
            className="bg-white border-gray-200 hover:bg-gray-50 text-gray-700 h-9"
          >
            {exporting ? (
              <Loader2 className="mr-2 h-4 w-4 animate-spin text-blue-600" />
            ) : (
              <Download className="mr-2 h-4 w-4 text-blue-600" />
            )}
            {exporting ? 'Генерація файлу...' : 'Експорт в Excel'}
          </Button>
        </div>
      </div>

      <div className="flex flex-wrap items-end gap-4 bg-white p-4 rounded-[6px] border border-gray-200 overflow-visible">
        <div className="flex flex-col gap-1.5 w-40">
          <Label>Відправники</Label>
          <MultipleSelector
            value={filters.selectedSenders}
            onChange={(value) => updateFilters({ selectedSenders: value })}
            options={storageOptions}
            disabled={byInvoices}
            placeholder="Всі..."
            className="bg-white min-h-8 text-xs border-gray-200"
            badgeClassName="bg-gray-100 text-gray-700 border-gray-200 font-bold text-[10px]"
          />
        </div>

        <div className="flex flex-col gap-1.5 w-56">
          <Label>Отримувачі</Label>
          {/* The tree picker has no disabled state of its own. */}
          <div
            className={byInvoices ? 'pointer-events-none opacity-50' : undefined}
            aria-disabled={byInvoices}
          >
            <StorageTreeMultiSelect
              data={receiverTree}
              value={filters.selectedReceivers}
              excluded={filters.excludedReceivers}
              onChange={(ids, excluded) =>
                updateFilters({ selectedReceivers: ids, excludedReceivers: excluded })
              }
              placeholder="Виберіть..."
              className="h-9 bg-white text-xs border-gray-200"
            />
          </div>
        </div>

        <div className="flex flex-col gap-1.5 w-full md:w-48">
          <Label>Список ресурсів</Label>
          <div className="flex gap-1">
            {/* A one-shot picker: it fills the resources field and goes back to the placeholder. */}
            <Select value="" onValueChange={handleApplyList} disabled={applyingList}>
              <SelectTrigger className="data-[size=default]:h-9 w-full min-w-0 bg-white text-xs border-gray-200">
                <SelectValue placeholder={applyingList ? 'Завантаження...' : 'Обрати...'} />
              </SelectTrigger>
              <SelectContent>
                {resourceLists.length === 0 ? (
                  <div className="px-2 py-1.5 text-xs text-muted-foreground">Списків ще немає</div>
                ) : (
                  resourceLists.map((list) => (
                    <SelectItem key={list.id} value={list.id.toString()}>
                      {list.name}
                    </SelectItem>
                  ))
                )}
              </SelectContent>
            </Select>
            <Tooltip>
              <TooltipTrigger asChild>
                <Button
                  variant="outline"
                  className="h-9 w-9 p-0 shrink-0 bg-white border-gray-200"
                  onClick={() => setListsDialogOpen(true)}
                >
                  <ListChecks className="size-4 text-gray-600" />
                </Button>
              </TooltipTrigger>
              <TooltipContent>Керувати списками</TooltipContent>
            </Tooltip>
          </div>
        </div>

        <div className="flex flex-col gap-1.5 w-full md:w-50 lg:w-70 xl:w-100">
          <Label>Ресурси для відстеження</Label>
          <AutocompleteMultiple
            value={filters.selectedResources}
            onChange={(value) => updateFilters({ selectedResources: value })}
            onSearch={onSearchResources}
            placeholder="Виберіть ресурси..."
            className="bg-white min-h-9 text-xs border-gray-200"
          />
        </div>

        <div className="flex flex-col gap-1.5 w-full md:w-50 lg:w-70">
          <Label>Категорії</Label>
          <CategoryMultiSelect
            categories={filteredCategories}
            selectedIds={filters.selectedCategories}
            onChange={(ids) => updateFilters({ selectedCategories: ids })}
            placeholder="Всі..."
            className="bg-white w-full h-9 max-w-93"
          />
        </div>

        <div className="flex flex-col gap-1.5 w-full md:w-40">
          <Label>Постачальник</Label>
          <Select
            value={filters.selectedSupplier}
            onValueChange={(value) => updateFilters({ selectedSupplier: value })}
          >
            <SelectTrigger
              className="data-[size=default]:h-9 w-full bg-white text-xs border-gray-200"
              showClear={!!filters.selectedSupplier}
              onClear={() => updateFilters({ selectedSupplier: '' })}
            >
              <SelectValue placeholder="Всі..." />
            </SelectTrigger>
            <SelectContent>
              {supplierOptions.map((option) => (
                <SelectItem key={option.value} value={option.value}>
                  {option.label}
                </SelectItem>
              ))}
            </SelectContent>
          </Select>
        </div>

        <div className="flex flex-col gap-1.5">
          <Label>Період</Label>
          <DateRangePicker
            from={filters.startDate || undefined}
            to={filters.endDate || undefined}
            onChange={(newStartDate, newEndDate) =>
              updateFilters({ startDate: newStartDate ?? '', endDate: newEndDate ?? '' })
            }
            disabled={byInvoices}
            className="h-9 w-56"
          />
        </div>

        <div className="flex items-center px-3 h-9 border-l border-gray-100">
          <Tooltip>
            <TooltipTrigger asChild>
              <div className="flex items-center space-x-2">
                <Checkbox
                  id="groupByLowest"
                  checked={filters.groupByLowestComponents}
                  disabled={groupingUnavailable}
                  onCheckedChange={(c) => updateFilters({ groupByLowestComponents: !!c })}
                />
                <label
                  htmlFor="groupByLowest"
                  className={`text-[11px] font-bold uppercase cursor-pointer select-none whitespace-nowrap ${
                    groupingUnavailable ? 'text-gray-300' : 'text-muted-foreground'
                  }`}
                >
                  Групувати по нижніх компонентах
                </label>
              </div>
            </TooltipTrigger>
            <TooltipContent className="max-w-80">
              {groupingUnavailable
                ? 'Діє лише для пошуку по категоріях без вибраних вручну ресурсів.'
                : 'Коли компонент і те, з чого він зроблений, обидва потрапляють в обрані категорії — показувати лише один рівень. Увімкнено: нижній компонент (сировина). Знято: найвищий (вузол, у який вона пішла).'}
            </TooltipContent>
          </Tooltip>
        </div>

        <div className="flex items-center gap-2">
          <Button
            variant="outline"
            size="lg"
            className="text-gray-600"
            onClick={() => {
              updateFilters(defaultFilters);
              setAppliedFilters(defaultFilters as FilterState);
              setPage(0);
            }}
          >
            <XCircle className="size-4 mr-1" /> Очистити
          </Button>

          <Button
            variant="outline"
            size="lg"
            className={byInvoices ? 'border-blue-300 text-blue-700' : 'text-gray-600'}
            onClick={() => setInvoiceDialogOpen(true)}
            data-testid="resource-viewer-invoice-search-open"
          >
            <FileSearch className="size-4 mr-1" />
            Пошук по накладних{byInvoices ? ` (${filters.invoices.length})` : ''}
          </Button>

          <Button onClick={handleSearch} disabled={loading} size="lg">
            <Search className="size-4 mr-1.5" />
            Шукати
          </Button>
        </div>
      </div>

      {byInvoices && (
        <div className="flex flex-wrap items-center gap-2 rounded-[6px] border border-blue-200 bg-blue-50 px-4 py-2 text-sm text-blue-900">
          <FileSearch className="size-4 shrink-0" />
          <span>
            {`Пошук по накладних: ${filters.invoices.map((invoice) => `№${invoice.number}`).join(', ')}.`}{' '}
            Відправники, отримувачі й період не враховуються.
          </span>
          <Button
            variant="link"
            size="sm"
            className="h-auto p-0 text-blue-700"
            onClick={() => applyInvoices([])}
            data-testid="resource-viewer-invoice-search-reset"
          >
            Скинути
          </Button>
          {shownStaleInvoices.length > 0 && (
            <div className="flex w-full flex-wrap items-center gap-2 text-red-700">
              <TriangleAlert className="size-4 shrink-0" />
              <span>
                {`Накладні ${shownStaleInvoices.map((number) => `№${number}`).join(', ')} змінились або зникли, тож журнал показує їх неповністю.`}
              </span>
              <Button
                variant="link"
                size="sm"
                className="h-auto p-0 text-red-700"
                onClick={() => setInvoiceDialogOpen(true)}
                data-testid="resource-viewer-invoice-search-review"
              >
                Перевірити список
              </Button>
            </div>
          )}
        </div>
      )}

      <Card className="pt-2 bg-white gap-0 border-gray-200 divide-y divide-gray-200 overflow-hidden max-w-2xl">
        <div className="flex items-center justify-between px-4 pb-2">
          <h3 className="text-sm font-semibold">Сумарно переміщено</h3>
          {summaryData.length > 0 && (
            <Tooltip open={copied}>
              <TooltipTrigger asChild>
                <Button
                  variant="ghost"
                  size="sm"
                  onClick={handleCopySummary}
                  className="h-7 w-7 p-0 text-gray-500 hover:text-gray-800"
                >
                  {copied ? <Check className="h-3.5 w-3.5" /> : <Copy className="h-3.5 w-3.5" />}
                </Button>
              </TooltipTrigger>
              <TooltipContent>Скопійовано</TooltipContent>
            </Tooltip>
          )}
        </div>
        {loading ? (
          <div className="flex items-center justify-center py-4">
            <Loader2 className="animate-spin mr-2" />
            <span className="text-sm">Оновлення підсумків...</span>
          </div>
        ) : summaryData.length > 0 ? (
          <>
            {visibleItems.map((item, idx) => (
              <div key={item.resourceId} className={`px-6 py-1 ${idx % 2 ? 'bg-gray-50' : ''}`}>
                <div className="flex items-baseline justify-between">
                  <span className="text-sm">
                    {item.resourceName}
                    <GroupedMark groupedFrom={item.groupedFrom} byLowest={groupedByLowest} />
                    <SharedRunMark sharedWith={item.sharedWith} inSummary />
                    <PartsMark parts={item.parts} unrounded />
                  </span>
                  <span className="text-sm font-semibold shrink-0 ml-4">
                    {item.parts?.length
                      ? `≈ ${formatAmount(item.amount)}`
                      : item.amount.toLocaleString('uk-UA')}{' '}
                    <span className="text-sm font-normal">{item.shortName}</span>
                  </span>
                </div>
                <PartLines parts={item.parts} unrounded />
              </div>
            ))}
            {hasMore && (
              <button
                onClick={() => setIsExpanded(!isExpanded)}
                className="flex items-center font-medium px-5 text-blue-700 hover:text-blue-800 cursor-pointer mt-1"
              >
                {isExpanded ? (
                  <>
                    <ChevronUp className="h-3 w-3 mr-1" /> Згорнути
                  </>
                ) : (
                  <>
                    <ChevronDown className="h-3 w-3 mr-1" /> Ще{' '}
                    {getItemsLabel(summaryData.length - MAX_SUMMARY_ITEMS)}...
                  </>
                )}
              </button>
            )}
            <div className="mt-1 py-1 bg-gray-100">
              {totalsByUnit.map(([unit, total]) => (
                <div key={unit} className="flex items-baseline justify-between px-6 py-0.5">
                  <span className="text-sm font-semibold">Загалом {unit}</span>
                  <span className="text-sm font-semibold shrink-0 ml-4">
                    {total.toLocaleString('uk-UA')}{' '}
                    <span className="text-sm font-normal">{unit}</span>
                  </span>
                </div>
              ))}
            </div>
          </>
        ) : (
          !loading && <div className="text-sm text-center">Немає даних для підсумку</div>
        )}
      </Card>

      <Card className="rounded-[6px] p-0 border border-gray-200 overflow-hidden ring-0">
        <div className="table-scroll relative max-h-[90svh] overflow-auto">
          <table className="w-full text-sm">
            <TableHeader className="sticky top-0 z-20 bg-white shadow-[0_1px_0_0_var(--border)]">
              <TableRow>
                <TableHead>Дата</TableHead>
                <TableHead>Відправник</TableHead>
                <TableHead>Отримувач</TableHead>
                <TableHead>Готова продукція</TableHead>
                <TableHead>Складові (Сировина)</TableHead>
                {showInvoice && <TableHead className="text-center">Накладна</TableHead>}
                {showState && <TableHead className="text-center">Статус</TableHead>}
              </TableRow>
            </TableHeader>
            <TableBody>
              {loading ? (
                <TableRow>
                  <TableCell colSpan={columnCount} className="h-32 text-center">
                    <Loader2 className="animate-spin inline mr-2" /> Завантаження...
                  </TableCell>
                </TableRow>
              ) : !appliedFilters.selectedResources.length &&
                !appliedFilters.selectedCategories.length ? (
                <TableRow>
                  <TableCell
                    colSpan={columnCount}
                    className="h-32 text-[20px] text-center text-red-500"
                  >
                    <PackageSearch className="inline mr-2" /> Виберіть ресурси або категорії для
                    відстеження
                  </TableCell>
                </TableRow>
              ) : data.length === 0 ? (
                <TableRow>
                  <TableCell colSpan={columnCount} className="h-32 text-center">
                    Немає даних
                  </TableCell>
                </TableRow>
              ) : (
                data.map((item, idx) => {
                  const statusInfo = statusMap[item.state] || { label: item.state, className: '' };

                  return (
                    <TableRow key={idx} className="hover:bg-gray-50/50 transition-colors">
                      <TableCell className="align-top font-medium text-sm">
                        {new Date(item.date).toLocaleDateString('uk-UA')}
                      </TableCell>
                      <TableCell className="align-top font-medium text-sm">
                        {item.sender.name}
                      </TableCell>
                      <TableCell className="align-top font-medium text-sm">
                        {item.recipient.name}
                      </TableCell>
                      <TableCell className="align-top">
                        <div className="flex flex-col gap-1">
                          <div className="flex items-center gap-2">
                            <span
                              className={`w-2 h-2 rounded-full ${item.isProduct ? 'bg-green-500' : 'bg-blue-400'}`}
                            />
                            <ProductName item={item} canInspect={isAdmin} />
                          </div>
                          <span className="text-sm font-bold ml-4">
                            {formatAmount(item.amount)}{' '}
                            <span className="text-[10px] font-normal uppercase text-gray-500">
                              {item.unit}
                            </span>
                            {item.itemAmount !== item.amount && (
                              <span className="ml-1 text-xs font-normal text-gray-500">
                                (з {formatAmount(item.itemAmount)} у переміщенні)
                              </span>
                            )}
                          </span>
                        </div>
                      </TableCell>
                      <TableCell className="align-top">
                        {item.ingredients && item.ingredients.length > 0 ? (
                          <ExpandableListWithPopover
                            items={item.ingredients}
                            maxItemsNum={3}
                            renderItem={(ing) => (
                              <>
                                <span className="flex items-center text-xs">
                                  <span className="w-1.5 h-1.5 bg-red-400 rounded-full mr-2" />
                                  <span className="text-gray-600 truncate max-w-37.5">
                                    {ing.name}
                                  </span>
                                  <IngredientAmount ingredient={ing} />
                                  <GroupedMark
                                    groupedFrom={ing.groupedFrom}
                                    byLowest={groupedByLowest}
                                  />
                                  <SharedRunMark sharedWith={ing.sharedWith} />
                                  <PartsMark parts={ing.parts} />
                                </span>
                                <PartLines parts={ing.parts} />
                              </>
                            )}
                            popoverContent={item.ingredients.map((ing, idx) => (
                              <div key={idx}>
                                <div className="flex items-center text-xs">
                                  <span className="w-1.5 h-1.5 bg-red-400 rounded-full mr-2" />
                                  <span className="text-gray-600">{ing.name}</span>
                                  <IngredientAmount ingredient={ing} />
                                  <GroupedMark
                                    groupedFrom={ing.groupedFrom}
                                    byLowest={groupedByLowest}
                                  />
                                  <SharedRunMark sharedWith={ing.sharedWith} />
                                  <PartsMark parts={ing.parts} />
                                </div>
                                <PartLines parts={ing.parts} />
                              </div>
                            ))}
                          />
                        ) : (
                          <span className="text-gray-400 italic text-xs">Без складових</span>
                        )}
                      </TableCell>
                      {showInvoice && (
                        <TableCell className="align-top text-center">
                          {item.hasInvoice ? (
                            <button
                              onClick={() => handleDownload(item)}
                              disabled={downloadingId === item.relocationId}
                              className="inline-flex items-center gap-1.5 text-[11px] font-bold text-blue-600 bg-blue-50 px-2 py-1 rounded border border-blue-100 disabled:opacity-50"
                            >
                              {downloadingId === item.relocationId ? (
                                <Loader2 className="size-3 animate-spin" />
                              ) : (
                                <FileText className="size-3.5" />
                              )}
                              <span>№{item.invoiceNumber || item.relocationId}</span>
                            </button>
                          ) : (
                            <span className="text-[10px] text-gray-400 uppercase font-bold">
                              {item.invoiceNumber ? `№${item.invoiceNumber}` : '—'}
                            </span>
                          )}
                        </TableCell>
                      )}
                      {showState && (
                        <TableCell className="align-top text-center">
                          <Badge
                            variant="outline"
                            className={`text-[9px] font-bold uppercase px-2 py-0 ${statusInfo.className}`}
                          >
                            {statusInfo.label}
                          </Badge>
                        </TableCell>
                      )}
                    </TableRow>
                  );
                })
              )}
            </TableBody>
          </table>
        </div>

        {!loading && (
          <Pagination
            currentPage={page}
            totalPages={totalPages}
            onPageChange={setPage}
            pageSize={pageSize}
            onPageSizeChange={(size) => {
              setPageSize(size);
              setPage(0);
            }}
          />
        )}
      </Card>

      <ResourceViewerListsDialog
        open={listsDialogOpen}
        onOpenChange={setListsDialogOpen}
        lists={resourceLists}
        onChanged={loadResourceLists}
      />

      <InvoiceSearchDialog
        open={invoiceDialogOpen}
        onOpenChange={setInvoiceDialogOpen}
        value={filters.invoices}
        hasTrackingTarget={
          filters.selectedResources.length > 0 || filters.selectedCategories.length > 0
        }
        onSearch={applyInvoices}
      />
    </div>
  );
}

```
