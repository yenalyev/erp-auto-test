# Попап вкладень техкарти зі списку

16 жовтня 2026 року. Середовище: https://dev.cukerochka.sbs.

Погоджено кнопку «Вкладення» в колонці «Дії». Кнопка відкриває попап із файлами вибраної техкарти. Вимога посилання під назвою більше не застосовується.

Оновлено документацію REQ-MFG-PDF, AC-06, TC-TM-PDF-UI-003 та TC-TM-PDF-UI-004. ID кейсів та прив'язки автоматизації збережено; історичні прогони не змінені.

## Результат dev

**2/2 PASS**, помилки setup/cleanup: **0**.

- **UI-003 — PASS:** кнопка розташована в «Діях»; попап містить два PDF вибраної карти, які скачуються з точними байтами. URL списку не змінюється. Після закриття та відкриття іншої карти відображається тільки її вкладення.
- **UI-004 — PASS:** для карти без вкладень кнопки немає, попап не відкритий; перегляд версій доступний.

Framework: **90/90 PASS**, включно з RegressionSuiteCompletenessTest.

## TCM

[REQ-MFG-PDF](http://tcm.lab/projects/1?feature=157), Test Run **118**: імпортовано 2 результати, обидва matched та PASS, unmatched немає. Повторне читання прогону та кейсів підтвердило збережені статуси.

## Докази

### TC-TM-PDF-UI-003

Метод: `listAttachmentsPopupDownloadsOnlySelectedMapFiles`. Виконано: 2026-10-16T16:09:16 за Києвом; тривалість 26110 мс.

![TC-TM-PDF-UI-003](tech-map-pdf-popup-dev-20261016130756-evidence/TC-TM-PDF-UI-003.png)

### TC-TM-PDF-UI-004

Метод: `listWithoutAttachmentsHasNoPopupButton`. Виконано: 2026-10-16T16:09:45 за Києвом; тривалість 6267 мс.

![TC-TM-PDF-UI-004](tech-map-pdf-popup-dev-20261016130756-evidence/TC-TM-PDF-UI-004.png)

## Повторний запуск

```powershell
mvn test '-Denv=dev' '-Dtest=TechMapPdfUiTest#listAttachmentsPopupDownloadsOnlySelectedMapFiles+listWithoutAttachmentsHasNoPopupButton' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false'
```

Джерело результатів: `target/tech-map-pdf-popup-dev-20261016130756/surefire-reports/testng-results.xml`. Створені карти, вкладення й користувачі прибрано штатним cleanup.

