# Fresh Forgejo develop read evidence

Both git fetch forgejo calls succeeded 19.12.2026. Existing working trees have local changes (backend 102 / frontend 78 entries); no checkout, merge, stash, reset or product edit performed. Read from fetched refs via git show. No evidence of deployed commit SHA is asserted.

## ../tk

```
git remote get-url forgejo
https://forgejo.faita.army/CandyShop/candyshop-backend.git
git branch --show-current
codex/planerka
git rev-parse HEAD
6a68b563ff5365ac38b79e34ad2c56f1e898ae7b
git rev-parse forgejo/develop
95fb2fcbca2021196264ed01b66856eb5e4164b7
git rev-list --left-right --count develop...forgejo/develop
0	493
```

### src/main/java/org/pm/tk/logistic/LogisticsLocationFacade.java

```
package org.pm.tk.logistic;

import lombok.RequiredArgsConstructor;
import org.pm.tk.access.catalog.PermissionCatalog;
import org.pm.tk.facade.SecurityFacade;
import org.pm.tk.logistic.dto.LogisticsLocationGroup;
import org.pm.tk.logistic.dto.LogisticsLocationNode;
import org.pm.tk.logistic.dto.LogisticsLocationResponse;
import org.pm.tk.logistic.entity.LogisticsStorageAddress;
import org.pm.tk.logistic.mapper.LogisticsStorageAddressMapper;
import org.pm.tk.logistic.service.LogisticsLocationService;
import org.pm.tk.logistic.service.LogisticsLocationTreeService;
import org.pm.tk.service.StorageService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class LogisticsLocationFacade {

    private final LogisticsLocationService service;
    private final LogisticsLocationTreeService treeService;
    private final LogisticsStorageAddressMapper addressMapper;
    private final SecurityFacade securityFacade;
    private final StorageService storageService;

    @Transactional(readOnly = true)
    public List<LogisticsLocationResponse> find(String term, Integer size, String after) {
        var found = service.find(term, size == null ? LogisticsLocationService.DEFAULT_SIZE : size, after);
        return found.locations().stream()
                .map(location -> new LogisticsLocationResponse(location.getId(), location.getName(),
                        location.getRelation(),
                        Set.copyOf(location.getFeatures()),
                        addressMapper.mapToResponse(found.addresses().getOrDefault(location.getId(), List.of()))))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<LogisticsLocationGroup> tree() {
        var scope = securityFacade.currentAccess().locationScope(PermissionCatalog.LOCATION_READ);
        var tree = treeService.tree(storageService.getAccessibleIds(scope));
        return tree.groups().stream()
                .map(group -> new LogisticsLocationGroup(group.code(), group.name(), toNodes(group.locations(), tree.addresses())))
                .toList();
    }

    private List<LogisticsLocationNode> toNodes(List<LogisticsLocationTreeService.Node> nodes,
                                                Map<Long, List<LogisticsStorageAddress>> addresses) {
        return nodes.stream()
                .map(node -> new LogisticsLocationNode(node.storage().getId(), node.storage().getName(),
                        node.storage().getRelation(),
                        Set.copyOf(node.storage().getFeatures()),
                        addressMapper.mapToResponse(addresses.getOrDefault(node.storage().getId(), List.of())),
                        toNodes(node.children(), addresses)))
                .toList();
    }
}

```

### src/main/java/org/pm/tk/logistic/service/LogisticsLocationService.java

```
package org.pm.tk.logistic.service;

import lombok.RequiredArgsConstructor;
import org.pm.tk.entity.Storage;
import org.pm.tk.entity.StorageKind;
import org.pm.tk.entity.StorageRelation;
import org.pm.tk.logistic.calc.LikePattern;
import org.pm.tk.logistic.dao.LogisticsLocationRepository;
import org.pm.tk.logistic.entity.LogisticsStorageAddress;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class LogisticsLocationService {

    public static final int DEFAULT_SIZE = 30;
    public static final int MAX_SIZE = 100;

    private final LogisticsLocationRepository repository;
    private final LogisticsStorageAddressService addressService;

    public record Found(List<Storage> locations, Map<Long, List<LogisticsStorageAddress>> addresses) {
    }

    /** Active internal and external locations whose name contains {@code term}, by name, after the name {@code after} when given; crews and fly points are not places. */
    public Found find(String term, int size, String after) {
        var limit = Math.min(Math.max(size, 1), MAX_SIZE);
        var locations = repository.findActive(StorageKind.LOCATION, LikePattern.contains(term),
                after == null ? "" : after, PageRequest.of(0, limit));
        var external = locations.stream()
                .filter(location -> location.getRelation() == StorageRelation.EXTERNAL)
                .map(Storage::getId)
                .toList();
        return new Found(locations, addressService.getAddressesForStorages(external));
    }
}

```

### src/main/java/org/pm/tk/logistic/LogisticsCargoOptionFacade.java

```
package org.pm.tk.logistic;

import lombok.RequiredArgsConstructor;
import org.pm.tk.logistic.dto.LogisticsCargoOptionResponse;
import org.pm.tk.logistic.service.LogisticsCargoOptionService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LogisticsCargoOptionFacade {

    private final LogisticsCargoOptionService service;

    @Transactional(readOnly = true)
    public List<LogisticsCargoOptionResponse> find(Long storageId, String term, Integer page, Integer size) {
        return service.find(storageId, term, page == null ? 0 : page,
                size == null ? LogisticsCargoOptionService.DEFAULT_SIZE : size);
    }
}

```

### src/main/java/org/pm/tk/logistic/service/LogisticsCargoOptionService.java

```
package org.pm.tk.logistic.service;

import lombok.RequiredArgsConstructor;
import org.pm.tk.entity.resource.Resource;
import org.pm.tk.logistic.calc.LikePattern;
import org.pm.tk.logistic.calc.UnitWeight;
import org.pm.tk.logistic.dao.LogisticsCargoOptionRepository;
import org.pm.tk.logistic.dao.OffsetPageable;
import org.pm.tk.logistic.dao.LogisticsCargoOptionRepository.DictionaryRow;
import org.pm.tk.logistic.dao.LogisticsCargoOptionRepository.StockRow;
import org.pm.tk.logistic.dto.LogisticsCargoOptionResponse;
import org.pm.tk.service.ResourceService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class LogisticsCargoOptionService {

    public static final int DEFAULT_SIZE = 20;
    public static final int MAX_SIZE = 50;

    private final LogisticsCargoOptionRepository repository;
    private final ResourceService resourceService;

    /** A storage id that no location has: the dictionary query then keeps every resource. */
    private static final long NO_STORAGE = -1L;

    /**
     * One page of: what is in stock at the departure location first, then the rest of the active resources,
     * both by name. Without a location only the dictionary is listed. A page holds at most {@code size}
     * entries, never more than {@link #MAX_SIZE}; pages are counted from 0 over the whole list.
     */
    public List<LogisticsCargoOptionResponse> find(Long storageId, String term, int page, int size) {
        var limit = Math.min(Math.max(size, 1), MAX_SIZE);
        var offset = (long) Math.max(page, 0) * limit;
        var pattern = LikePattern.contains(term);
        var stockTotal = storageId == null ? 0 : repository.countInStock(storageId, pattern);
        var stock = offset < stockTotal
                ? repository.findInStock(storageId, pattern, new OffsetPageable(offset, limit))
                : List.<StockRow>of();
        var need = limit - stock.size();
        var rest = need > 0
                ? repository.findOutOfStock(storageId == null ? NO_STORAGE : storageId, pattern,
                        new OffsetPageable(Math.max(0, offset - stockTotal), need))
                : List.<DictionaryRow>of();
        var weights = unitWeights(Stream.concat(stock.stream(), rest.stream())
                .map(DictionaryRow::getResourceId).collect(Collectors.toSet()));
        return Stream.concat(
                        stock.stream().map(row -> option(row, row.getStockAmount(), weights)),
                        rest.stream().map(row -> option(row, null, weights)))
                .toList();
    }

    private static LogisticsCargoOptionResponse option(DictionaryRow row, BigDecimal stockAmount,
                                                       Map<Long, BigDecimal> weights) {
        return new LogisticsCargoOptionResponse(row.getResourceId(), row.getName(), row.getUnit(),
                weights.get(row.getResourceId()), stockAmount);
    }

    private Map<Long, BigDecimal> unitWeights(Set<Long> ids) {
        return resourceService.getByIdsWithProperties(ids).stream()
                .filter(resource -> UnitWeight.fromProperties(resource.getProperties()).isPresent())
                .collect(Collectors.toMap(Resource::getId,
                        resource -> UnitWeight.fromProperties(resource.getProperties()).orElseThrow(),
                        (first, second) -> first));
    }
}

```

### src/main/java/org/pm/tk/logistic/dto/LogisticsPlaceRequest.java

```
package org.pm.tk.logistic.dto;

/**
 * A place of the request. With {@code storageId} it is a location from the dictionary; without it the place is
 * typed by hand. {@code addressId} picks a saved address of an external location; a new address goes in
 * {@code address}.
 */
public record LogisticsPlaceRequest(Long storageId, String name, String address, Long addressId) {
}

```

### src/main/java/org/pm/tk/logistic/dto/LogisticsCargoRequest.java

```
package org.pm.tk.logistic.dto;

import org.pm.tk.logistic.entity.LogisticsCargoDetails.Dimensions;
import org.pm.tk.logistic.entity.LogisticsCargoType;

import java.math.BigDecimal;
import java.util.List;

/**
 * {@code resourceId} is set when the name was picked from stock or the resource dictionary, otherwise {@code name}
 * is the typed text. {@code weightKg} is for every type except pallets, whose weight comes from the rows.
 */
public record LogisticsCargoRequest(
        LogisticsCargoType type,
        String name,
        Long resourceId,
        BigDecimal weightKg,
        BigDecimal lengthM,
        BigDecimal volumeM3,
        Dimensions dims,
        List<LogisticsPalletRowRequest> pallets
) {
}

```

## ../tk-ui

```
git remote get-url forgejo
https://forgejo.faita.army/CandyShop/candyshop-frontend.git
git branch --show-current
codex/planerka
git rev-parse HEAD
06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9
git rev-parse forgejo/develop
41d25c31f4c184c614a2d65963ed42423e9506d6
git rev-list --left-right --count develop...forgejo/develop
0	590
```

### src/pages/logistics-requests/components/PlacePicker.tsx

```
import { useMemo, useState } from 'react';
import { Check, ChevronDown, ChevronRight, PlusIcon, Warehouse } from 'lucide-react';
import { Badge } from '@/components/ui/badge';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import { Popover, PopoverContent, PopoverTrigger } from '@/components/ui/popover';
import { matchesName } from '@/lib/keyboardLayout';
import { cn } from '@/lib/utils';
import type { LogisticsLocationGroup, LogisticsLocationNode } from '@/api/logisticsRequests';
import { LocationFeature, StorageRelation } from '@/types/api';

interface Props {
  groups: LogisticsLocationGroup[];
  loading: boolean;
  /** Id of the picked location; null for a typed place or when nothing is picked. */
  value: number | null;
  /** The name shown on the button: the picked location or the typed text. */
  name: string;
  onPick: (location: LogisticsLocationNode) => void;
  onType: (text: string) => void;
  error?: boolean;
  /** Test id part: `from` or `to`. */
  side: string;
}

/** Keeps a branch while it or something below it matches; a matching node keeps its whole subtree. */
function filterNodes(nodes: LogisticsLocationNode[], query: string): LogisticsLocationNode[] {
  if (!query) return nodes;
  return nodes.flatMap((node) => {
    const children = filterNodes(node.children, query);
    const selfMatches = matchesName(node.name, query);
    if (!selfMatches && children.length === 0) return [];
    return [{ ...node, children: selfMatches ? node.children : children }];
  });
}

const flatten = (nodes: LogisticsLocationNode[]): LogisticsLocationNode[] =>
  nodes.flatMap((node) => [node, ...flatten(node.children)]);

interface RowProps {
  node: LogisticsLocationNode;
  depth: number;
  value: number | null;
  expanded: Set<number>;
  forceExpand: boolean;
  side: string;
  onToggle: (id: number) => void;
  onSelect: (node: LogisticsLocationNode) => void;
}

function Row({ node, depth, value, expanded, forceExpand, side, onToggle, onSelect }: RowProps) {
  const hasChildren = node.children.length > 0;
  const isOpen = forceExpand || expanded.has(node.id);
  const selected = value === node.id;
  const disabled = !!node.features && !node.features.includes(LocationFeature.RELOCATIONS);
  return (
    <>
      <div
        className={cn(
          'flex min-h-11 w-full items-center gap-1.5 rounded-sm pr-2 text-sm',
          !disabled && 'hover:bg-accent hover:text-accent-foreground',
          selected && 'bg-accent font-medium text-accent-foreground'
        )}
        style={{ paddingLeft: `${8 + depth * 18}px` }}
      >
        {hasChildren ? (
          <button
            type="button"
            aria-label={isOpen ? 'Згорнути' : 'Розгорнути'}
            className="flex h-8 w-6 shrink-0 cursor-pointer items-center justify-center text-muted-foreground"
            data-testid={`logistics-place-${side}-toggle-${node.id}`}
            onClick={() => onToggle(node.id)}
          >
            <ChevronRight className={cn('h-4 w-4 transition-transform', isOpen && 'rotate-90')} />
          </button>
        ) : (
          <span className="w-6 shrink-0" />
        )}
        <button
          type="button"
          className={cn(
            'flex min-h-11 min-w-0 flex-1 items-center gap-1.5 text-left',
            disabled ? 'cursor-default text-muted-foreground' : 'cursor-pointer'
          )}
          aria-disabled={disabled}
          data-testid={`logistics-place-${side}-option-${node.id}`}
          onClick={() => (disabled ? hasChildren && onToggle(node.id) : onSelect(node))}
        >
          <span className="flex h-4 w-4 shrink-0 items-center justify-center">
            {selected && <Check className="h-3.5 w-3.5" />}
          </span>
          <span className="break-words">{node.name}</span>
          {node.relation === StorageRelation.EXTERNAL && (
            <span className="ml-auto shrink-0 text-xs text-muted-foreground">зовнішня</span>
          )}
        </button>
      </div>
      {hasChildren &&
        isOpen &&
        node.children.map((child) => (
          <Row
            key={child.id}
            node={child}
            depth={depth + 1}
            value={value}
            expanded={expanded}
            forceExpand={forceExpand}
            side={side}
            onToggle={onToggle}
            onSelect={onSelect}
          />
        ))}
    </>
  );
}

export function PlacePicker({ groups, loading, value, name, onPick, onType, error, side }: Props) {
  const [open, setOpen] = useState(false);
  const [search, setSearch] = useState('');
  const [expanded, setExpanded] = useState<Set<number>>(new Set());
  const [openGroups, setOpenGroups] = useState<Set<string>>(new Set());
  const query = search.trim();
  const forceExpand = query.length > 0;

  const filtered = useMemo(
    () =>
      groups
        .map((group) => ({ ...group, locations: filterNodes(group.locations, query) }))
        .filter((group) => group.locations.length > 0),
    [groups, query]
  );
  const exactMatch = useMemo(
    () =>
      groups
        .flatMap((group) => flatten(group.locations))
        .some((node) => node.name.trim().toLowerCase() === query.toLowerCase()),
    [groups, query]
  );

  const toggle = (id: number) =>
    setExpanded((current) => {
      const next = new Set(current);
      if (!next.delete(id)) next.add(id);
      return next;
    });
  const toggleGroup = (code: string) =>
    setOpenGroups((current) => {
      const next = new Set(current);
      if (!next.delete(code)) next.add(code);
      return next;
    });

  const close = () => {
    setOpen(false);
    setSearch('');
  };

  return (
    <Popover
      open={open}
      onOpenChange={(next) => {
        setOpen(next);
        if (next) {
          setExpanded(new Set());
          setOpenGroups(new Set());
        } else setSearch('');
      }}
    >
      <PopoverTrigger asChild>
        <Button
          type="button"
          variant="outline"
          role="combobox"
          aria-expanded={open}
          aria-invalid={error}
          disabled={loading}
          className={cn(
            'h-auto min-h-11 w-full justify-between bg-background py-1.5 font-normal whitespace-normal',
            error && 'border-destructive'
          )}
          data-testid={`logistics-place-${side}-trigger`}
        >
          <span className="flex min-w-0 items-center gap-1.5">
            <Warehouse className="h-4 w-4 shrink-0 opacity-50" />
            <span className={cn('break-words text-left', !name && 'text-muted-foreground')}>
              {loading ? 'Завантаження…' : name || 'Оберіть локацію або впишіть свій варіант'}
            </span>
          </span>
          <ChevronDown className="ml-1 h-4 w-4 shrink-0 opacity-50" />
        </Button>
      </PopoverTrigger>
      <PopoverContent className="w-(--radix-popover-trigger-width) min-w-72 p-0" align="start">
        <div className="border-b p-1.5">
          <Input
            autoFocus
            placeholder="Пошук або свій текст..."
            value={search}
            className="h-11"
            data-testid={`logistics-place-${side}-search`}
            onChange={(e) => setSearch(e.target.value)}
          />
        </div>
        <div className="scrollbar-thin max-h-80 overflow-y-auto p-1">
          {query && !exactMatch && (
            <button
              type="button"
              className="flex min-h-11 w-full cursor-pointer items-center gap-1.5 rounded-sm px-2 text-left text-sm hover:bg-accent"
              data-testid={`logistics-place-${side}-type`}
              onClick={() => {
                onType(query);
                close();
              }}
            >
              <PlusIcon className="h-4 w-4 shrink-0" />
              Вписати «{query}»
            </button>
          )}
          {filtered.length === 0 ? (
            <p className="py-6 text-center text-sm text-muted-foreground">
              У довідниках такого немає.
            </p>
          ) : (
            filtered.map((group) => {
              const groupOpen = forceExpand || openGroups.has(group.code);
              return (
                <div key={group.code} data-testid={`logistics-place-${side}-group-${group.code}`}>
                  <button
                    type="button"
                    className="flex min-h-11 w-full cursor-pointer items-center gap-1.5 px-2 text-left text-xs font-semibold tracking-wide text-muted-foreground uppercase"
                    aria-expanded={groupOpen}
                    data-testid={`logistics-place-${side}-group-${group.code}-toggle`}
                    onClick={() => toggleGroup(group.code)}
                  >
                    <ChevronRight
                      className={cn('h-3.5 w-3.5 transition-transform', groupOpen && 'rotate-90')}
                    />
                    {group.name}
                    <Badge variant="outline" className="ml-auto font-normal">
                      {flatten(group.locations).length}
                    </Badge>
                  </button>
                  {groupOpen &&
                    group.locations.map((node) => (
                      <Row
                        key={node.id}
                        node={node}
                        depth={0}
                        value={value}
                        expanded={expanded}
                        forceExpand={forceExpand}
                        side={side}
                        onToggle={toggle}
                        onSelect={(picked) => {
                          onPick(picked);
                          close();
                        }}
                      />
                    ))}
                </div>
              );
            })
          )}
        </div>
      </PopoverContent>
    </Popover>
  );
}

```

### src/pages/logistics-requests/components/CargoNameField.tsx

```
import { useCallback, useEffect, useRef, useState } from 'react';
import { Loader2 } from 'lucide-react';
import { Input } from '@/components/ui/input';
import { cn } from '@/lib/utils';
import { logisticsRequestsApi, type LogisticsCargoOption } from '@/api/logisticsRequests';
import { formatNumber, toResource, type CargoResource } from '../cargoDraft';

const PAGE_SIZE = 20;

interface Props {
  /** Test id part, the cargo's position. */
  testId: string;
  name: string;
  resource: CargoResource | null;
  /** The departure location: its stock is offered first. */
  storageId: number | null;
  error: boolean;
  onChange: (name: string, resource: CargoResource | null) => void;
}

export function CargoNameField({ testId, name, resource, storageId, error, onChange }: Props) {
  const [open, setOpen] = useState(false);
  const [loading, setLoading] = useState(false);
  const [loadingMore, setLoadingMore] = useState(false);
  const [options, setOptions] = useState<LogisticsCargoOption[]>([]);
  const [page, setPage] = useState(0);
  const [hasMore, setHasMore] = useState(false);
  const wrapper = useRef<HTMLDivElement>(null);
  // A newer search or page makes an older answer useless.
  const latest = useRef(0);

  const fetchPage = useCallback(
    (pageNumber: number) =>
      logisticsRequestsApi.getCargoOptions({
        storageId: storageId ?? undefined,
        q: name.trim() || undefined,
        page: pageNumber,
        size: PAGE_SIZE,
      }),
    [name, storageId]
  );

  useEffect(() => {
    if (!open) return;
    const request = ++latest.current;
    const timer = setTimeout(async () => {
      setLoading(true);
      try {
        const found = await fetchPage(0);
        if (request !== latest.current) return;
        setOptions(found);
        setPage(0);
        setHasMore(found.length >= PAGE_SIZE);
      } catch (e) {
        console.error(e);
      } finally {
        if (request === latest.current) setLoading(false);
      }
    }, 250);
    return () => clearTimeout(timer);
  }, [open, fetchPage]);

  const loadMore = async () => {
    if (!hasMore || loading || loadingMore) return;
    const request = latest.current;
    setLoadingMore(true);
    try {
      const found = await fetchPage(page + 1);
      if (request !== latest.current) return;
      setOptions((current) => [...current, ...found]);
      setPage(page + 1);
      setHasMore(found.length >= PAGE_SIZE);
    } catch (e) {
      console.error(e);
    } finally {
      setLoadingMore(false);
    }
  };

  const onScroll = (e: React.UIEvent<HTMLDivElement>) => {
    const { scrollTop, scrollHeight, clientHeight } = e.currentTarget;
    if (scrollHeight - scrollTop - clientHeight < 80) loadMore();
  };

  const inStock = options.filter((option) => option.stockAmount !== null);
  const inDictionary = options.filter((option) => option.stockAmount === null);
  const typed = name.trim() !== '' && resource === null;

  const pick = (option: LogisticsCargoOption) => {
    onChange(option.name, toResource(option));
    setOpen(false);
  };

  const renderOption = (option: LogisticsCargoOption) => (
    <button
      key={option.resourceId}
      type="button"
      className="flex min-h-11 w-full cursor-pointer items-center justify-between gap-2 rounded-md px-2 text-left text-sm hover:bg-accent"
      data-testid={`logistics-cargo-${testId}-option-${option.resourceId}`}
      onClick={() => pick(option)}
    >
      <span className="break-words">{option.name}</span>
      <span className="shrink-0 text-xs text-muted-foreground">
        {option.stockAmount !== null
          ? `${formatNumber(option.stockAmount)} ${option.unit ?? ''}`
          : option.unitWeightKg
            ? `${formatNumber(option.unitWeightKg)} кг/${option.unit ?? 'од.'}`
            : 'без ваги'}
      </span>
    </button>
  );

  return (
    <div
      ref={wrapper}
      className="relative space-y-1"
      onBlur={(e) => {
        if (!wrapper.current?.contains(e.relatedTarget as Node | null)) setOpen(false);
      }}
    >
      <Input
        value={name}
        maxLength={255}
        placeholder="Почніть вводити назву"
        aria-invalid={error}
        className={cn('h-11', error && 'border-destructive')}
        data-testid={`logistics-cargo-${testId}-name`}
        onFocus={() => setOpen(true)}
        onChange={(e) => {
          onChange(e.target.value, null);
          setOpen(true);
        }}
      />
      {open && (
        <div
          className="scrollbar-thin absolute z-30 max-h-72 w-full overflow-y-auto rounded-lg border bg-popover p-1 shadow-md"
          data-testid={`logistics-cargo-${testId}-options`}
          onScroll={onScroll}
        >
          {loading && (
            <div className="flex justify-center p-2">
              <Loader2 className="h-4 w-4 animate-spin text-muted-foreground" />
            </div>
          )}
          {inStock.length > 0 && (
            <>
              <p className="px-2 pt-1 text-xs font-medium text-muted-foreground">Із залишків</p>
              {inStock.map(renderOption)}
            </>
          )}
          {inDictionary.length > 0 && (
            <>
              <p className="px-2 pt-1 text-xs font-medium text-muted-foreground">
                З довідника ресурсів
              </p>
              {inDictionary.map(renderOption)}
            </>
          )}
          {loadingMore && (
            <div className="flex justify-center p-2">
              <Loader2 className="h-4 w-4 animate-spin text-muted-foreground" />
            </div>
          )}
          {!loading && options.length === 0 && (
            <p className="p-2 text-sm text-muted-foreground">
              Такого ресурсу немає. У заявку піде ваш текст.
            </p>
          )}
        </div>
      )}
      {resource && (
        <p className="text-xs text-muted-foreground" data-testid={`logistics-cargo-${testId}-unit`}>
          {resource.unitWeightKg
            ? `1 ${resource.unit ?? 'од.'} = ${formatNumber(resource.unitWeightKg)} кг`
            : 'Вага одиниці не вказана, вкажіть вагу вручну.'}
        </p>
      )}
      {typed && !open && (
        <p className="text-xs text-muted-foreground">
          Такого ресурсу немає. У заявку піде ваш текст, вагу вкажіть вручну.
        </p>
      )}
    </div>
  );
}

```

### src/pages/logistics-requests/routeDraft.ts

```
import type {
  LogisticsPlaceRequest,
  LogisticsStorageAddress,
  LogisticsPlace,
} from '@/api/logisticsRequests';
import { StorageRelation } from '@/types/api';

/** Id of a place the user typed: it is not in the dictionary but must stay truthy for the picker. */
export const TYPED_PLACE_ID = -1;

export interface PlaceDraft {
  /** Null while nothing is picked. */
  storageId: number | null;
  name: string;
  /** Null for a typed place. */
  relation: StorageRelation | null;
  /** Saved addresses of an external location. */
  addresses: LogisticsStorageAddress[];
  address: string;
  /** The saved address that the text equals. */
  addressId: number | null;
}

export type PlaceKind = 'internal' | 'external' | 'typed';

export interface RouteDraft {
  from: PlaceDraft;
  to: PlaceDraft;
  /** YYYY-MM-DD */
  loadingDate: string;
  /** HH:mm */
  loadingTime: string;
}

export const emptyPlace = (): PlaceDraft => ({
  storageId: null,
  name: '',
  relation: null,
  addresses: [],
  address: '',
  addressId: null,
});

export const emptyRoute = (): RouteDraft => ({
  from: emptyPlace(),
  to: emptyPlace(),
  loadingDate: '',
  loadingTime: '',
});

export const hasPlace = (place: PlaceDraft) => place.name.trim() !== '';

export const placeKind = (place: PlaceDraft): PlaceKind =>
  place.storageId === null
    ? 'typed'
    : place.relation === StorageRelation.EXTERNAL
      ? 'external'
      : 'internal';

/** One address, picked at once: the keeper has nothing to choose. */
export const pickLocation = (
  storageId: number,
  name: string,
  relation: StorageRelation | null,
  addresses: LogisticsStorageAddress[]
): PlaceDraft => {
  const place: PlaceDraft = { storageId, name, relation, addresses, address: '', addressId: null };
  if (placeKind(place) === 'external' && addresses.length === 1) {
    return { ...place, address: addresses[0].address, addressId: addresses[0].id };
  }
  return place;
};

export const typePlace = (name: string): PlaceDraft => ({ ...emptyPlace(), name: name.trim() });

/** Text of an address that was typed or picked; changing it drops the link to the saved one. */
export const changeAddress = (place: PlaceDraft, address: string): PlaceDraft => {
  const saved = place.addresses.find((item) => item.address === address);
  return { ...place, address, addressId: saved?.id ?? null };
};

/**
 * The place after the addresses of its location were edited: a picked saved address follows the change and is
 * dropped with the removed one; a text the user typed stays.
 */
export const withSavedAddresses = (
  place: PlaceDraft,
  addresses: LogisticsStorageAddress[]
): PlaceDraft => {
  if (place.addressId !== null) {
    const picked = addresses.find((item) => item.id === place.addressId);
    return {
      ...place,
      addresses,
      address: picked?.address ?? '',
      addressId: picked?.id ?? null,
    };
  }
  return changeAddress({ ...place, addresses }, place.address);
};

const sameText = (text: string) => text.trim().replace(/\s+/g, ' ').toLowerCase();

export type AddressNote = 'locked' | 'saved' | 'new' | 'once' | 'none' | 'count';

/** What to tell under the address field. */
export const addressNote = (place: PlaceDraft): AddressNote => {
  const kind = placeKind(place);
  if (kind === 'internal') return 'locked';
  if (kind === 'typed') return place.address.trim() ? 'once' : 'none';
  if (place.addressId !== null) return 'saved';
  if (place.address.trim()) return 'new';
  return place.addresses.length ? 'count' : 'none';
};

export const toPlaceRequest = (place: PlaceDraft): LogisticsPlaceRequest => {
  const kind = placeKind(place);
  if (kind === 'internal') return { storageId: place.storageId };
  if (kind === 'typed') return { name: place.name.trim(), address: place.address.trim() };
  return place.addressId !== null
    ? { storageId: place.storageId, addressId: place.addressId }
    : { storageId: place.storageId, address: place.address.trim() };
};

/** A sent place back in the form, for editing. */
export const fromSentPlace = (
  place: LogisticsPlace,
  storageId: number | null,
  location: { relation: StorageRelation | null; addresses: LogisticsStorageAddress[] } | null
): PlaceDraft => ({
  storageId,
  name: place.name,
  relation: location?.relation ?? null,
  addresses: location?.addresses ?? [],
  address: place.address ?? '',
  addressId: place.addressId,
});

export type RouteField = 'fromName' | 'toName';

export const ROUTE_FIELD_ERROR: Record<RouteField, string> = {
  fromName: 'Вкажіть, звідки везти',
  toName: 'Вкажіть, куди везти',
};

export const SAME_PLACE_ERROR = 'Місця погрузки й вивантаження мають бути різними';

/** Empty required fields of the route. */
export function routeFieldErrors(route: RouteDraft): Partial<Record<RouteField, string>> {
  const errors: Partial<Record<RouteField, string>> = {};
  if (!hasPlace(route.from)) errors.fromName = ROUTE_FIELD_ERROR.fromName;
  if (!hasPlace(route.to)) errors.toName = ROUTE_FIELD_ERROR.toName;
  return errors;
}

/** Both ends are the same place: the same location, or the same typed name, with the same address. */
export function isSamePlace(route: RouteDraft): boolean {
  const { from, to } = route;
  if (!hasPlace(from) || !hasPlace(to)) return false;
  const sameName =
    from.storageId !== null && to.storageId !== null
      ? from.storageId === to.storageId
      : sameText(from.name) === sameText(to.name);
  return sameName && sameText(from.address) === sameText(to.address);
}

```

### src/pages/logistics-requests/requestDraft.ts

```
import {
  logisticsRequestsApi,
  type LogisticsLocation,
  type LogisticsPlace,
  type LogisticsRequestRequest,
  type LogisticsRequestResponse,
} from '@/api/logisticsRequests';
import { StorageRelation } from '@/types/api';
import {
  newPallet,
  toCargoRequest,
  type CargoDraft,
  type PalletDraft,
  dimsVolumeM3,
} from './cargoDraft';
import { fromSentPlace, toPlaceRequest, type PlaceDraft, type RouteDraft } from './routeDraft';

export const toRequestBody = (
  route: RouteDraft,
  cargo: CargoDraft[],
  comment: string,
  version: number | null
): LogisticsRequestRequest => ({
  from: toPlaceRequest(route.from),
  to: toPlaceRequest(route.to),
  loadingDate: route.loadingDate || null,
  loadingTime: route.loadingTime || null,
  cargo: cargo.map(toCargoRequest),
  comment: comment.trim() || null,
  version,
});

const text = (value: number | null | undefined) => (value ? String(value) : '');

function toPalletDrafts(item: LogisticsRequestResponse['cargo'][number]): PalletDraft[] {
  const rows = item.pallets ?? [];
  if (rows.length === 0) return [newPallet(null)];
  return rows.map((row) => ({
    key: crypto.randomUUID(),
    count: String(row.count),
    palletSizeId: row.palletSizeId,
    pieces: String(row.piecesPerPallet),
    weightKg: row.weightManual ? String(row.palletWeightKg) : '',
    manual: row.weightManual,
    dims: row.dims,
  }));
}

/** A sent cargo back in the form. The unit name of a resource is not kept in a request. */
export function toCargoDrafts(request: LogisticsRequestResponse): CargoDraft[] {
  return request.cargo.map((item) => ({
    key: crypto.randomUUID(),
    type: item.cargoType,
    name: item.name,
    resource:
      item.resourceId === null
        ? null
        : {
            resourceId: item.resourceId,
            unit: null,
            unitWeightKg: item.pallets?.[0]?.unitWeightKg ?? null,
          },
    lengthM: text(item.lengthM),
    // A volume equal to the calculated one keeps following the dimensions.
    volumeM3: item.volumeM3 === dimsVolumeM3(item.dims) ? '' : text(item.volumeM3),
    weightKg: item.cargoType === 'PALLET' ? '' : text(item.weightKg),
    dims: item.dims,
    pallets: toPalletDrafts(item),
  }));
}

/** The location of a sent place with its saved addresses; the request keeps only the name. */
async function findLocation(
  storageId: number | null,
  place: LogisticsPlace
): Promise<LogisticsLocation | null> {
  if (storageId === null) return null;
  const found = await logisticsRequestsApi.getLocations({ q: place.name, size: 50 });
  return found.find((location) => location.id === storageId) ?? null;
}

async function toPlaceDraft(storageId: number | null, place: LogisticsPlace): Promise<PlaceDraft> {
  const location = await findLocation(storageId, place);
  // A location that is no longer offered keeps its sent address, so it counts as external.
  const relation =
    location?.relation ?? (place.address ? StorageRelation.EXTERNAL : StorageRelation.INTERNAL);
  return fromSentPlace(place, storageId, {
    relation: storageId === null ? null : relation,
    addresses: location?.addresses ?? [],
  });
}

export async function toRouteDraft(request: LogisticsRequestResponse): Promise<RouteDraft> {
  const [from, to] = await Promise.all([
    toPlaceDraft(request.fromStorageId, request.from),
    toPlaceDraft(request.toStorageId, request.to),
  ]);
  return {
    from,
    to,
    loadingDate: request.loadingDate ?? '',
    loadingTime: request.loadingTime?.slice(0, 5) ?? '',
  };
}

/** Names of the external locations that got a new address from this request. */
export const newAddressLocations = (route: RouteDraft): string[] =>
  [route.from, route.to]
    .filter(
      (place) =>
        place.storageId !== null &&
        place.relation === StorageRelation.EXTERNAL &&
        place.addressId === null &&
        !!place.address.trim()
    )
    .map((place) => place.name);

```
