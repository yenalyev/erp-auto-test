# Forgejo: джерела контракту та реалізації

25.11.2026. Fetch обох Forgejo remotes успішний. Робочі дерева містять сторонні зміни, тому checkout/merge не виконувалися; код прочитано через git show/git grep forgejo/develop. URL чинних remotes не змінені. Наявність origin GitLab не використовувалася як джерело актуального develop.

## Backend

- URL: https://forgejo.faita.army/CandyShop/candyshop-backend.git, remote forgejo.
- Робоча гілка: codex/planerka; HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`.
- Отриманий і фактично прочитаний develop: `0763440acbf03bcb6bc988c830c1de65ef1b353d`.
- Локальний develop проти Forgejo: 0 локальних / 239 віддалених комітів. 53 змінені tracked файли та untracked активи; дерево не чисте.
- `src/main/java/org/pm/tk/dto/response/StorageRegionResourceResponse.java`: regionId, resourceId, name, createdAt, createdBy, **Boolean active**.

## Frontend

- URL: https://forgejo.faita.army/CandyShop/candyshop-frontend.git, remote forgejo.
- Робоча гілка: codex/planerka; HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`.
- Отриманий і фактично прочитаний develop: `0a53af8abe5a5807d4ff64e7fdc0a3ab3526a6bd` (fetch оновив попередній bf9fb279).
- Локальний develop проти Forgejo: 0 локальних / 332 віддалених комітів. 34 змінені tracked файли та untracked активи; дерево не чисте.
- `src/pages/storage/components/RegionResourcesTab.tsx`: active з `r.active !== false`; архівний рядок має приглушену назву та бейдж «Неактивний» (рядки 214–223), без line-through та «Архів». Це відрізняється від погодженого AC-02; очікування не змінене.
- `RegionStorageTab.tsx`: приглушення й «Неактивна» узгоджуються з погодженим правилом локацій.

Цей огляд не доводить розгорнуту ревізію dev. Висновок про живий продукт визначається лише фактичним прогоном. Продуктовий код не редагувався.
