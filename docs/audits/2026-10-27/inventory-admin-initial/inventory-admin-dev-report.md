# Інвентаризація для адміна — dev, 27.10.2026

Результат: 5 PASS / 3 FAIL / 0 SKIP.
Configuration/cleanup failures: 0. Скріншотів: 13.

Набір `inventory-admin`: 2 API + 6 UI, дві окремі ролі з глобальним scope ALL.
Команда: `powershell -ExecutionPolicy Bypass -File scripts/run_inventory_admin_dev.ps1`.
Каталог виконання: `target/inventory-admin-dev-20261027-verified`.

## Фактичні результати

- TC-INV-ADMIN-API-001: **PASS** (9002 ms).
- TC-INV-ADMIN-API-002: **PASS** (8344 ms).
- TC-INV-ADMIN-UI-001: **PASS** (5949 ms).
- TC-INV-ADMIN-UI-002: **PASS** (6141 ms).
- TC-INV-ADMIN-UI-003: **FAIL** (4277 ms).

```text
Expecting CharSequence elements not to be null but found one at index 0
```

- TC-INV-ADMIN-UI-004: **FAIL** (4054 ms).

```text
Expecting CharSequence elements not to be null but found one at index 0
```

- TC-INV-ADMIN-UI-005: **FAIL** (8185 ms).

```text

Expecting actual:
  [2416L, 2415L, 2414L, 765L, 615L]
to contain exactly in any order:
  [2414L, 2415L]
but the following elements were unexpected:
  [2416L, 765L, 615L]

```

- TC-INV-ADMIN-UI-006: **PASS** (14520 ms).

## Артефакти

- [Вимоги, 3 AC та 8 кейсів](../../REQ-INV-ADMIN.md).
- [Машинні результати](inventory-admin-dev-results.json).
- [TestNG](inventory-admin-evidence/testng-results.xml).
- Скріншоти — `inventory-admin-evidence/`; повні HTTP attachments — Allure каталогу виконання.
