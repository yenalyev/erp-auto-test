# CPMA-6637: підтверджені проблеми під роллю керівника служби

<!-- APPROVED FOREIGN CATEGORY READ -->
> **Рішення користувача 18.12.2026:** API-читання категорій чужої служби керівником іншої служби/локації з 200 не є багом. Попередній висновок щодо витоку відкликано; історичні результати нижче збережені за старим контрактом. [Актуальний список — 3 проблеми](../CPMA-6637-remaining-head-r1/confirmed-problems.md), [погоджена вимога](../../../REQ-EQU-SCAT.md).


**Під штатною роллю «Керівник локації (служби)» підтверджено всі чотири решти груп проблем.** Ретест ERP dev: **2 PASS / 6 FAIL / 0 SKIP**, configuration failures=0; cleanup **8/8 PASS**. Framework після змін: **193 PASS / 0 FAIL / 0 SKIP**, зокрема `RegressionSuiteCompletenessTest`.

Дата: 17.12.2026, Europe/Kyiv. Frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`; фактичні endpoints підтверджені runner log. Production ERP не використовувався. Роботу агента завершено з доведеними дефектами, стан продукту в перевіреному scope — FAIL.

## Роль і ізоляція

У кожному з восьми сценаріїв API підтвердив системну роль «Керівник локації» й рівно один LOCATION grant на динамічно створену локацію. Жодних вручну доданих permission keys. ADMIN лише готує дані та читає контрольний стан; усі перевірювані дії виконує керівник локації/служби.

Для перевірки API/GUI ізоляції роль призначена на B або звичайну фізичну локацію без equipment.read/update на A. Для вітрини/Excel/переходу — на службу A, без equipment.update фізичної target та служби B. Role definitions, grants та effective permissions збережені. Parent/control/service локації, обладнання, категорії й актори створені fixtures лише для цього запуску; cleanup повторно прочитав порожні довідники, прибране майно/отримання, архівовані моделі/локації та деактивованих користувачів. Configuration failures відсутні.

## Оновлений список підтверджених проблем

### 1. Керівник іншої служби або локації читає чужий довідник через API

Кроки: створити категорію у A; надати користувачеві штатну роль лише на B або звичайну локацію; GET `/services/{A}/categories`.

Expected: 403/404, категорії A приховані. Actual: **200** з назвами, кількістю та іншими полями категорій A. Перевірено обидва типи актора. Мутації чужої категорії (rename/delete/assign, чужий ID у власному path) повернули **403/404**; контрольні GET не виявили змін. Вплив: розкривається внутрішня класифікація чужої служби. AC-13; API-005/006 — FAIL. UI-012/014 — PASS: у власному UI чужі категорії не показуються.

### 2. У вітрині керівника служби немає категорійної колонки, бейджа та фільтра

Кроки: ADMIN готує позначене A майно з категорією; керівник A перейменовує категорію в UI й відкриває Майно служби.

Expected: актуальний бейдж категорії, колонка «Категорія служби» після загальної категорії, відповідний категорійний фільтр. Actual: GET підтверджує нову назву, але рядок майна не показує її; колонка й dropdown відсутні. Обидва controls перевірені незалежними assert, headers/comboboxes збережені. Вплив: користувач не бачить і не фільтрує внутрішню розмітку у вітрині. AC-04/11; UI-003/009 — FAIL.

### 3. Excel вітрини керівника служби не містить категорії служби

Кроки: відкрити вітрину з категоризованим майном → реальна кнопка «Експорт в Excel» → прочитати завантажений XLSX.

Expected: заголовок «Категорія служби» і значення категорії відповідного інвентарного номера. Actual: серед заголовків такого поля немає; файл успішно завантажений і прочитаний POI, оригінал XLSX збережений. Вплив: внутрішня класифікація відсутня у звіті. AC-15; UI-011 — FAIL.

### 4. Перехід за кількістю відкриває фізичне майно замість вітрини служби

Кроки: у довіднику A категорія має count=1 для віддаленого позначеного майна; керівник A натискає число.

Expected: категорійно відфільтрована вітрина Майно служби з цією одиницею. Actual: `/equipment?serviceCategory={id}`; після завантаження таблиці віддалене позначене майно не показано. URL, remoteVisible=false та count=1 збережені одним доказом; обладнання за GET не змінилося. Вплив: перехід не дозволяє знайти позначене майно поза фізичною локацією служби. AC-11; UI-010 — FAIL.

## Відкликана попередня проблема №2

Заборона створення категорій для керівника служби **не є підтвердженою проблемою**. Попередній окремий ретест штатної ролі дав 2 PASS (API CRUD/assignment та UI create/search); у її definition вже є equipment.update на службі. Старий 403 отримано для іншого актора без цієї ролі. [Рольовий ретест і виправлення висновку](../CPMA-6637-service-head-r1/report.md). Первинні вимоги не змінювалися під результати; широке формулювання про будь-якого співробітника цими ретестами не доведене.

## AC → TC → метод → фактичний результат

TC у таблиці мають префікс TC-EQU-SCAT-. Первинні ID/AC та історія збережені.

| AC у цьому ретесті | TC | Метод | Результат |
|---|---|---|---|
| AC-13 | API-005 | `locationEditorCannotReadServiceCategoryDirectory` | **FAIL** |
| AC-13 | API-006 | `foreignServiceCannotReadOrMutateCategory` | **FAIL** |
| AC-04 | UI-003 | `renameAppearsOnServiceAsset` | **FAIL** |
| AC-11 | UI-009 | `serviceAssetsColumnAndCombinedCategoryFilters` | **FAIL** |
| AC-11 | UI-010 | `countLinkOpensServiceAssetsFilteredByCategory` | **FAIL** |
| AC-15 | UI-011 | `downloadedExcelContainsServiceCategoryAndValue` | **FAIL** |
| AC-13 | UI-012 | `locationEditorCannotSeePrivateServiceCategory` | **PASS** |
| AC-13 | UI-014 | `serviceBDirectoryShowsOnlyOwnCategories` | **PASS** |

AC-13: прямий API — FAIL, UI ізоляція — PASS; це не взаємовиключні результати. AC-04/11/15 — FAIL на доведених дефектах. Застосування/комбінування категорійного фільтра заблоковане відсутніми controls; значення категорії в Excel не перевіряється далі через відсутній заголовок. Новий прогін не підтверджує ADMIN AC-14: UI-009 зберігає цей первинний зв’язок для попереднього ADMIN доказу, у поточному role scope перевірено AC-11. Інші AC та повна ERP-регресія не входили в цей ретест. Наявність очікуваних FAIL не є помилкою тестового фреймворку.

## Докази й синхронізація TCM

- [Foreign service category access responses](evidence/cpma-6637-remaining-head-r1/d09e35db-aabe-48d5-987a-5f5c18a43644-attachment.json)
- [Forbidden category directory](evidence/cpma-6637-remaining-head-r1/8d28d6fb-8761-4c6d-ab24-e52d0cef451e-attachment.json)
- [Service category columns and filters](evidence/cpma-6637-remaining-head-r1/b93a344e-2083-45c4-9f68-936a19dff35e-attachment.json)
- [Category count drilldown](evidence/cpma-6637-remaining-head-r1/d9d277d2-cdeb-49e2-9ffb-e4896c932df5-attachment.json)
- [CPMA-6637 downloaded Excel](evidence/cpma-6637-remaining-head-r1/d78c11c7-ca33-44b3-9eef-651256556db3-attachment.xlsx)
- [TC-EQU-SCAT-UI-010 — count drilldown destination](evidence/cpma-6637-remaining-head-r1/aeaa2ef8-e458-4b4d-9eab-910f88c17bb3-attachment.png)
- [TC-EQU-SCAT-UI-003 — renamed service category in assets](evidence/cpma-6637-remaining-head-r1/445850c6-6ac5-445f-a775-24e85fc3a1e2-attachment.png)
- [TC-EQU-SCAT-UI-011 — export service assets](evidence/cpma-6637-remaining-head-r1/36a87dba-d395-4f3d-8d91-6c71216d7bf2-attachment.png)
- [TC-EQU-SCAT-UI-009 — actual service assets columns and filters](evidence/cpma-6637-remaining-head-r1/019e381a-46c2-4432-b383-60cdc145cda8-attachment.png)
- [Повні результати, role proofs, cleanup та всі скріншоти](cpma-6637-remaining-head-r1-actual-results.md)
- [Розібрані headers, URL та API відповіді](confirmed-ui-and-export-evidence.md)
- [API автотести](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java), [UI автотести](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java)
- **production**: [REQ/AC](http://tcm.local/features/239), [новий прогін](http://tcm.local/test-runs/768) — 2 PASS / 6 FAIL.
  - [TC-EQU-SCAT-API-005](http://tcm.local/test-cases/3035) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-API-006](http://tcm.local/test-cases/3036) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-003](http://tcm.local/test-cases/3041) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-009](http://tcm.local/test-cases/3050) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-010](http://tcm.local/test-cases/3047) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-011](http://tcm.local/test-cases/3048) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-012](http://tcm.local/test-cases/3049) — PASS; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-014](http://tcm.local/test-cases/3060) — PASS; role scope й автоматизацію повторно прочитано.
  - [Фінальний readback](production-final-verified.md); історія не змінювалася при оновленні передумов.
- **stage**: [REQ/AC](http://localhost:18100/features/169), [новий прогін](http://localhost:18100/test-runs/440) — 2 PASS / 6 FAIL.
  - [TC-EQU-SCAT-API-005](http://localhost:18100/test-cases/1969) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-API-006](http://localhost:18100/test-cases/1970) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-003](http://localhost:18100/test-cases/1974) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-009](http://localhost:18100/test-cases/1981) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-010](http://localhost:18100/test-cases/1983) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-011](http://localhost:18100/test-cases/1982) — FAIL; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-012](http://localhost:18100/test-cases/1984) — PASS; role scope й автоматизацію повторно прочитано.
  - [TC-EQU-SCAT-UI-014](http://localhost:18100/test-cases/1994) — PASS; role scope й автоматизацію повторно прочитано.
  - [Фінальний readback](stage-final-verified.md); історія не змінювалася при оновленні передумов.
