# Повторна перевірка двох багів PDF на dev

16 жовтня 2026 року, 14:33 за Києвом. Середовище: https://dev.cukerochka.sbs.

Повторно виконано лише TC-TM-PDF-UI-003 і TC-TM-PDF-UI-007. Результат: **0 PASS, 2 FAIL**, без помилок setup/cleanup. Обидві початкові проблеми відтворюються на доступному dev.

## Фактичні результати

- **TC-TM-PDF-UI-003 — FAIL.** PDF успішно додано через API. У таблиці списку під назвою відповідної техкарти відсутнє download-посилання.
- **TC-TM-PDF-UI-007 — FAIL.** Новий користувач лише з системною роллю «Відділ якості» отримує сторінку 403 при відкритті історії версій; додавання PDF через інтерфейс недоступне.

## TCM

[REQ-MFG-PDF](http://tcm.lab/projects/1?feature=157), Test Run **117**: імпортовано 2 фактичні результати, обидва matched; unmatched немає. Повторне читання прогону та обох кейсів підтвердило FAIL. Попередній Test Run 112 збережено.

## Докази

### TC-TM-PDF-UI-003

Метод: `listShowsDownloadLinkUnderMapName`. Початок: 2026-10-16T14:33:11; тривалість: 25955 мс.

![TC-TM-PDF-UI-003](tech-map-pdf-bugfix-dev-20261016113153-evidence/TC-TM-PDF-UI-003.png)

### TC-TM-PDF-UI-007

Метод: `qualityDepartmentCanUploadThroughUi`. Початок: 2026-10-16T14:33:38; тривалість: 19926 мс.

![TC-TM-PDF-UI-007](tech-map-pdf-bugfix-dev-20261016113153-evidence/TC-TM-PDF-UI-007.png)

## Запуск

```powershell
mvn test '-Denv=dev' '-Dtest=TechMapPdfUiTest#listShowsDownloadLinkUnderMapName+qualityDepartmentCanUploadThroughUi' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dtest.output.directory=target/tech-map-pdf-bugfix-dev-20261016113153'
```

Фактичний TestNG XML: `target/tech-map-pdf-bugfix-dev-20261016113153/surefire-reports/testng-results.xml`. Усі створені для прогону карти, вкладення та користувачі пройшли cleanup. Автотести не змінювалися.

