# Ревізії SUT та контракт

Дата: 24.11.2026, Europe/Kyiv. Оновлення з Forgejo виконано в цьому виклику скіла. Обидва робочі дерева містять сторонні локальні зміни; checkout/merge не виконувалися. Продуктовий код не змінювався.

## Backend

- URL: https://forgejo.faita.army/CandyShop/candyshop-backend.git, remote `forgejo`.
- Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; дерево брудне.
- Локальна develop: `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`.
- `git fetch forgejo`: успішно. Отримано та прочитано `87f7f38f6ece9a0eb3863be2dd0144255c912fa5` (forgejo/develop). Порівняння develop...forgejo/develop: 0 власних / 232 відсутніх коміти.
- StorageRegionLocationResponse має `active`; StorageRegionResourceResponse не має поля стану. Це доказ реалізації, а не підстава змінити очікування.

## Frontend

- URL: https://forgejo.faita.army/CandyShop/candyshop-frontend.git, remote `forgejo`.
- Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; дерево брудне.
- Локальна develop: `3d7bbc089eb320b8918e7a43f79492023f13a836`.
- `git fetch forgejo`: успішно. Отримано та прочитано `8ba02c1c043d8144cc199c7d6d93c0450e2cce3d` (forgejo/develop). Порівняння develop...forgejo/develop: 0 власних / 319 відсутніх комітів.
- `RegionStorageTab.tsx`: активність читається, архівний рядок приглушений, бейдж «Неактивна», без line-through.
- `RegionResourcesTab.tsx`: active не читається, назва у звичайній TableCell, архівного бейджа немає.
- `RegionParts.tsx`: FULL_ACCESS/REGIONS мають locations/members; RESOURCES має members/resources. Вкладка вибирається через ToggleGroup, після reload може повертатися до початкової.
- `StorageHierarchyView.tsx`: архівна назва містить line-through; `StorageDetailsDialog.tsx`: бейдж «Архів».

Читання виконано через `git show` / `git grep` за фіксованими SHA. Локальний код не доводить розгортання; остаточний стан продукту визначається dev-прогоном.

## Середовища

ERP: `https://dev.cukerochka.sbs`, API root `https://dev.cukerochka.sbs/server` (config/dev.properties). Production ERP не використовується.

TCM: AI API stage `http://localhost:18100`, production `http://tcm.local`, project 1. Старі MCP endpoints із попередньої конфігурації не використовуються. Production TCM DNS getaddrinfo failed; це перевірено поза sandbox. Токени беруться в пам’ять, не записуються у звіти.
