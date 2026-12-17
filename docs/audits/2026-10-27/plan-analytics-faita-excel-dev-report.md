# Excel ПМ/СБС проти первинних даних FAITA — dev

27.10.2026, Europe/Kyiv. ERP `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`, ADMIN. Перевіряється імпортоване первинне джерело dev `faita.ammo_agg_v3` та довідники.

## Результат

**Фінальний прогін: 2 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0. Один автоматизований кейс `TC-PLAN-ANL-XLSX-API-005` виконано за два періоди; кожне виконання перевірило два справжні XLSX. **Усі чотири файли відповідають первинному еталону ПМ, СБС та їх суми, розбіжностей немає.** Framework — **129 PASS**, включно з `RegressionSuiteCompletenessTest` та 19 перевірками Excel-checkers.

- Вересень, 01.09–30.09.2026: 199 761 первинна подія; у кожному файлі 1 956 ресурсів та 18 одиниць підсумків.
- Квартал, 01.07–30.09.2026: 555 891 первинна подія; у кожному файлі 2 053 ресурси та 18 одиниць підсумків. Вересень входить у квартал; події цих періодів не додаються.
- Для кожного періоду: export з усіма categoryIds та page=1/size=1; прямий export без вибору ресурсів/категорій.
- Перевірено **24 270 числових usage-комірок** на двох аркушах чотирьох файлів: `usedPm`, `usedSbs`, `used`. Нулі, дроби, усі ресурси з ненульовим використанням, кратність та підсумки за одиницею охоплені.

## Той самий первинний набір

Періоди й контрольні суми прочитані з [попереднього FAITA-аудиту](plan-analytics-faita-source-dev-20261027-01-results.json), а не заново обрані за поточною датою. SHA-256 primary events, незалежних mapped/grouped сум та одиниць використаних ресурсів до/після експорту дорівнюють попереднім:

- Вересень: `3decebf9d5f8dc63d1b184bbc8805c2fdc8f34f1a2c73c5909d9c2dd74480885`.
- Квартал: `d091fed8c04785b938f8f5925673f5ee76edb8eb99f670f8bdc3adecbae2e341`.

Джерело стабільне в обох періодах. Збережено реальне покриття складених боєприпасів (70/194 події), неодиничних множників (302/1 023), переходу календарної дати UTC→Київ (18 323/58 501), боєприпасів та ініціаторів, ненульових PM/SBS/OTHER. [Контракт перерахунку](../../REQ-PLAN-ANL-FAITA-SOURCE.md).

## Незалежне порівняння Excel

Очікувані суми отримані Java oracle з raw-подій, alias, множників, ініціаторів, дерева локацій та поточних коренів. Materialized views та rows API не є еталоном usage. Новий фінальний Excel-кейс взагалі не викликає rows API.

Назва, категорія й одиниця ресурсу читаються з довідників БД у primary snapshots. Кожен рядок файлу повинен відповідати одному ще не використаному ID та точним raw-значенням ПМ/СБС/разом. Усі ресурси з ненульовими первинними витратами обов’язкові. OTHER виключено. Усі usage-комірки мають тип NUMERIC. Кожен підсумок звірено і з raw-еталоном, і з сумою рядків Excel тієї самої одиниці.

Ненульові підсумки однакові в обох варіантах експорту кожного періоду:

- Вересень, штуки: ПМ 56 465; СБС 106 237; разом 162 702.
- Вересень, кілограм: ПМ 198; СБС 1 516; разом 1 714.
- Вересень, літр: ПМ 253,5; СБС 503,36; разом 756,86.
- Квартал, штуки: ПМ 170 355; СБС 303 321; разом 473 676.
- Квартал, кілограм: ПМ 335; СБС 3 804; разом 4 139.
- Квартал, літр: ПМ 1 291,5; СБС 2 841,66; разом 4 133,16.

Назви одиниць наведено за фактичним довідником dev. Решта одиниць мають нульове використання; вони також перевірені окремо.

## Історія спроб та виправлення тесту

1. `...-01`: 0 PASS / 2 FAIL / 0 SKIP. Зайва залежність нового тесту від усіх семи API-метрик зупинила звірку: квартальна пагінація змінилася 2 053→2 054, у вересні змінився `stockTotal` ресурсу 6111. Primary signatures стабільні. TCM: [production 209](http://tcm.lab/test-runs/209), [local 266](http://localhost:18100/test-runs/266).
2. `...-02`: 1 PASS / 1 FAIL / 0 SKIP. Вересень і два його XLSX пройшли; квартал зупинився через зміну каталогу 2 058→2 057. TCM: [production 211](http://tcm.lab/test-runs/211), [local 272](http://localhost:18100/test-runs/272).
3. `...-03`: 2 PASS / 0 FAIL / 0 SKIP, чотири XLSX. Виправлено тестову залежність від живої складської активності: ідентифікація з довідників БД, кожна usage-комірка та підсумок перевіряються безпосередньо за стабільним primary. Наявний повний `assertMatches` і кейси API-001/002/003 не змінені. Додано mutation-перевірки, що неправильний ПМ/СБС, підсумок, відсутній ресурс або текстова кількість відхиляються, а зміна сторонніх залишків не змінює primary-еталон.

Усі фактичні FAIL та їх докази збережено; це були зупинки на тестових guards спільного dev, а не встановлені дефекти розподілу FAITA. Повторів після фінального PASS не проводилося.

## Файли, код і відтворення

- [Вересень, усі категорії](plan-analytics-faita-excel-dev-20261027-03-evidence/608e7148-e111-436b-bcfa-cbd426d8694f-attachment.xlsx), [вересень, без вибору](plan-analytics-faita-excel-dev-20261027-03-evidence/4a9134d1-7a02-4561-9ddf-e8838e50ee91-attachment.xlsx).
- [Квартал, усі категорії](plan-analytics-faita-excel-dev-20261027-03-evidence/1935a853-4f07-4246-aa75-b03896034209-attachment.xlsx), [квартал, без вибору](plan-analytics-faita-excel-dev-20261027-03-evidence/bbb1f2cb-97ab-41b5-a866-8052de2f1565-attachment.xlsx).
- [Фактичні результати, raw catalog, actual usage/totals і source signatures](plan-analytics-faita-excel-dev-20261027-03-results.json); SHA-256 кожного нативного XLSX перевірено проти саме перевіреного вкладення.
- [TestNG фінального dev-прогону](plan-analytics-faita-excel-dev-20261027-03-testng.xml), [framework 129 PASS](plan-analytics-faita-excel-framework-20261027-02-testng.xml).
- [Перша спроба](plan-analytics-faita-excel-dev-20261027-01-results.json), [деталі зміни залишку](plan-faita-excel-initial-instability.json), [друга спроба](plan-analytics-faita-excel-dev-20261027-02-results.json).
- [Автотест](../../../src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsFaitaSourceApiTest.java), [read-only fixture](../../../src/main/java/com/erp/fixtures/PlanFaitaSourceFixture.java), [Excel assertions](../../../src/main/java/com/erp/utils/assertions/PlanAnalyticsExportAssertions.java), [контрольні приклади](../../../src/test/java/com/erp/tests/framework/PlanAnalyticsExportContractTest.java), [контракт AC-05](../../REQ-PLAN-ANL-FAITA-EXCEL.md).

```powershell
./scripts/run_plan_analytics_usage_split_dev.ps1 -Suite plan-analytics-faita-excel -RunId <unique-run-id> -ReferenceEvidence docs/audits/2026-10-27/plan-analytics-faita-source-dev-20261027-01-results.json
```

Клас уже зареєстрований у regression, functional та domain suites. Окремий підтримуваний suite — [plan-analytics-faita-excel](../../../src/test/resources/suites/plan-analytics-faita-excel.xml).

## TCM та межі перевірки

Оновлено `REQ-PLAN-ANL-EXCEL`, AC-05, автоматизований `TC-PLAN-ANL-XLSX-API-005`. Фінальний статус кейсу PASS; один case record агрегує два TestNG-виконання та чотири файли.

- Production: [вимога 152](http://tcm.lab/features/152/detail), [кейс](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-XLSX-API-005), [фінальний прогін 214](http://tcm.lab/test-runs/214).
- Local: [вимога 152](http://localhost:18100/features/152/detail), [кейс](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-XLSX-API-005), [фінальний прогін 274](http://localhost:18100/test-runs/274).

Після запису повторно прочитано й звірено документацію, AC/automation links, executionStatus та три нові прогони в кожному TCM: [production readback](plan-faita-excel-prod-final-readback.json), [local readback](plan-faita-excel-local-final-readback.json). Синхронізацію завершено. Старі прогони не перезаписані. ERP environment усюди `dev`; production TCM не означає тестування production ERP.

Перевірено імпортовані raw-події dev; повнота зовнішнього upstream FAITA поза межами аудиту. Продуктовий код і дані ERP не змінювалися: транзакції READ ONLY / REPEATABLE READ із rollback, без import/refresh/DML. З’єднання БД та browser contexts закриті, configuration failures немає. Дані не створювалися, cleanup даних не потрібен.
