# Excel-експорт історії: ізоляція дочірніх локацій

**На dev витік через Excel не відтворено. Новий регресійний тест `TC-HIST-TABS-UI-021` — PASS; framework — 112 PASS.**

## Перевірений сценарій

Створено власну батьківську P=`5278`, дочірні A/B та сторонню C. На P отримано унікальний ресурс у кількості 7, на A/B/C — різні ресурси по 3. Неадміністративний користувач мав лише LOCATION-гранти читання на P; відсутність inventory.history.read на A/B/C перевірено через effective permissions.

Перевірено реальні відповіді `/api/v1/export-analytics/export-operation-history` та завантаження через кнопку «Експорт в Excel» у табі «Ресурси». Запит UI містив лише storage=P та вибрані start/end. Відповіді й файли не підмінялися.

- Прямий export storage=A — **403**.
- Змішаний export storage=P&storage=A — **403**.
- LOCATION export storage=P через API — **200**, у XLSX рівно один дозволений рядок P=7.
- Той самий export через UI — **200**, у завантаженому XLSX рівно той самий дозволений ресурс P=7.
- Після зміни гранту на SUBTREE P явний export storage=A&storage=B — **200**, рівно два дочірні рядки по 3; P і стороння C відсутні.

У LOCATION-файлах відсутні назви ресурсів та локацій A/B/C. Перевірено всі листи, включно з прихованими рядками, а також XML-частини ZIP XLSX, де могли залишитися shared strings або інші приховані дані. Позитивні рядки з правильними локаціями та кількостями підтверджують, що перевірка не пройшла через порожній файл.

## Докази

- [API XLSX: LOCATION P](history-export-evidence/location-parent-api.xlsx), [розібрані рядки](history-export-evidence/location-parent-api.xlsx.rows.json).
- [Реальне завантаження UI XLSX: LOCATION P](history-export-evidence/location-parent-ui.xlsx), [розібрані рядки](history-export-evidence/location-parent-ui.xlsx.rows.json).
- [Позитивний SUBTREE XLSX: явні A+B](history-export-evidence/subtree-children-api.xlsx), [розібрані рядки](history-export-evidence/subtree-children-api.xlsx.rows.json).
- [Параметри й HTTP-статуси, рядки, SHA-256 файлів та відсутні XML-маркери](history-export-scope-evidence.json).
- [Результат TestNG та індекс скріншотів](history-export-dev-results.json).
- [XML прогону, 1 PASS](history-export-location-dev-20261027-verified-testng.xml).
- [Framework XML, 112 PASS](history-export-framework-testng.xml).

Відсутність витоку в експорті узгоджується з локальним backend: `ExportDbFacade.createSheetOperationHistory` передає до вибірки явно запитані storages. JSON-історія додатково розширює їх через getAllChildren. Висновок щодо Excel підтверджений фактичними файлами dev.

Відомий JSON/UI-дефект `TC-HIST-TABS-UI-020` залишається окремим активним FAIL. Цей запуск виконував Excel-кейс 021; його PASS не змінює результат попереднього дефекту.

## Автоматизація та запуск

Метод: `OperationHistoryTabsAccessUiTest#parentLocationExcelExportDoesNotLeakUngrantedChildren`.

Набір `operation-history-export` запускає тільки 021. Метод також входить до `operation-history-tabs`, `ui` та `regression` через вже зареєстрований клас. Додано endpoint у SSOT та контрольний ресурс P до наявної fixture з повним очищенням.

```powershell
./scripts/run_operation_history_tabs_dev.ps1 -Suite operation-history-export -RunId history-export-location-dev-20261027-verified
```

27.10.2026, **13:08:37–13:09:47, Europe/Kyiv**. Chrome headless, ERP dev, JDBC/SSH і глобальний sweep вимкнено. **1 PASS, 0 FAIL, 0 SKIP; BUILD SUCCESS.** Cleanup — PASS: гранти відкликані, користувач деактивований, власні отримання й нульові складські рядки прибрані, ресурси та всі чотири локації деактивовані з повторним читанням станів.

У першій технічній спробі POI успішно прочитав XLSX, але ZipInputStream не підтримав використані ZIP64 data descriptors. XML-перевірку переведено на читання центрального каталогу через ZipFile; після цього повний сценарій, включно з SUBTREE-контролем, пройшов. Очікування безпеки не послаблювалися.

## TCM

[Вимога](../../REQ-OPER-HIST-TABS.md) розширена до 10 AC та 21 автоматизованого кейсу. Новий AC-10 і кейс 021 синхронізовані та прочитані повторно.

- [Prod, feature 183](http://tcm.lab/projects/1?feature=183): окремий прогін **178**, environment=dev, COMPLETED, **1 PASS**. [Синхронізація](history-export-tcm-prod-sync.json), [readback прогону](history-export-tcm-prod-run.json).
- [Stage, feature 178](http://localhost:18100/projects/1?feature=178): окремий прогін **239**, environment=dev, COMPLETED, **1 PASS**. [Синхронізація](history-export-tcm-stage-sync.json), [readback прогону](history-export-tcm-stage-run.json).

В обох імпортах matched=1, unmatched=0, outOfScope=0. Попередній кейс 020 зберіг статус FAIL.
