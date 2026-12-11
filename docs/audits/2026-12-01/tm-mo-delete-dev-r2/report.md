# CPMA-568. Ретест читання видаленого виготовлення

1 грудня 2026 року, ERP dev `https://dev.cukerochka.sbs`, API `/server`. Точковий ретест `tm-mo-delete-dev-20261201-r2` дав **2 PASS, 0 FAIL, 0 SKIP** і 0 збоїв конфігурації. Обидва методи збігаються з опублікованим тестовим кодом `origin/master` `50dddf965787b3df73da7dd805c8744f056024b2`. [TestNG](../../../../target/tm-mo-delete-dev-20261201-r2/surefire/testng-results.xml).

## Результати AC-03

- `TC-TM-ADJ-API-002` → `readDeletedProductionReturnsControlledClientError` → **PASS**. Виготовлення `17247` у тестовій локації `14726` було доступне до видалення. Після видалення запис зник із журналу, а залишки повернулися до початкових. Прямий `GET /api/v1/productions/17247?storageId=14726` повернув **HTTP 404** і повідомлення «Виготовлення не знайдено. Можливо, його вже видалили». У попередньому прогоні той самий сценарій повертав HTTP 500. [Відповідь dev](../../../../target/tm-mo-delete-dev-20261201-r2/allure/24c0c5f8-9819-466a-8101-146b24ef987b-attachment.txt) · [Allure](../../../../target/tm-mo-delete-dev-20261201-r2/allure/ef74bb4c-564c-4dba-a8f0-e87d2fad5409-result.json) · [Попередній прогін](../tm-mo-dev-r1/report.md).
- `TC-TM-MO-API-003` → `manufactureBothOutputsAndReverseStock` → **PASS**. Три запуски списали 3 листи з вибраної партії й оприбуткували 6 A та 9 B у різні партії. Видалення відновило вихідні залишки. [Allure](../../../../target/tm-mo-delete-dev-20261201-r2/allure/f5ddbe3e-4ec9-46a5-b526-d4c4cf20304b-result.json).

## Ревізії Forgejo

- Backend. Локальна гілка `codex/planerka` на `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` містила локальні зміни. Локальна `develop` `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a` мала 0 власних комітів і відставала на 345 від наявного `forgejo/develop`. Fetch повернув помилку авторизації. Контракт прочитано з наявного ref `73a087af7910c3a2b5b718765d5e5dd028907dd7`, де для видаленого запису додано `NotFoundException`. Свіжість backend ref не підтверджено. [Backend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend.git).
- Frontend. Fetch успішний, отримано й прочитано `957b62e38b5b06e4a75b70ed230462f4f02996bd`. Локальна `develop` `3d7bbc089eb320b8918e7a43f79492023f13a836` мала 0 власних комітів і відставала на 438. Робоча гілка `codex/planerka` на `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` містила локальні зміни. [Frontend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-frontend.git).

Обидва робочі дерева залишилися на поточних гілках. Висновок про виправлення спирається на фактичну відповідь ERP dev.

## Прибирання та TCM

У двох teardown підтверджено видалення власних виготовлень та архівацію тестових локацій і ресурсів через повторне читання. [Доказ 1](../../../../target/tm-mo-delete-dev-20261201-r2/allure/8c299e90-61e9-49a9-8790-d44e0f1b195f-attachment.txt) · [Доказ 2](../../../../target/tm-mo-delete-dev-20261201-r2/allure/c3a49b7c-3b77-460e-a633-fe77bfd50284-attachment.txt).

В обох TCM звірено AC-03 і два автоматизовані кейси. Збережені результати окремих ретестів повторно прочитано й звірено з TestNG. [Production TCM](http://tcm.local/test-runs/449) · [Stage TCM](http://localhost:18100/test-runs/146).

Ретест завершено. Виправлення HTTP 500 для прямого читання видаленого виготовлення підтверджено на dev.
