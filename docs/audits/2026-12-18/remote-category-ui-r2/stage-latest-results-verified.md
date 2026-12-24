# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "cases": [
    {
      "id": 1895,
      "testId": "TC-EQU-SREQ-UI-016",
      "title": "UI-призначення категорії служби віддаленому майну без прав редагування фізичної локації",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-REMOTE-CATEGORY — Імпрув: UI-категоризація майна служби незалежно від фізичної локації; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/165\nПервинний зв’язок REQ-EQU-SREQ → AC-10 → TC-EQU-SREQ-UI-016 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.\n\n## Підтверджено користувачем 18.12.2026: фільтр без категорії\nКористувач прямо підтвердив фізичну область фільтра. Фільтр «без категорії» служби A містить усе майно, що належить A (власне та позначене A) і не має категорії служби, незалежно від фізичної локації. Майно інших служб і майно без служби не включається. Автоматичний storageIds=A не повинен виключати віддалене майно A.\n\nUI-016 лишається підтвердженим дефектом за збереженими доказами: 4524 і 4525 обидві мають serviceId A=19703 та serviceCategory=null, тому повинні відображатися обидві; відсутність 4524 не пояснюється виключенням іншої служби або майна без служби. Нового ERP-прогону не було; фактичний FAIL, ID кейсу, автоматизація та історія збережені. Після виправлення потрібні bulk select → category → save → GET та перевірка виключення B/майна без служби. Поточні відкриті групи: UI-014 (дзвіночок без polling) та UI-016 (фільтр категорії). Прийняті тексти сповіщень більше не є продуктовим дефектом.\n\n### UI remote category verification 2026-12-18\nСлужба A з read/update на A без update фізичної локації повинна через UI призначати свою категорію позначеному віддаленому майну. Фільтр «без категорії» містить власне та віддалене майно A; майно B і без служби виключене. Збереження перевіряється повторним GET; фізичні поля й невибране майно незмінні. Лічильники та повторне відкриття повинні відображати результат; помилки не видаються за повний успіх.\nАвтотест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate. Докази: docs/audits/2026-12-18/remote-category-ui-r2/. Невиконані після блокера кроки не є PASS.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN готує власні target/control і службу A, marked remote та own майно. Scoped A має equipment.update/read та окреме equipment.service.update на A (effective=true), лише read/location.read на target і явно не equipment.update на target/control. UI bulk призначає власну категорію без API assign.",
      "testData": null,
      "expectedResult": "Remote доступне для UI-категоризації службою A без права редагувати фізичну локацію; після UI save serviceCategory дорівнює категорії A, service=A, усі фізичні й загальні поля незмінні; own/control та B незмінні. Відсутній UI-шлях є FAIL із доказами, не підмінюється API-обходом.\n\n## Підтверджено користувачем 18.12.2026: фільтр без категорії\nФільтр «без категорії» служби A містить усе майно, що належить A (власне та позначене A) і не має категорії служби, незалежно від фізичної локації. Майно інших служб і майно без служби не включається. Автоматичний storageIds=A не повинен виключати віддалене майно A.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-remote-category",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-016"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T13:05:24",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює власні A/B/target/control, marked remote на target, marked own на A та untouched control. Scoped A має read/update на A, read на target, явно не update на target/control. Через UI створити категорію служби, перевірити remote/own у Майно служби, відкрити деталі remote. У довіднику категорій натиснути реальне посилання на 2 одиниці без категорії; обрати remote, Редагувати вибране, категорія служби, Зберегти. Жодного API assign. Повторні GET категорії/майна й control, screenshots, cleanup.",
          "expectedText": "Remote доступне для UI-категоризації службою A без права редагувати фізичну локацію; після UI save serviceCategory дорівнює категорії A, service=A, усі фізичні й загальні поля незмінні; own/control та B незмінні. Відсутній UI-шлях є FAIL із доказами, не підмінюється API-обходом.\n\n## Підтверджено користувачем 18.12.2026: фільтр без категорії\nФільтр «без категорії» служби A містить усе майно, що належить A (власне та позначене A) і не має категорії служби, незалежно від фізичної локації. Майно інших служб і майно без служби не включається. Автоматичний storageIds=A не повинен виключати віддалене майно A."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:14:47.875816",
      "updatedAt": "2026-12-18T11:07:11.617715"
    },
    {
      "id": 1858,
      "testId": "TC-EQU-SREQ-API-012",
      "title": "Позначене майно входить у лічильники й фільтри служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-012"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T13:01:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Позначити майно двох власних локацій службою A. GET service dashboard overview: total=2, кожна локація count=1; assets і storage filter повертають тільки відповідні ID. Служба B має 0; непозначений контроль незмінний. Перевіряє включення позначеного майна в counters/де майно/фільтри; власне майно на службі окремо не створюється.",
          "expectedText": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:26:33.059193",
      "updatedAt": "2026-12-18T11:07:05.149859"
    },
    {
      "id": 1893,
      "testId": "TC-EQU-SREQ-UI-015",
      "title": "Закріплення і власна категорія служби не блокуються загальною категорією майна",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-REMOTE-CATEGORY — Імпрув: UI-категоризація майна служби незалежно від фізичної локації; суміжна позитивна регресія.\nЗапис: http://localhost:18100/features/165\nПервинний зв’язок REQ-EQU-SREQ → AC-10 → TC-EQU-SREQ-UI-015 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-remote-category",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-015"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T13:02:52",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити дві віддалені одиниці різних загальних категорій, власну одиницю на A й контроль. Scoped A має decide/read/update на A, не має update на фізичних target/control. Через реальний UI прийняти запит і виконати Моє без запиту. У bulk UI на власній одиниці A створити та призначити свою категорію; тим самим actor через PUT categories/equipment призначити її двом віддаленим позначеним одиницям. GET serviceCategory/count=3, загальні категорії/фізичні поля й контроль незмінні; B не бачить категорії A. UI-призначення категорії віддаленим одиницям не покривається.",
          "expectedText": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T09:56:44.373363",
      "updatedAt": "2026-12-18T11:07:05.179461"
    }
  ],
  "readbackVerified": true
}
```
