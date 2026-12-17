# Назви з накладних — уточнений контракт, 2026-11-25

## Рішення користувача

Відсутність лапок у пошуковому підписі вважається нормою. Лапки не є
критерієм приймання. Єдиний продуктовий дефект із початкової перевірки,
що залишається актуальним: назви накладних відсутні в картці через олівець
`/resources/update/:id`.

Оновлено [REQ-RES-INVOICE-NAMES](../../../REQ-RES-INVOICE-NAMES.md), AC-03,
стабільний `TC-RES-INAMES-UI-003` та його Java-метод
`aliasSubtitleShowsMatchingInvoiceNames`. Тест перевіряє префікс
`У накладній:` і точні відповідні назви, незалежно від лапок.
Очікування щодо картки не змінювалося.

Історичний [прогін r1](report.md) і його фактичні 6 PASS / 2 FAIL / 0 SKIP
збережені. Його FAIL через лапки скасовано як дефект за явним уточненням
користувача; старий результат не переписано на PASS.

## Повторна перевірка

Новий прогін `resource-invoice-names-dev-20261125-r2` виконано на dev:
UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
**7 PASS / 1 FAIL / 0 SKIP**, configuration failures: 0.
Роботу завершено з одним підтвердженим дефектом продукту — AC-04.
Підпис без лапок пройшов перевірку за погодженим контрактом.

- [Фактичний TestNG](resource-invoice-names-dev-20261125-r2-testng-results.xml).
- [Allure-статуси, 11 скріншотів та cleanup readbacks](resource-invoice-names-dev-20261125-r2-evidence.md).
- [Повторний framework TestNG](contract-r2-framework-testng-results.xml):
  159 PASS / 0 FAIL / 0 SKIP; `RegressionSuiteCompletenessTest` PASS.
  Суміжне сортування в початковому прогоні мало 3 PASS; його повторно
  не запускали, оскільки змінилося лише очікування пунктуації підпису.

Змінений UI-клас успішно скомпільовано `javac --release 21` із classpath
Maven і основними класами попереднього прогону. Основний код не змінювався.
Повторний запуск використовує підтримувані `resource-invoice-names.xml`
і `framework.xml` через `mvn -o surefire:test`. Артефакти попереднього
прогону залишено в окремому каталозі; нові —
`target/resource-invoice-names-dev-20261125-r2`.

Повторний повний testCompile не запускався: історичне стороннє блокування
`OperationHistoryTabsAccessUiTest.summaryCard` описане у початковому звіті.
Цільова компіляція та обов'язковий framework виконані успішно.

## AC → TC → метод → фактичний результат

- AC-01 → `TC-RES-INAMES-UI-001` → `namesHaveDottedUnderlineAndCompleteTooltip`
  → PASS: підкреслення, hover, обидві ACCOUNTING назви, негативний контроль.
- AC-02 → `TC-RES-INAMES-API-001/002`, `UI-002/004` →
  `globalSearchReturnsCanonicalAndAccountingMatches`,
  `scopedSearchPreservesVisibilityAndPagination`,
  `aliasOnlySearchShowsSmallHighlightedSubtitle`,
  `canonicalNameMatchSuppressesInvoiceSubtitle` → PASS.
- AC-03 → `TC-RES-INAMES-UI-002/003/004` → ті самі методи підпису та
  `aliasSubtitleShowsMatchingInvoiceNames` → PASS. Лапки необов'язкові.
- AC-04 → `TC-RES-INAMES-UI-005` → `resourceCardDisplaysInvoiceNamesAfterReload`
  → FAIL: обидві назви невидимі одразу й після reload; чотири невдалі assert.
- AC-05 → `TC-RES-INAMES-API-002/003` → scoped search та
  `anonymousCannotReadInvoiceAliases` → PASS; readback сусідів незмінний.

Усі 8 сценаріїв виконані. Межі scope та аналіз перегонів із початкового
звіту залишаються чинними; інших ролей і повної ERP-регресії не оголошено PASS.

## Cleanup

Підтверджено після обох класів, включно з FAIL: 10 власних mappings
видалено, ресурси 11925/11926/11927/11928/11935/11936/11937/11938 та
локації 10139/10140/10141/10145/10146/10147 мають `active=false`,
області 287/288 повертають GET=404. 16 readback attachments у доказах.
Сторонні IDs не очищалися.

## TCM

AC-03, документацію та існуючий TC-RES-INAMES-UI-003 оновлено в обох
середовищах і перечитано; стабільні business ID та automation links
збережені. Попередні readback вимог збережено як
`tcm-production-contract-r1-records.md` і `tcm-stage-contract-r1-records.md`.

- Production: [вимога та 8 кейсів](http://tcm.local/projects/1?feature=204),
  [новий прогін 381](http://tcm.local/test-runs/381): 7 PASS / 1 FAIL,
  8 matched, усі run items і статуси кейсів перечитані.
- Stage: [вимога та 8 кейсів](http://localhost:18100/projects/1?feature=201),
  [новий прогін 474](http://localhost:18100/test-runs/474): 7 PASS / 1 FAIL,
  8 matched, усі run items і статуси кейсів перечитані.

[Production readback](resource-invoice-names-dev-20261125-r2-tcm-production-run.json),
[stage readback](resource-invoice-names-dev-20261125-r2-tcm-stage-run.json).

## Баг, що залишається актуальним

**Картка ресурсу не відображає назви з накладних.**

Передумова: ресурс має прив'язані ACCOUNTING назви, які видно в tooltip
довідника.

Кроки:
1. Відкрити «Ресурси» і знайти такий ресурс.
2. Навести на назву, переконатися, що tooltip показує назви накладних.
3. Натиснути олівець для відкриття картки.
4. Перезавантажити сторінку.

Очікувано: картка показує всі прив'язані назви накладних до та після reload.
Фактично в обох прогонах: жодна з двох назв не відображається.
Вплив: користувач не може звірити назви накладних із відкритої картки.
AC-04, `TC-RES-INAMES-UI-005`. Продуктовий код не змінювався.

[Доказ повторного відтворення після reload](<resource-invoice-names-dev-20261125-r2/TC-RES-INAMES-UI-005 _ картка_ reload_true-28a16120-4619-4aaa-84ce-654a2bff60f4-attachment.png>).
Ресурс у повторному прогоні: `rin-79bbaa34 Каталог_1795616473643_T3`, ID 11935;
обидві назви `Накладна Сапфір-rin-79bbaa34 Перша` та
`Інша Сапфір-rin-79bbaa34 Друга` були видимі у tooltip, але не в картці.
