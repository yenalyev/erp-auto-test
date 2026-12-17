# TCM evidence

```json
{
  "query": "познач",
  "cases": [
    {
      "id": 71,
      "testId": "TC-DEF-027",
      "title": "Не можна створити брак виробництва на відправлену партію",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-DEF-002"
    },
    {
      "id": 72,
      "testId": "TC-DEF-028",
      "title": "Не можна створити брак при отриманні на вже використану партію (її вже використали в несерійному виробництві)",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-DEF-006"
    },
    {
      "id": 319,
      "testId": "TC-GP-024",
      "title": "willReplace при існуючому плані локації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-GP-08",
      "featureId": "REQ-GLOBAL-PLAN"
    },
    {
      "id": 1342,
      "testId": "TC-MFG-ADJ-API-001",
      "title": "Фактичний випуск брухту, редагування та повернення залишків",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-PROD-ADJUSTABLE-AMOUNTS"
    },
    {
      "id": 1343,
      "testId": "TC-MFG-ADJ-API-002",
      "title": "Валідація порожнього, від’ємного та нульового випуску брухту",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-PROD-ADJUSTABLE-AMOUNTS"
    },
    {
      "id": 1575,
      "testId": "TC-MSHP-UI-011",
      "title": "Регресія: FIFO-редагування не блокує кількість у доступних межах",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-08",
      "featureId": "REQ-MSHP"
    },
    {
      "id": 966,
      "testId": "TC-ORD-091",
      "title": "У журналі переміщень видача за заявкою позначена «Створено на основі замовлення №N»",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-ORD"
    },
    {
      "id": 996,
      "testId": "TC-ORD-UI-011",
      "title": "IN_PROGRESS+manage: «Позначити виконаним», booking panel",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "SKIPPED",
      "acId": "AC-12",
      "featureId": "REQ-ORD"
    },
    {
      "id": 1213,
      "testId": "TC-PG-001",
      "title": "Позначка виробничої групи зберігається у картці локації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-01",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 1684,
      "testId": "TC-RES-XLS-ID-API-001",
      "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-RES-EXPORT-ID"
    },
    {
      "id": 1685,
      "testId": "TC-RES-XLS-ID-API-002",
      "title": "ID відповідають ресурсам без зміщення метаданих",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-RES-EXPORT-ID"
    },
    {
      "id": 1686,
      "testId": "TC-RES-XLS-ID-API-003",
      "title": "Неавторизований користувач не завантажує ID",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-RES-EXPORT-ID"
    },
    {
      "id": 1687,
      "testId": "TC-RES-XLS-ID-UI-001",
      "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-RES-EXPORT-ID"
    },
    {
      "id": 611,
      "testId": "TC-RVW-ALT-001",
      "title": "Використано нестандартний компонент альтернативної групи",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-09",
      "featureId": "REQ-RVW-BOM"
    },
    {
      "id": 1355,
      "testId": "TC-TM-GRAPH-UI-005",
      "title": "Кольори альтернативних груп відповідають легенді, default позначено зірочкою",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MINOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-03",
      "featureId": "REQ-MFG-GRAPH"
    },
    {
      "id": 696,
      "testId": "TC-UI-PLANEXEC-012",
      "title": "Owner Add Favourite Via Manage Dialog",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-05",
      "featureId": "REQ-PLN-001"
    },
    {
      "id": 722,
      "testId": "TC-UI-TM-ALT-005",
      "title": "Список техкарт показує групи альтернатив у «Сировині» на обох брейкпойнтах",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-001-ALT"
    }
  ]
}
```
