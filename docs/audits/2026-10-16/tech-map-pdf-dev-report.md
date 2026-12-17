# Прогін PDF техкарт на dev

Дата: 16 жовтня 2026 року. ERP: https://dev.cukerochka.sbs.

Результат: 25 тестів; PASS: 23; FAIL: 2.

Помилки setup/cleanup: 0.

Підсумок об'єднує повний набір 21 тесту, 4 додані перевірки форматів/ліміту та повторну перевірку UI читача після уточнення навігаційних прав. Для повторених ID враховано останній результат.

Джерела TestNG: `target/tech-map-pdf-dev-final/surefire-reports/testng-results.xml`, `target/tech-map-pdf-formats-dev/surefire-reports/testng-results.xml`, `target/tech-map-pdf-reader-dev/surefire-reports/testng-results.xml`.

## Виявлені проблеми

- TC-TM-PDF-UI-003: після успішного upload PDF у комірці назви карти у списку немає download-посилання. Очікується доступне посилання під назвою; документ на історії версій і через API існує.
- TC-TM-PDF-UI-007: користувач лише з роллю «Відділ якості» отримує сторінку 403 на історії версій. Роль має manage та три аналітичні права, але не має read для техкарт; upload через API цієї ролі проходить.

## Результати

- TC-TM-PDF-API-002 — PASS (11315 мс).
- TC-TM-PDF-API-004 — PASS (11749 мс).
- TC-TM-PDF-API-010 — PASS (4219 мс).
- TC-TM-PDF-API-011 — PASS (4491 мс).
- TC-TM-PDF-API-008 — PASS (14723 мс).
- TC-TM-PDF-API-013 — PASS (19283 мс).
- TC-TM-PDF-API-005 — PASS (3705 мс).
- TC-TM-PDF-API-006 — PASS (17786 мс).
- TC-TM-PDF-API-003 — PASS (407 мс).
- TC-TM-PDF-API-007 — PASS (18368 мс).
- TC-TM-PDF-API-014 — PASS (4499 мс).
- TC-TM-PDF-API-009 — PASS (14026 мс).
- TC-TM-PDF-API-012 — PASS (3801 мс).
- TC-TM-PDF-API-001 — PASS (533 мс).
- TC-TM-PDF-UI-005 — PASS (6278 мс).
- TC-TM-PDF-UI-003 — FAIL (10996 мс).

```text
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("table tbody tr").filter(new Locator.FilterOptions().setHas(getByText("PDF-e0769f1e-f87f-49af-bfb7-71c22b76da00", new Page.GetByTextOptions().setExact(true)))).getByText("PDF-e0769f1e-f87f-49af-bfb7-71c22b76da00", new Locator.GetByTextOptions().setExact(true)).locator("xpath=ancestor::td[1]").locator("a[href$='/api/v1/technological-maps/attachments/b2265bfe-1871-4874-92f5-93d728afd5f0/file']")
```

![TC-TM-PDF-UI-003](tech-map-pdf-evidence/TC-TM-PDF-UI-003.png)

- TC-TM-PDF-UI-004 — PASS (5789 мс).
- TC-TM-PDF-UI-007 — FAIL (17497 мс).

```text
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(Pattern.compile("Історія версій:")))
```

![TC-TM-PDF-UI-007](tech-map-pdf-evidence/TC-TM-PDF-UI-007.png)

- TC-TM-PDF-UI-002 — PASS (23659 мс).
- TC-TM-PDF-UI-001 — PASS (6787 мс).
- TC-TM-PDF-UI-006 — PASS (5593 мс).
- TC-TM-PDF-API-018 — PASS (25354 мс).
- TC-TM-PDF-API-017 — PASS (3820 мс).
- TC-TM-PDF-API-016 — PASS (3615 мс).
- TC-TM-PDF-API-015 — PASS (4322 мс).

## Перевірка фреймворку

90/90 PASS; FAIL=0, SKIP=0. Перевірено JSON+file multipart, таймаути/маскування та включення нових класів у regression.


## TCM

[REQ-MFG-PDF](http://tcm.lab/projects/1?feature=157): документація, 8 AC, 25 ACTIVE кейсів з automation=true. Фактичні результати імпортовано через MCP у Test Run **112**: 25 matched, 23 PASS, 2 FAIL, жодного unmatched. Повторне читання Test Run підтвердило всі 25 статусів.

## Відтворення

```powershell
mvn test '-Denv=dev' '-Dsuite=tech-map-pdf' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dtest.output.directory=target/tech-map-pdf-dev-final'
```

Джерело: фактичний TestNG XML поточного прогону; FAIL зберігаються як FAIL. Тести перевіряють очікувану поведінку й не змінюють продукт.
