# Ревізії SUT і контракт реалізації

Джерело — Forgejo; fetch успішний для обох репозиторіїв. Dirty checkout не оновлювався, читання лише через forgejo/develop.

## ../tk

```text
codex/planerka
HEAD: 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b
Forgejo develop (прочитана ревізія): 0684b95b6710939be94cd771be1fcbb7647b52c5
https://forgejo.faita.army/CandyShop/candyshop-backend.git
develop...forgejo/develop left/right: 0	405
Dirty entries: 102
```

## ../tk-ui

```text
codex/planerka
HEAD: 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9
Forgejo develop (прочитана ревізія): ff3ad3d83f5bda8444093d1e165156086002e093
https://forgejo.faita.army/CandyShop/candyshop-frontend.git
develop...forgejo/develop left/right: 0	507
Dirty entries: 78
```

## Frontend sorting

```text

>   // null = backend default order: resources below their alert limit first, then by name
>   const [sort, setSort] = useState<{ field: InventorySortField; desc: boolean } | null>(null);
    const sortParam = useMemo(
      () => (sort ? [`${sort.field},${sort.desc ? 'desc' : 'asc'}`] : undefined),
      [sort]
>   // asc → desc → default
    const toggleSort = (field: InventorySortField) => {
      setSort((prev) =>
>       prev?.field !== field ? { field, desc: false } : !prev.desc ? { field, desc: true } : null
      );
      setPage(0);
    };


```

## Backend default priority

```text
            ORDER BY (CASE WHEN CAST(:#{#filter.getSortKey()} AS TEXT) IS NULL THEN stocks.max_weight END) DESC,
                     (CASE WHEN CAST(:#{#filter.getSortKey()} AS TEXT) = 'total_asc' THEN stocks.free_amount END),
                     (CASE WHEN CAST(:#{#filter.getSortKey()} AS TEXT) = 'total_desc' THEN stocks.free_amount END) DESC,
                     (CASE WHEN CAST(:#{#filter.getSortKey()} AS TEXT) = 'name_desc' THEN resource.name END) DESC,
                     resource.name,
                     resource.id
            """, countQuery = """
```
