# Розподіл ПМ/СБС: незалежна звірка з первинними подіями FAITA

27.10.2026, Europe/Kyiv. ERP **dev**, `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`, API-сесія ADMIN. Джерело — імпортовані raw-події `faita.ammo_agg_v3` у dev PostgreSQL `cukerochka`.

## Результат

**6 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0. Три нові кейси виконано для місяця та кварталу. **Розбіжностей у використанні ПМ, СБС, їх сумі та Totals не знайдено.**

Джерело перераховано незалежно від views та відповіді API:

- **01.09–30.09.2026:** 199 761 первинна подія; 70 подій зі складеними боєприпасами, 302 з множником, відмінним від одиниці, 18 323 зі зміною календарної дати між UTC та Києвом.
- **01.07–30.09.2026:** 555 891 первинна подія; 194 складені, 1 023 з неодиничним множником, 58 501 зі зміною UTC/Kyiv дати. Місячна вибірка входить до квартальної; ці кількості не додаються як різні події.
- Framework: **118 PASS / 0 FAIL / 0 SKIP**, включно з шістьма контрольними перевірками самого oracle та `RegressionSuiteCompletenessTest`.

Цим прогоном закрито попереднє обмеження перевірки лише арифметики готового API. Перевірено класифікацію та обсяги за імпортованими первинними даними dev. Повнота доставки подій із зовнішнього upstream FAITA не перевірялася.

## Як побудовано незалежний еталон

Java oracle читає первинні події, довідник боєприпасів, alias боєприпасів та ініціаторів, множники, alias `unit_name`, батьківські зв’язки локацій і поточні корені фільтрів. Очікувані значення **не обчислюються з `faita.vw_ammo_usage` чи `analytics.vw_faita_by_day`**; ці views є окремими об’єктами порівняння.

- Naive UTC timestamp перетворюється на дату Europe/Kyiv у Java. Межі періоду включні.
- Для простого боєприпасу використовується mapping за ammunition_id; для складеного — окремі частини найменування та явно позначені name aliases.
- Кількість боєприпасного ресурсу — `ammo_qty × multiplier`, із точною BigDecimal-арифметикою; ініціатор — `ammo_qty`, один раз на подію на першій частині.
- PM визначається за alias на корені «ПМ 414». SBS — alias на безпосередню дочірню локацію кореня «СБС без ПМ 414». PM перевіряється першим, бо сам є дочірнім підрозділом СБС. IDs прочитані з конфігурації, не зафіксовані в тесті.
- Інші й невідомі aliases утворюють OTHER. У джерелі всіх трьох груп є ненульові обсяги. OTHER не додається до `used` на сторінці для плану.
- У транзакції PostgreSQL перевірено `transaction_read_only=on`; ізоляція REPEATABLE READ. Для API первинний еталон перечитано після всіх сторінок, SHA-256 source signature не змінився в обох періодах.

Правила групування відповідають актуальному контракту AC-09 і deployed view definitions. Семантика direct-child та пріоритет PM перевірені також на незалежних контрольних прикладах, включно з виключенням grandchild/невідомої локації та зимовою датою Києва.

## Точність зіставлення шарів

- **Raw → mapped ammo view:** за місяць 8 902 групи дата/storage/resource/kind проти 8 902, різниць 0; за квартал 26 268 проти 26 268, різниць 0. Окремо враховано AMMO та INITIATOR.
- **Raw → PM/SBS/OTHER daily view:** за місяць 8 899 груп дата/storage/resource/group проти 8 899, різниць 0; за квартал 26 220 проти 26 220, різниць 0.
- **Raw → API:** за місяць перевірено всі 1 956 видимих ресурсів і 18 груп одиниць; за квартал — 2 053 ресурси та 18 груп одиниць. Для кожного рядка звірено usedPm, usedSbs, used; для Totals — усі складові кожної одиниці. Phantom usage, переплутаних груп, пропущених ресурсів із використанням і включення OTHER немає.

Ненульові підсумки за одиницями з незалежного еталона та API:

- Вересень, **штуки**: ПМ 56 465; СБС 106 237; разом 162 702.
- Вересень, **кілограм**: ПМ 198; СБС 1 516; разом 1 714.
- Вересень, **літр**: ПМ 253,5; СБС 503,36; разом 756,86.
- Квартал, **штуки**: ПМ 170 355; СБС 303 321; разом 473 676.
- Квартал, **кілограм**: ПМ 335; СБС 3 804; разом 4 139.
- Квартал, **літр**: ПМ 1 291,5; СБС 2 841,66; разом 4 133,16.

Назви одиниць відтворюють фактичний довідник dev. Одиниці не змішувалися; інші групи Totals мали нульове використання та також перевірені.

## Автотести та докази

- [PlanAnalyticsFaitaSourceApiTest](../../../src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsFaitaSourceApiTest.java): три кейси × два періоди.
- [Read-only source fixture](../../../src/main/java/com/erp/fixtures/PlanFaitaSourceFixture.java), [незалежний Java oracle](../../../src/main/java/com/erp/utils/helpers/FaitaUsageOracle.java), [контрольні приклади oracle](../../../src/test/java/com/erp/tests/framework/FaitaUsageOracleTest.java).
- [Контракт](../../REQ-PLAN-ANL-FAITA-SOURCE.md), [підтримуваний suite](../../../src/test/resources/suites/plan-analytics-faita-source.xml). Клас також у `functional`, `regression`, `plan-analytics-usage-split`.
- [Фактична dev-схема й визначення views](plan-faita-source-schema.json).
- [TestNG джерельної перевірки](plan-analytics-faita-source-dev-20261027-01-testng.xml), [результати та primary evidence](plan-analytics-faita-source-dev-20261027-01-results.json), [Allure та вкладення](plan-analytics-faita-source-dev-20261027-01-evidence/).
- [Framework TestNG](plan-analytics-faita-source-framework-20261027-01-testng.xml).

Вкладення містять контрольні raw event IDs, дату UTC/Kyiv, storage/resource IDs, первинну та mapped кількості, ознаку складеного боєприпасу, підсумки розбіжностей, незалежний еталон за ресурсами/одиницями та обидві source signatures. Call signs, команди, координати й облікові дані не експортувалися.

Запуск:

```powershell
mvn test -Denv=dev -Dsuite=plan-analytics-faita-source -Duse.database=false -Dssh.enabled=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome
```

`use.database=false` вимикає загальний DB preflight BaseTest; спеціальний source fixture окремо відкриває перевірене READ ONLY dev-з’єднання. Імпорт, refresh, INSERT/UPDATE/DELETE, зміна alias/filter та продуктового коду не виконувалися. Кожна транзакція завершена rollback; connection і browser contexts закриті. Дані не створювалися, cleanup даних не потрібен.

## TCM

Оновлено `REQ-PLAN-ANL`, AC-09 і три нові автоматизовані кейси. Усі мають чинний @TestCaseId, automation=true та зв’язок із runnable класом. У production TCM імпортовано [прогін №201](http://tcm.lab/test-runs/201): три PASS-кейси, шість фактичних виконань; [вимога й критерії](http://tcm.lab/features/115/detail), [API-001](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-FAITA-API-001), [API-002](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-FAITA-API-002), [API-003](http://tcm.lab/test-cases/by-test-id/TC-PLAN-ANL-FAITA-API-003).

У local TCM `http://localhost:18100` імпортовано [прогін №262](http://localhost:18100/test-runs/262) з тими самими результатами ERP dev; [вимога й критерії](http://localhost:18100/features/110/detail), [API-001](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-FAITA-API-001), [API-002](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-FAITA-API-002), [API-003](http://localhost:18100/test-cases/by-test-id/TC-PLAN-ANL-FAITA-API-003).

Після запису повторно перевірено документацію, AC, automation links, статуси кейсів і результати прогонів. Історичні прогони не змінювалися; незавершеної синхронізації немає. Доступ до production TCM не використовувався для тестування production ERP.
