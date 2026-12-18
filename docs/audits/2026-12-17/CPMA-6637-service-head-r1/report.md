# CPMA-6637: ретест ролі «Керівник локації (служби)»

**Дефект №2 не підтвердився для запитаної ролі.** На ERP dev штатна роль «Керівник локації», призначена на створену службу, успішно створює категорію через API та UI. Попередня відмова 403 отримана для іншого актора: окремі read/decide permissions без цієї ролі. Попередній висновок помилково переносив цю відмову на керівника служби; цей висновок відкликано, історичний FAIL збережено.

Дата: 17.12.2026 Europe/Kyiv. Frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`; фактичні endpoints підтверджені в runner log. Scope — повторна перевірка пункту №2, решта дефектів фічі не ретестувалася.

## Роль і передумови

- Користувача створено через `UserFixture.createBusinessActor(BUSINESS_UNIT_OWNER, [serviceA])`.
- API підтвердив рівно один grant: штатна роль «Керівник локації», scope LOCATION, ID лише власної динамічної служби A.
- Жодних вручну доданих permission keys; definition фактичної ролі й effective permissions збережені.
- На службі A `equipment.update=true`, це право входить до штатної ролі. На фізичній локації майна та службі B `equipment.update=false`.
- Дані готує ADMIN; усі бізнес-дії перевірки виконує керівник служби, UI використовує його сесію і workspace A.

## AC → TC → автотест → результат

| AC / обсяг | TC / метод | Фактичний результат |
|---|---|---|
| AC-01, керівник служби; суміжна CRUD/assignment регресія | TC-EQU-SCAT-API-007 / `ServiceCategoryApiTest.serviceLocationHeadCanMaintainOwnCategories` | **PASS**: create=201, rename=200, assign/clear=200, delete=204; повторні GET категорії та майна, незмінні бізнес-поля/контроль. |
| AC-01, UI керівника служби | TC-EQU-SCAT-UI-001 / `ServiceCategoryUiTest.createSearchAndZeroCount` | **PASS**: реальна кнопка Додати→назва→Зберегти, рядок з кількістю 0, пошук; GET persistence й незалежний довідник B. |

**Результат ретесту: 2 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. Cleanup: **2/2 PASS**; tracked actors деактивовані, власні категорії та отримання прибрані, моделі й локації архівовані; повторні GET виконані fixture cleanup. Історичні прогони не змінені.

Широке початкове формулювання «будь-який співробітник служби» цим ретестом не доведене: перевірена саме запитана штатна роль керівника. Вимогу не переписували під реалізацію. Наявність `equipment.update` у керівника є реальною властивістю ролі, тому попередній штучний сценарій «керівник без цього права» не відповідав перевіреній ролі.

Framework після змін: **193 PASS / 0 FAIL / 0 SKIP**, зокрема `RegressionSuiteCompletenessTest` — PASS.

## Докази та TCM

- [TC-EQU-SCAT-UI-001 — created zero-count category](evidence/cpma-6637-service-head-r1/29ff3af3-432b-45ba-abfb-b60636750b93-attachment.png)
- [TC-EQU-SCAT-UI-001 - final state](evidence/cpma-6637-service-head-r1/2c33c8f6-6e15-4248-aa7e-775df1b2a8bd-attachment.png)
- [Location head role and grants](evidence/cpma-6637-service-head-r1/92723927-20c0-4a1f-9e7c-83f366e1191f-attachment.json)
- [Location head role and grants](evidence/cpma-6637-service-head-r1/ae8e20df-cd8b-43fb-8365-cfeb90e5dfd3-attachment.json)
- [Фактичні TestNG/Allure результати](cpma-6637-service-head-r1-actual-results.md)
- [API автотест](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java)
- [UI автотест](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java)
- **production**: [REQ/AC](http://tcm.local/features/239), [прогін](http://tcm.local/test-runs/763) — 2 PASS, повторний GET підтверджено.
  - [TC-EQU-SCAT-API-007](http://tcm.local/test-cases/3037) — автоматизація, рольова передумова і PASS підтверджені.
  - [TC-EQU-SCAT-UI-001](http://tcm.local/test-cases/3040) — автоматизація, рольова передумова і PASS підтверджені.
- **stage**: [REQ/AC](http://localhost:18100/features/169), [прогін](http://localhost:18100/test-runs/434) — 2 PASS, повторний GET підтверджено.
  - [TC-EQU-SCAT-API-007](http://localhost:18100/test-cases/1971) — автоматизація, рольова передумова і PASS підтверджені.
  - [TC-EQU-SCAT-UI-001](http://localhost:18100/test-cases/1973) — автоматизація, рольова передумова і PASS підтверджені.

Роботу агента за запитом ретесту завершено. Стан продукту в цьому scope — PASS; решта попередніх дефектів залишається поза цим ретестом.
