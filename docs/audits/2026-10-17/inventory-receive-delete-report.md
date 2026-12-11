# Отримання під час інвентаризації та видалення рядка

17.10.2026, 16:23–16:24 Europe/Kyiv; dev.

**Попередження про конфлікт не з’являється. Прогалину підтверджено двома
незалежними перевірками: API та UI, 0 PASS / 2 FAIL / 0 SKIP.**

## Відтворення та фактичний результат

1. На власному тестовому складі A=10/B=20/C=30; відкрита форма інвентаризації.
2. Поки форма відкрита, окремим API-запитом проведено отримання B=7.
   Поточний залишок B=27; у формі зберігся початковий snapshot B=20.
3. У формі видалено рядок B та натиснуто «Зберегти».
4. Замість очікуваного 412 сервер повернув **200**. Блок конфліктів не з’явився,
   форма повернулася до залишків. B повністю зник; A=10/C=30 без змін.
5. Процес закрився як **CLOSED**, `diff` містить **B:-27** — у тому числі
   7 одиниць, отриманих після відкриття форми.

API: склад 3720, ресурс B=5036, процес 963. UI: склад 3722,
ресурс B=5039, процес 967. Тестові залишки очищені, ресурси й локації
архівовані під час cleanup; історичні записи збережені. Cleanup пройшов.

## Причина

UI передає версії лише рядків `resources`, які залишилися у формі.
Видалений B відсутній у цьому масиві, хоча залишається в `knownResourceIds`.
Серверний `verifyInventoryVersions` перевіряє змінені версії лише для
`request.resources`; `knownResourceIds` використовується тільки для виявлення
нових ресурсів. Отримання наявного видаленого рядка обходить обидві перевірки.

Місця в read-only SUT:
- `tk/src/main/java/org/pm/tk/facade/StorageItemFacade.java:295–311`.
- `tk-ui/src/pages/inventory/InventoryEditPage.tsx:222–233`.

Backend/frontend не змінювалися. Початковий фікс видачі не покриває цей випадок.

## Покриття і TCM

- `TC-INV-CONCURRENT-API-005` — FAIL, 200 замість 412.
- `TC-INV-CONCURRENT-UI-004` — FAIL, 200 замість 412,
  `conflictVisible=false`, B зникає, diff -27.
- [TCM, прогін №126](https://tcm.lab/test-runs/126): обидва automation IDs
  зіставлено, обидва FAIL перевірені повторним читанням. Фіча `REQ-WMS-003`, AC-23.
- Нові тести очікують збереження B=27 і відкритого процесу до явного узгодження;
  цей очікуваний захист не замінено на поточну помилкову поведінку.
- Попередній прогін №125 із сімома PASS стосувався інших сценаріїв видачі.

```powershell
$env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD='1'
mvn test -Denv=dev -Dsuite=inventory-receive-delete -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false
```

Компіляція нового тестового коду — BUILD SUCCESS. Запуск — BUILD FAILURE
через дві очікувані перевірки продуктового захисту; setup і cleanup успішні.
Після прогону змінено лише текст `@Description`, щоб позначити відому прогалину.

## Докази

- [Фактичні результати та HTTP payload](inventory-receive-delete-results.json).
- [TCM payload та перевірений прогін](inventory-receive-delete-tcm.json).
- [Чернетка після видалення рядка](inventory-receive-delete-evidence/draft-row-deleted.png).
- [Після submit: попередження відсутнє, B зник](inventory-receive-delete-evidence/submit-without-conflict.png).
- Логи: `target/inventory-receive-delete-compile.log`,
  `target/inventory-receive-delete-dev.log`.
- TestNG XML: `target/inventory-receive-delete-results/`;
  Allure: `target/inventory-receive-delete-allure/`.
