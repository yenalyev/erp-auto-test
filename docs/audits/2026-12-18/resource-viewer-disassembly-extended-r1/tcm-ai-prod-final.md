# Final TCM readback

```json
{
  "base": "http://tcm.local",
  "feature": {
    "id": 243,
    "featureId": "REQ-RVW-DIS",
    "title": "Відстеження ресурсів після розбору",
    "description": "Погоджено 18.12.2026: увесь ланцюг походження через розбір, включно з початковим виробом, його сировиною та повторним використанням складових у новому виробі.",
    "documentation": "# REQ-RVW-DIS — Відстеження ресурсів після розбору\n\nДжерело: запит користувача 18.12.2026 «Відстеження ресурсів — враховувати ресурси які пройшли через розбір».\nСередовище: dev, `https://dev.cukerochka.sbs/server`.\n\n## Критерії приймання\n\n- **AC-01.** Складова, отримана з розбору та передана у власній партії, залишається доступною у відстеженні: журнал містить правильне переміщення й кількість, підсумок відповідає кількості переданих складових.\n- **AC-02.** Пошук іншої партії того самого ресурсу й повтор першого пошуку не змішують результати. Сторонній цільовий ресурс не повертає складову. Читання не змінює залишки власних локацій або контрольне переміщення.\n- **AC-03.** Вибір ресурсу й накладної через UI показує складову після розбору; підсумок, API та завантажений через UI Excel узгоджені за накладною, ресурсом і точною кількістю. Контрольна накладна не входить до експорту.\n- **AC-04.** Системна роль «Відстеження ресурсів» має доступ до пошуку й експорту складової після розбору; анонімні запити не отримують дані.\n- **AC-05.** Увесь ланцюг походження зберігається через розбір: пошук початкового розібраного виробу та його сировини за фактичними виробничими партіями знаходить як передачу відновленої складової, так і передачу нового виробу з неї. Показуються точні кількості початкового виробу та використаних частин; звичайна партія без такого походження не отримує чужого предка. UI та Excel показують початковий виріб, позначку «З розбору» й використані частини.\n- **AC-06.** Підсумки об'єднують релевантні шляхи походження без подвоєння. Пагінація не змінює загальну кількість, контрольна накладна виключається, фізичні переміщення для однієї явно вибраної цілі не дублюються.\n\n- **AC-07.** Після двох послідовних розборів відстежуються всі предки та первинна сировина; вкладені parts відображають обидва рівні з пропорційними кількостями.\n- **AC-08.** У передачі з кількох партій та у виробі зі змішаних входів походження належить лише відповідній частці; звичайна частка не отримує предка від розбору. Загальна кількість переданої позиції відрізняється від частки, що відповідає вибраному предку.\n- **AC-09.** API, підсумки й Excel зберігають дробові частки без округлення до цілого. UI показує дробові кількості також для значень понад одиницю (1,5 залишається 1,5); відображення до п’яти десяткових знаків не змінює точних підсумків. Для 1/15 і 1/3 допустиме числове відхилення API не більше 10^-12. Користувач окремо підтвердив, що Excel може зберігати дроби до п’яти знаків: 1/15 → 0,06667; 1/3 → 0,33333.\n\n## Погоджений scope\n\nКористувач 18.12.2026 підтвердив: «Так, увесь ланцюг походження» — початковий розібраний виріб, його сировина за фактичними виробничими партіями та повторне використання складових у новому виробі входять до scope.\n\nForgejo містить реалізацію такого простежування, вкладені `parts`, позначку «З розбору», змішані джерела, пропорційні частки й повторні розбори. Реалізація не замінює погоджені бізнес-очікування. Додатковий запит користувача включає багаторазовий розбір, змішані партії та дробові округлення. На уточнення користувач відповів «Показувати дроби без округлення до цілого»; це правило має пріоритет над поточною реалізацією UI. Максимум між кількома виходами, гранична глибина та цикли залишаються поза доданими сценаріями.\n\n## Автоматизація\n\n`ResourceViewerDisassemblyApiTest`: TC-RVW-DIS-API-001 → AC-01/02; 002 → AC-02; 003 → AC-03; 004 → AC-04.\n`ResourceViewerDisassemblyUiTest`: TC-RVW-DIS-UI-001 → AC-03/04.\nTC-RVW-DIS-API-005/006 → AC-05; TC-RVW-DIS-API-007 → AC-06; TC-RVW-DIS-UI-002 → AC-05.\nSuite `resource-viewer-disassembly`; класи також включені в `resource-viewer` і `regression`.\n\nFixture створює батьківську, виробничу, приймальну та контрольну локації, п'ять ресурсів, техкарти, виробничі факти й розбір: 12 raw → 6 part → 6 whole → 6 recovered part. Передано 2 recovered part; 2 recovered part використано у виробництві rebuilt, з якого передано 1. Окремо виготовлено звичайну партію part і передано 1. Усі зміни через ADMIN; читання через ізольовану системну роль на власній локації. Cleanup працює лише з власними ID, архівацію перевіряє повторним GET.\n\nОчікування: direct recovered — raw=4, whole=2, parts=[part 2]; rebuilt — raw=2, whole=1, parts=[part 1]; звичайна партія part — raw=2 без whole. Разом для двох вибраних шляхів raw=6, whole=3.\nCleanup завершує власні переміщення та архівує локації, карти й ресурси; виробнича історія лишається на ізольованих архівних локаціях. Скасування спожитого виробничого ланцюга не є cleanup-контрактом цього тесту.\n\n## Конкурентність\n\nФіча виконує читання журналу, підсумків і експорту. Вона не резервує та не змінює залишки або номери. Підготовка виробництва й розбору є arrange, а конкурентна мутація запасів не входить до цієї зміни. Обов'язковий race-сценарій для відстеження не потрібний; перевіряються повторне читання, ізоляція кешу й незмінність залишків.\n\n## Розширені сценарії\n\nTC-RVW-DIS-API-008 → AC-07; API-009 → AC-08; API-010/011 → AC-09; UI-003 → AC-09; UI-004 → AC-07/08.\nДві стадії: 2 whole (raw 6 на одиницю) → 6 middle → 30 leaf. Передачі leaf 1, 5 і 22,5 означають whole 1/15, 1/3 та 1,5; middle 0,2, 1 і 4,5. Перші дві разом дають whole=0,4.\nЗмішана передача: recovered part 1 + ordinary part 1 за двома явними UUID — whole=1, raw=4, itemAmount=2, matched amount=1. Окремий rebuilt 2 із recovered part 1 + ordinary part 1 має whole=1 і raw=4.\n",
    "module": "RVW",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-RVW",
    "acceptanceCriteria": [
      {
        "id": 1361,
        "acId": "AC-01",
        "text": "Складова, отримана з розбору та передана у власній партії, залишається доступною у відстеженні: журнал містить правильне переміщення й кількість, підсумок відповідає кількості переданих складових.",
        "featureDbId": 243,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-001"
        ]
      },
      {
        "id": 1362,
        "acId": "AC-02",
        "text": "Пошук іншої партії того самого ресурсу й повтор першого пошуку не змішують результати. Сторонній цільовий ресурс не повертає складову. Читання не змінює залишки власних локацій або контрольне переміщення.",
        "featureDbId": 243,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-002"
        ]
      },
      {
        "id": 1363,
        "acId": "AC-03",
        "text": "Вибір ресурсу й накладної через UI показує складову після розбору; підсумок, API та завантажений через UI Excel узгоджені за накладною, ресурсом і точною кількістю. Контрольна накладна не входить до експорту.",
        "featureDbId": 243,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-003",
          "TC-RVW-DIS-UI-001"
        ]
      },
      {
        "id": 1364,
        "acId": "AC-04",
        "text": "Системна роль «Відстеження ресурсів» має доступ до пошуку й експорту складової після розбору; анонімні запити не отримують дані.",
        "featureDbId": 243,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-004"
        ]
      },
      {
        "id": 1365,
        "acId": "AC-05",
        "text": "Увесь ланцюг походження зберігається через розбір: пошук початкового розібраного виробу та його сировини за фактичними виробничими партіями знаходить як передачу відновленої складової, так і передачу нового виробу з неї. Показуються точні кількості початкового виробу та використаних частин; звичайна партія без такого походження не отримує чужого предка. UI та Excel показують початковий виріб, позначку «З розбору» й використані частини.",
        "featureDbId": 243,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-005",
          "TC-RVW-DIS-API-006",
          "TC-RVW-DIS-UI-002"
        ]
      },
      {
        "id": 1366,
        "acId": "AC-06",
        "text": "Підсумки об'єднують релевантні шляхи походження без подвоєння. Пагінація не змінює загальну кількість, контрольна накладна виключається, фізичні переміщення для однієї явно вибраної цілі не дублюються.",
        "featureDbId": 243,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-007"
        ]
      },
      {
        "id": 1367,
        "acId": "AC-07",
        "text": "Після двох послідовних розборів відстежуються всі предки та первинна сировина; вкладені parts відображають обидва рівні з пропорційними кількостями.",
        "featureDbId": 243,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-008",
          "TC-RVW-DIS-UI-004"
        ]
      },
      {
        "id": 1368,
        "acId": "AC-08",
        "text": "У передачі з кількох партій та у виробі зі змішаних входів походження належить лише відповідній частці; звичайна частка не отримує предка від розбору. Загальна кількість переданої позиції відрізняється від частки, що відповідає вибраному предку.",
        "featureDbId": 243,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-009"
        ]
      },
      {
        "id": 1369,
        "acId": "AC-09",
        "text": "API, підсумки й Excel зберігають дробові частки без округлення до цілого. UI показує дробові кількості також для значень понад одиницю (1,5 залишається 1,5); відображення до п’яти десяткових знаків не змінює точних підсумків. Для 1/15 і 1/3 допустиме числове відхилення API не більше 10^-12. Користувач окремо підтвердив, що Excel може зберігати дроби до п’яти знаків: 1/15 → 0,06667; 1/3 → 0,33333.",
        "featureDbId": 243,
        "featureId": "REQ-RVW-DIS",
        "featureTitle": "Відстеження ресурсів після розбору",
        "testIds": [
          "TC-RVW-DIS-API-010",
          "TC-RVW-DIS-API-011",
          "TC-RVW-DIS-UI-003"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 3090,
      "testId": "TC-RVW-DIS-API-001",
      "title": "Складова після розбору та ізоляція звичайної партії",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3091,
      "testId": "TC-RVW-DIS-API-002",
      "title": "Сторонній ресурс не повертає складову після розбору",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3092,
      "testId": "TC-RVW-DIS-API-003",
      "title": "Excel складової після розбору має точну накладну й кількість",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3093,
      "testId": "TC-RVW-DIS-API-004",
      "title": "Анонімний пошук та експорт складової після розбору заборонені",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3095,
      "testId": "TC-RVW-DIS-API-005",
      "title": "Сировина зберігає походження через розбір і повторне використання",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3096,
      "testId": "TC-RVW-DIS-API-006",
      "title": "Початковий виріб знайдено через відновлену складову й новий виріб",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3097,
      "testId": "TC-RVW-DIS-API-007",
      "title": "Пагінація й сумування двох шляхів походження без подвоєння",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3099,
      "testId": "TC-RVW-DIS-API-008",
      "title": "Два розбори з вкладеними частинами та первинною сировиною",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-07",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3100,
      "testId": "TC-RVW-DIS-API-009",
      "title": "Ізоляція походження змішаної передачі та змішаного виробництва",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-08",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3101,
      "testId": "TC-RVW-DIS-API-010",
      "title": "Точні дробові частки та сумування після двох розборів",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3102,
      "testId": "TC-RVW-DIS-API-011",
      "title": "Excel зберігає дробові кількості й вкладені частини",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-09",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3094,
      "testId": "TC-RVW-DIS-UI-001",
      "title": "UI пошук та завантаження Excel складової після розбору",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3098,
      "testId": "TC-RVW-DIS-UI-002",
      "title": "UI та Excel показують початковий виріб і сировину після повторного використання",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3103,
      "testId": "TC-RVW-DIS-UI-003",
      "title": "UI показує дробові кількості без округлення до цілого",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-09",
      "featureId": "REQ-RVW-DIS"
    },
    {
      "id": 3104,
      "testId": "TC-RVW-DIS-UI-004",
      "title": "UI показує вкладене й змішане походження",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-RVW-DIS"
    }
  ],
  "confirmedExportCase": {
    "id": 3102,
    "testId": "TC-RVW-DIS-API-011",
    "title": "Excel зберігає дробові кількості й вкладені частини",
    "description": "com.erp.tests.functional.resource_viewer.ResourceViewerDisassemblyApiTest#exportPreservesFractionalAncestry",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "FUNCTIONAL",
    "preconditions": "ERP dev; власні динамічні локації/ресурси; базовий і розширений ланцюг ResourceViewerDisassemblyFixture; whole → 3 middle → 15 leaf; recovered+ordinary по 1; ADMIN arrange; системна роль tracker.",
    "testData": null,
    "expectedResult": "Три точні накладні; whole=0,06667; 0,33333; 1,5 (погоджені 5 десяткових знаків); вкладені middle та leaf; залишки незмінні.",
    "tags": "resource-viewer,disassembly,automated",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [
      "TC-RVW-DIS-API-011"
    ],
    "uiAutomationIds": [],
    "parameterized": false,
    "executionStatus": "FAIL",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-18T12:19:52",
    "executionStatusComment": null,
    "acceptanceCriterionId": 1369,
    "acId": "AC-09",
    "featureDbId": 243,
    "featureId": "REQ-RVW-DIS",
    "featureTitle": "Відстеження ресурсів після розбору",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Експортувати три точні nested накладні й прочитати XLSX.",
        "expectedText": "Три точні накладні; whole=0,06667; 0,33333; 1,5 (погоджені 5 десяткових знаків); вкладені middle та leaf; залишки незмінні."
      }
    ],
    "createdAt": "2026-12-18T10:19:17.152599",
    "updatedAt": "2026-12-18T10:22:42.366153"
  }
}
```
