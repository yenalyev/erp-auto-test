# Scoped TCM definition readback

```json
{
  "base": "http://localhost:18100",
  "feature": {
    "id": 176,
    "featureId": "REQ-RVW-DIS",
    "title": "Відстеження ресурсів після розбору",
    "description": "Погоджено 18.12.2026: увесь ланцюг походження через розбір, включно з початковим виробом, його сировиною та повторним використанням складових у новому виробі.",
    "documentation": "# REQ-RVW-DIS — Відстеження ресурсів після розбору\n\nДжерело: запит користувача 18.12.2026 «Відстеження ресурсів — враховувати ресурси які пройшли через розбір».\nСередовище: dev, `https://dev.cukerochka.sbs/server`.\n\n## Критерії приймання\n\n- **AC-01.** Складова, отримана з розбору та передана у власній партії, залишається доступною у відстеженні: журнал містить правильне переміщення й кількість, підсумок відповідає кількості переданих складових.\n- **AC-02.** Пошук іншої партії того самого ресурсу й повтор першого пошуку не змішують результати. Сторонній цільовий ресурс не повертає складову. Читання не змінює залишки власних локацій або контрольне переміщення.\n- **AC-03.** Вибір ресурсу й накладної через UI показує складову після розбору; підсумок, API та завантажений через UI Excel узгоджені за накладною, ресурсом і точною кількістю. Контрольна накладна не входить до експорту.\n- **AC-04.** Системна роль «Відстеження ресурсів» має доступ до пошуку й експорту складової після розбору; анонімні запити не отримують дані.\n- **AC-05.** Увесь ланцюг походження зберігається через розбір: пошук початкового розібраного виробу та його сировини за фактичними виробничими партіями знаходить як передачу відновленої складової, так і передачу нового виробу з неї. Показуються точні кількості початкового виробу та використаних частин; звичайна партія без такого походження не отримує чужого предка. UI та Excel показують початковий виріб, позначку «З розбору» й використані частини.\n- **AC-06.** Підсумки об'єднують релевантні шляхи походження без подвоєння. Пагінація не змінює загальну кількість, контрольна накладна виключається, фізичні переміщення для однієї явно вибраної цілі не дублюються.\n\n- **AC-07.** Після двох послідовних розборів відстежуються всі предки та первинна сировина; вкладені parts відображають обидва рівні з пропорційними кількостями.\n- **AC-08.** У передачі з кількох партій та у виробі зі змішаних входів походження належить лише відповідній частці; звичайна частка не отримує предка від розбору. Загальна кількість переданої позиції відрізняється від частки, що відповідає вибраному предку.\n- **AC-09.** API, підсумки й Excel зберігають дробові частки без округлення до цілого. UI показує дробові кількості також для значень понад одиницю (1,5 залишається 1,5); відображення до п’яти десяткових знаків не змінює точних підсумків. Для 1/15 і 1/3 допустиме числове відхилення API не більше 10^-12. Користувач окремо підтвердив, що Excel може зберігати дроби до п’яти знаків: 1/15 → 0,06667; 1/3 → 0,33333.\n\n- **AC-10.** Якщо перший виріб A виготовлено з P і Q, після його розбору відновлені P/Q використано в іншому виробі B і B передано, відстеження B показує фактично використані P/Q та їхню сировину. Зміна кількостей передачі масштабує склад, зберігаючи точні партії й ізоляцію.\n\n## Погоджений scope\n\nКористувач 18.12.2026 підтвердив: «Так, увесь ланцюг походження» — початковий розібраний виріб, його сировина за фактичними виробничими партіями та повторне використання складових у новому виробі входять до scope.\n\nForgejo містить реалізацію такого простежування, вкладені `parts`, позначку «З розбору», змішані джерела, пропорційні частки й повторні розбори. Реалізація не замінює погоджені бізнес-очікування. Додатковий запит користувача включає багаторазовий розбір, змішані партії та дробові округлення. На уточнення користувач відповів «Показувати дроби без округлення до цілого»; це правило має пріоритет над поточною реалізацією UI. Максимум між кількома виходами, гранична глибина та цикли залишаються поза доданими сценаріями.\n\n## Автоматизація\n\n`ResourceViewerDisassemblyApiTest`: TC-RVW-DIS-API-001 → AC-01/02; 002 → AC-02; 003 → AC-03; 004 → AC-04.\n`ResourceViewerDisassemblyUiTest`: TC-RVW-DIS-UI-001 → AC-03/04.\nTC-RVW-DIS-API-005/006 → AC-05; TC-RVW-DIS-API-007 → AC-06; TC-RVW-DIS-UI-002 → AC-05.\nSuite `resource-viewer-disassembly`; класи також включені в `resource-viewer` і `regression`.\n\nFixture створює батьківську, виробничу, приймальну та контрольну локації, п'ять ресурсів, техкарти, виробничі факти й розбір: 12 raw → 6 part → 6 whole → 6 recovered part. Передано 2 recovered part; 2 recovered part використано у виробництві rebuilt, з якого передано 1. Окремо виготовлено звичайну партію part і передано 1. Усі зміни через ADMIN; читання через ізольовану системну роль на власній локації. Cleanup працює лише з власними ID, архівацію перевіряє повторним GET.\n\nОчікування: direct recovered — raw=4, whole=2, parts=[part 2]; rebuilt — raw=2, whole=1, parts=[part 1]; звичайна партія part — raw=2 без whole. Разом для двох вибраних шляхів raw=6, whole=3.\nCleanup завершує власні переміщення та архівує локації, карти й ресурси; виробнича історія лишається на ізольованих архівних локаціях. Скасування спожитого виробничого ланцюга не є cleanup-контрактом цього тесту.\n\n## Конкурентність\n\nФіча виконує читання журналу, підсумків і експорту. Вона не резервує та не змінює залишки або номери. Підготовка виробництва й розбору є arrange, а конкурентна мутація запасів не входить до цієї зміни. Обов'язковий race-сценарій для відстеження не потрібний; перевіряються повторне читання, ізоляція кешу й незмінність залишків.\n\n## Розширені сценарії\n\nTC-RVW-DIS-API-008 → AC-07; API-009 → AC-08; API-010/011 → AC-09; UI-003 → AC-09; UI-004 → AC-07/08.\nДві стадії: 2 whole (raw 6 на одиницю) → 6 middle → 30 leaf. Передачі leaf 1, 5 і 22,5 означають whole 1/15, 1/3 та 1,5; middle 0,2, 1 і 4,5. Перші дві разом дають whole=0,4.\nЗмішана передача: recovered part 1 + ordinary part 1 за двома явними UUID — whole=1, raw=4, itemAmount=2, matched amount=1. Окремий rebuilt 2 із recovered part 1 + ordinary part 1 має whole=1 і raw=4.\n\n## Повторне складання іншого виробу\n\nУточнення користувача: перший виріб розбирають на його складові, з них створюють інший виріб і передають; при декомпозиції другого виробу мають бути видимі складові. Перевірка: raw → P(2 raw), Q(3 raw); A=3P+2Q, вироблено 6A із 18P+12Q. Розібрано 6A назад на 18P+12Q; B=2P+Q, вироблено 9B. Передано 2/4/3 B: P=4/8/6; Q=2/4/3; raw=14/28/21. За поточною формулою максимуму використаних частин початковий A=4/3,8/3,2; API має точну частку, UI та Excel — до 5 знаків без округлення до цілого.\nTC-RVW-DIS-API-012 і UI-005 → AC-10; API-013/014 і UI-006 → AC-09/10.\n",
    "module": "RVW",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-RVW",
    "acceptanceCriteria": [
      {
        "id": 903,
        "acId": "AC-01",
        "text": "Складова, отримана з розбору та передана у власній партії, залишається доступною у відстеженні: журнал містить правильне переміщення й кількість, підсумок відповідає кількості переданих складових.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-001"
        ]
      },
      {
        "id": 904,
        "acId": "AC-02",
        "text": "Пошук іншої партії того самого ресурсу й повтор першого пошуку не змішують результати. Сторонній цільовий ресурс не повертає складову. Читання не змінює залишки власних локацій або контрольне переміщення.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-002"
        ]
      },
      {
        "id": 905,
        "acId": "AC-03",
        "text": "Вибір ресурсу й накладної через UI показує складову після розбору; підсумок, API та завантажений через UI Excel узгоджені за накладною, ресурсом і точною кількістю. Контрольна накладна не входить до експорту.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-003",
          "TC-RVW-DIS-UI-001"
        ]
      },
      {
        "id": 906,
        "acId": "AC-04",
        "text": "Системна роль «Відстеження ресурсів» має доступ до пошуку й експорту складової після розбору; анонімні запити не отримують дані.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-004"
        ]
      },
      {
        "id": 907,
        "acId": "AC-05",
        "text": "Увесь ланцюг походження зберігається через розбір: пошук початкового розібраного виробу та його сировини за фактичними виробничими партіями знаходить як передачу відновленої складової, так і передачу нового виробу з неї. Показуються точні кількості початкового виробу та використаних частин; звичайна партія без такого походження не отримує чужого предка. UI та Excel показують початковий виріб, позначку «З розбору» й використані частини.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-005",
          "TC-RVW-DIS-API-006",
          "TC-RVW-DIS-UI-002"
        ]
      },
      {
        "id": 908,
        "acId": "AC-06",
        "text": "Підсумки об'єднують релевантні шляхи походження без подвоєння. Пагінація не змінює загальну кількість, контрольна накладна виключається, фізичні переміщення для однієї явно вибраної цілі не дублюються.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-007"
        ]
      },
      {
        "id": 909,
        "acId": "AC-07",
        "text": "Після двох послідовних розборів відстежуються всі предки та первинна сировина; вкладені parts відображають обидва рівні з пропорційними кількостями.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-008",
          "TC-RVW-DIS-UI-004"
        ]
      },
      {
        "id": 910,
        "acId": "AC-08",
        "text": "У передачі з кількох партій та у виробі зі змішаних входів походження належить лише відповідній частці; звичайна частка не отримує предка від розбору. Загальна кількість переданої позиції відрізняється від частки, що відповідає вибраному предку.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-009"
        ]
      },
      {
        "id": 911,
        "acId": "AC-09",
        "text": "API, підсумки й Excel зберігають дробові частки без округлення до цілого. UI показує дробові кількості також для значень понад одиницю (1,5 залишається 1,5); відображення до п’яти десяткових знаків не змінює точних підсумків. Для 1/15 і 1/3 допустиме числове відхилення API не більше 10^-12. Користувач окремо підтвердив, що Excel може зберігати дроби до п’яти знаків: 1/15 → 0,06667; 1/3 → 0,33333.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-010",
          "TC-RVW-DIS-API-011",
          "TC-RVW-DIS-API-014",
          "TC-RVW-DIS-UI-003",
          "TC-RVW-DIS-UI-006"
        ]
      },
      {
        "id": 912,
        "acId": "AC-10",
        "text": "Якщо перший виріб A виготовлено з P і Q, після його розбору відновлені P/Q використано в іншому виробі B і B передано, відстеження B показує фактично використані P/Q та їхню сировину. Зміна кількостей передачі масштабує склад, зберігаючи точні партії й ізоляцію.",
        "featureDbId": 176,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-012",
          "TC-RVW-DIS-API-013",
          "TC-RVW-DIS-UI-005"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2044,
      "testId": "TC-RVW-DIS-API-008",
      "title": "Два розбори з вкладеними частинами та первинною сировиною",
      "description": "com.erp.tests.functional.resource_viewer.ResourceViewerDisassemblyApiTest#traceTwoDisassembliesWithNestedParts — Конверсійний сценарій: middle/leaf не входили до первісної рецептури whole. Історичний raw=0 не доводить втрату складових у типовому A(P,Q)→B(P,Q); див. resource-viewer-reassembly-r1/report.md.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні динамічні локації/ресурси; базовий і розширений ланцюг ResourceViewerDisassemblyFixture; whole → 3 middle → 15 leaf; recovered+ordinary по 1; ADMIN arrange; системна роль tracker.",
      "testData": null,
      "expectedResult": "Whole=1/15; middle=0,2; raw=0,4; вкладені middle 0,2 → leaf 1; обидва предки; залишки незмінні.",
      "tags": "resource-viewer,disassembly,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RVW-DIS-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T12:15:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 909,
      "acId": "AC-07",
      "featureDbId": 176,
      "featureId": "REQ-RVW-DIS",
      "featureTitle": "Відстеження ресурсів після розбору",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Шукати nested whole, middle та raw у передачі leaf 1 після whole → middle → leaf.",
          "expectedText": "Whole=1/15; middle=0,2; raw=0,4; вкладені middle 0,2 → leaf 1; обидва предки; залишки незмінні."
        }
      ],
      "createdAt": "2026-12-18T10:13:13.712401",
      "updatedAt": "2026-12-18T10:44:18.177235"
    },
    {
      "id": 2050,
      "testId": "TC-RVW-DIS-API-012",
      "title": "Другий виріб зберігає відновлені складові та їхню сировину",
      "description": "com.erp.tests.functional.resource_viewer.ResourceViewerDisassemblyApiTest#differentProductRetainsRecoveredConstituents",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; динамічні локації; P=2raw, Q=3raw; A=3P+2Q; виготовити й розібрати 6A; B=2P+Q, виготовити 9B із відновлених партій; передати 2/4/3 B; ADMIN arrange, tracker read.",
      "testData": null,
      "expectedResult": "P=4/8/6; Q=2/4/3; raw=14/28/21; точні B/relocationId; сторонній target порожній; залишки й контроль незмінні.",
      "tags": "resource-viewer,disassembly,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RVW-DIS-API-012"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 912,
      "acId": "AC-10",
      "featureDbId": 176,
      "featureId": "REQ-RVW-DIS",
      "featureTitle": "Відстеження ресурсів після розбору",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "P/Q → A=3P+2Q → розбір → B=2P+Q → передати 2/4/3 B; шукати P,Q,raw і сторонній ресурс.",
          "expectedText": "P=4/8/6; Q=2/4/3; raw=14/28/21; точні B/relocationId; сторонній target порожній; залишки й контроль незмінні."
        }
      ],
      "createdAt": "2026-12-18T10:40:17.775858",
      "updatedAt": "2026-12-18T10:44:24.458081"
    },
    {
      "id": 2051,
      "testId": "TC-RVW-DIS-API-013",
      "title": "Інші кількості відокремлюють точне походження від відображення",
      "description": "com.erp.tests.functional.resource_viewer.ResourceViewerDisassemblyApiTest#alternativeNumbersSeparatePrecisionFromDisplay",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; динамічні локації; P=2raw, Q=3raw; A=3P+2Q; виготовити й розібрати 6A; B=2P+Q, виготовити 9B із відновлених партій; передати 2/4/3 B; ADMIN arrange, tracker read.",
      "testData": null,
      "expectedResult": "API A=4/3,8/3,2 з допуском 10^-12; частини P=4/8/6 та Q=2/4/3; залишки незмінні.",
      "tags": "resource-viewer,disassembly,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RVW-DIS-API-013"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T12:41:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 912,
      "acId": "AC-10",
      "featureDbId": 176,
      "featureId": "REQ-RVW-DIS",
      "featureTitle": "Відстеження ресурсів після розбору",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Для передач 2/4/3 B шукати початковий A й використані P/Q.",
          "expectedText": "API A=4/3,8/3,2 з допуском 10^-12; частини P=4/8/6 та Q=2/4/3; залишки незмінні."
        }
      ],
      "createdAt": "2026-12-18T10:40:21.969953",
      "updatedAt": "2026-12-18T10:44:30.75386"
    },
    {
      "id": 2052,
      "testId": "TC-RVW-DIS-API-014",
      "title": "Excel зберігає дроби на іншому виробі й інших числах",
      "description": "com.erp.tests.functional.resource_viewer.ResourceViewerDisassemblyApiTest#alternativeNumbersExportKeepsFractions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; динамічні локації; P=2raw, Q=3raw; A=3P+2Q; виготовити й розібрати 6A; B=2P+Q, виготовити 9B із відновлених партій; передати 2/4/3 B; ADMIN arrange, tracker read.",
      "testData": null,
      "expectedResult": "A=1,33333;2,66667;2 без округлення до цілого; точні накладні; залишки незмінні.",
      "tags": "resource-viewer,disassembly,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RVW-DIS-API-014"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T12:41:21",
      "executionStatusComment": null,
      "acceptanceCriterionId": 911,
      "acId": "AC-09",
      "featureDbId": 176,
      "featureId": "REQ-RVW-DIS",
      "featureTitle": "Відстеження ресурсів після розбору",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експортувати три накладні B за ціллю A; прочитати всі три значення та цілий контроль.",
          "expectedText": "A=1,33333;2,66667;2 без округлення до цілого; точні накладні; залишки незмінні."
        }
      ],
      "createdAt": "2026-12-18T10:40:26.137159",
      "updatedAt": "2026-12-18T10:44:37.031031"
    },
    {
      "id": 2053,
      "testId": "TC-RVW-DIS-UI-005",
      "title": "UI декомпозиція іншого виробу показує відновлені P та Q",
      "description": "com.erp.tests.ui.ResourceViewerDisassemblyUiTest#reassembledProductShowsItsConstituents",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; динамічні локації; P=2raw, Q=3raw; A=3P+2Q; виготовити й розібрати 6A; B=2P+Q, виготовити 9B із відновлених партій; передати 2/4/3 B; ADMIN arrange, tracker read.",
      "testData": null,
      "expectedResult": "Видимий B та обидві складові, підсумки P=4/8/6 і Q=2/4/3; XLSX має ті самі кількості; скріншоти й незмінні залишки.",
      "tags": "resource-viewer,disassembly,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RVW-DIS-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T12:43:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 912,
      "acId": "AC-10",
      "featureDbId": 176,
      "featureId": "REQ-RVW-DIS",
      "featureTitle": "Відстеження ресурсів після розбору",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Через UI вибрати P/Q та послідовно накладні B=2,4,3; завантажити Excel.",
          "expectedText": "Видимий B та обидві складові, підсумки P=4/8/6 і Q=2/4/3; XLSX має ті самі кількості; скріншоти й незмінні залишки."
        }
      ],
      "createdAt": "2026-12-18T10:40:30.325456",
      "updatedAt": "2026-12-18T10:44:43.288437"
    },
    {
      "id": 2054,
      "testId": "TC-RVW-DIS-UI-006",
      "title": "UI показує дробові предки на трьох інших кількостях",
      "description": "com.erp.tests.ui.ResourceViewerDisassemblyUiTest#alternativeNumbersUiKeepsFractions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; динамічні локації; P=2raw, Q=3raw; A=3P+2Q; виготовити й розібрати 6A; B=2P+Q, виготовити 9B із відновлених партій; передати 2/4/3 B; ADMIN arrange, tracker read.",
      "testData": null,
      "expectedResult": "Рядки та суми A=1,33333;2,66667;2; цілий контроль не змінюється; скріншоти й незмінні залишки.",
      "tags": "resource-viewer,disassembly,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RVW-DIS-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T12:42:46",
      "executionStatusComment": null,
      "acceptanceCriterionId": 911,
      "acId": "AC-09",
      "featureDbId": 176,
      "featureId": "REQ-RVW-DIS",
      "featureTitle": "Відстеження ресурсів після розбору",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Через UI шукати початковий A для накладних B=2,4,3; захопити кожен стан.",
          "expectedText": "Рядки та суми A=1,33333;2,66667;2; цілий контроль не змінюється; скріншоти й незмінні залишки."
        }
      ],
      "createdAt": "2026-12-18T10:40:34.505787",
      "updatedAt": "2026-12-18T10:44:49.601063"
    }
  ]
}
```
