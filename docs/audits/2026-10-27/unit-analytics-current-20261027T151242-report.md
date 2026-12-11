# Аналітика — Підрозділи — правки: перевірка dev

2026-10-27, Europe/Kyiv. Виконання: **15:12:42–15:19:35**.
Frontend: `https://dev.cukerochka.sbs`; backend: `https://dev.cukerochka.sbs/server` — підтверджено фактичним запуском.

**10 PASS / 0 FAIL / 0 SKIP; configuration failures — 0.** Усі три запитані правки підтверджено в межах описаних сценаріїв. Продуктових дефектів не виявлено.

## Що перевірено

- **AC-04 — PASS, TC-UI-UA-005.** Заголовок містить «Використано та отримано (від цукрарні)». Примітка залишається після вимкнення всіх категорій реальними UI-натисканнями. [З категоріями](unit-analytics-current-20261027T151242-evidence/90d242e5-3067-4a94-a34d-d7c242f31688-attachment.png), [порожній стан](unit-analytics-current-20261027T151242-evidence/be919e65-0ef8-4fa1-b0ab-772cd70357a9-attachment.png).
- **AC-05 — PASS, TC-UA-API-001, три виконання.** Історія містить два завершені отримання одного власного ресурсу: **7** одиниць від нащадка Цукрарні та **5** від стороннього кореня. У поданнях [за період](unit-analytics-current-20261027T151242-evidence/cd688301-8f63-45a0-9c01-d9a6f36c8a21-attachment.json), [по місяцях](unit-analytics-current-20261027T151242-evidence/9b297d3e-b5ce-479b-8364-d6455de2d033-attachment.json) і [по ресурсах](unit-analytics-current-20261027T151242-evidence/f7389086-be52-4033-8057-0dbaca01577a-attachment.json) отримано рівно **7**; сторонні **5** не враховано. Витрат немає; сусідні контрольні батальйони не мають рухів. Перевірено звичайні payload фільтрів локації, категорії й періоду, без окремого перемикача джерела.
- **AC-06 — PASS, TC-UI-UA-006/007.** Для кожної таблиці створено окремі батальйони з номерами 10,2,1 і маркером прогону. Реальний UI показав усі контрольні рядки в порядку **1,2,10**, їхні суми залишилися нульовими, «Разом» — останній. [За період](unit-analytics-current-20261027T151242-evidence/43e3c8f3-17b1-41ac-ac73-c5ab21ff1712-attachment.png), [залишки](unit-analytics-current-20261027T151242-evidence/f669b564-e20f-4799-b1bd-cf6517d1f6cc-attachment.png).
- **Суміжна регресія — 4 PASS, TC-UI-UA-001–004.** Вкладки завантажуються; у режимі «Всі локації» місячне та ресурсне подання обмежені деревом власника; зміна періоду не змінює поточні залишки. Використано власного неадміністративного актора з перевіреними правами та незалежним API-контролем ієрархії.

Фільтрацію повторено на [валідованому збереженому сценарії](unit-analytics-current-20261027T151242-evidence/e8d79a8f-126e-49fa-911c-cfea429578bb-attachment.json). Нових переміщень у цьому прогоні не створювали. Його ресурс і локації були архівовані попереднім cleanup; фізичний поточний залишок **0**, історичне отримання від Цукрарні — **7**. SQL REFRESH і зміни продуктового коду не виконувалися.

Порядок між різними бригадами та підрозділів без номера окремо не задано чинним контрактом. Повну ERP-регресію не запускали.

## Результати та автотести

- [TestNG: 10 PASS](unit-analytics-current-20261027T151242-testng.xml), [усі виконання, configuration failures та індекс Allure-доказів](unit-analytics-current-20261027T151242-results.json).
- Framework: **118 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest`. [TestNG](unit-analytics-current-framework-testng.xml).
- [Вимоги й повні кроки](../../REQ-UA-001-cukrarnia-corrections.md), [суміжна UI-регресія](../../REQ-UA-UI-REGRESSION.md).
- [API-тест](../../../src/test/java/com/erp/tests/functional/analytics/UnitAnalyticsCorrectionsApiTest.java), [UI-тести](../../../src/test/java/com/erp/tests/ui/UnitAnalyticsUiTest.java), [фікстура](../../../src/main/java/com/erp/fixtures/UnitAnalyticsCorrectionsFixture.java), [підтримуваний suite](../../../src/test/resources/suites/unit-analytics.xml).

Наявні автотести повторно використано без дублювання та послаблення assert. Вони зареєстровані в domain/UI і master regression suites. Оновлено [генератор звіту](../../../scripts/report_unit_analytics.py): збережено фактичні причини FAIL/SKIP, усунуто автоматичне підставлення старої причини 403 та непідтвердженого recovery. Python syntax check пройшов.

Початкова збірка зупинилася до виконання тестів: інша паралельна робота ще не створила `InventoryRequestHelpPage`. Після появи файла повторна повна компіляція та запуск пройшли. Дві перші спроби OAuth не дочекалися `#username`; третя штатна спроба успішна. Ці події не перетворено на продуктові дефекти чи вигадані тестові результати.

## Cleanup

- Усі **6 нових контрольних батальйонів** архівовані; повторний GET підтвердив `active=false`. [Доказ за період](unit-analytics-current-20261027T151242-evidence/f6814581-2151-4f02-87e7-11c8224d516c-attachment.txt), [доказ залишків](unit-analytics-current-20261027T151242-evidence/95ad145e-e038-463f-b47d-77a33322e1c0-attachment.txt).
- Власний [актор деактивований, активних grants — 0](unit-analytics-current-20261027T151242-evidence/d33511f2-a5d7-450b-9b52-a0d0d613a0a9-attachment.txt); [права спільного UNIT_ANALYST не змінено](unit-analytics-current-20261027T151242-evidence/14b33c25-7046-42bb-b064-725af7e8e262-attachment.txt).
- [Історичний сценарій незмінний](unit-analytics-current-20261027T151242-evidence/62cfe50b-8ff8-4a7d-a299-c848ad006de4-attachment.txt): архівація, порожні залишки й обидва переміщення повторно перевірені. Suite-wide sweep вимкнено; очищено лише дані цього прогону.

## TCM

Вимоги, AC-04–06 та чотири кейси правок звірено й синхронізовано зі збереженням ID. `automation=true` підтверджено виконуваними тестами. Новий прогін має стабільний `remoteRunId=unit-analytics-current-20261027T151242`; історичні прогони збережено.

**Production:** [REQ-UA-001 та AC](http://tcm.lab/projects/1?feature=92); [TC-UI-UA-005](http://tcm.lab/test-cases/2195), [TC-UI-UA-006](http://tcm.lab/test-cases/2196), [TC-UI-UA-007](http://tcm.lab/test-cases/2197), [TC-UA-API-001](http://tcm.lab/test-cases/2198); [новий прогін №202](http://tcm.lab/test-runs/202). [Повторне читання вимог, усіх 8 кейсів і прогону](unit-analytics-current-production-verified.json).

**Local, порт 18100:** [REQ-UA-001 та AC](http://localhost:18100/projects/1?feature=92); [TC-UI-UA-005](http://localhost:18100/test-cases/2109), [TC-UI-UA-006](http://localhost:18100/test-cases/2110), [TC-UI-UA-007](http://localhost:18100/test-cases/2111), [TC-UA-API-001](http://localhost:18100/test-cases/2112); [новий прогін №263](http://localhost:18100/test-runs/263). [Повторне читання вимог, усіх 8 кейсів і прогону](unit-analytics-current-local-verified.json).

В обох TCM перевірено **8 кейсів PASS**, середовище **ERP dev**, відповідність зв'язків і статусів. Три API-виконання агреговані в один TC; тому 10 TestNG-виконань відповідають 8 TCM-кейсам. Неспівставлених або позаскопових результатів немає. [Фактичний payload](unit-analytics-current-20261027T151242-tcm-import.json). Local імпорт використав підтримуваний autotest API після підготовки scope-плану; код TCM не змінювався.

## Повторний запуск

```powershell
mvn test '-Denv=dev' '-Dsuite=unit-analytics' '-Dunit.analytics.replay.snapshot=docs/audits/2026-10-27/unit-analytics-retest-20261027T140649-snapshot.json' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dsuite.artifact.sweep=false' '-Dtest.output.directory=target/unit-analytics-current-20261027' '-Dallure.results.directory=target/unit-analytics-current-20261027/allure-results'
```

Framework виконано підтримуваним suite `framework` через `mvn surefire:test` на копії щойно скомпільованих класів, з окремим каталогом результатів.
