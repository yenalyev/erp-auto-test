# Інвентаризація — експорт в Excel: staging, 21.10.2026

**0 PASS / 7 FAIL / 0 SKIP. Помилок setup/cleanup: 0.**
ERP: `https://stage.cukerochka.sbs`, suite `inventory-process-export`.
Фактичний час: **10:16:23–10:19:09 Europe/Kyiv** (включно з setup/cleanup).
Фінальний код: 5 API та 2 UI тести з документа [REQ-INV-EXPORT](../../REQ-INV-EXPORT.md).

## Причини FAIL

- `TC-INV-EXPORT-API-001…005`: авторизований `GET /server/api/v1/storages/inventory/processes/export` повертає **404**, очікується 200 і XLSX. API списку та створення/проведення інвентаризацій працюють: fixture створив усі 4 процеси й підтвердив точні розбіжності та залишки.
- `TC-INV-EXPORT-UI-001`: у «Інвентаризація → Закриті» показано всі 4 власні процеси, але кнопка з `data-testid=inventory-processes-export` відсутня; click завершується timeout.
- `TC-INV-EXPORT-UI-002`: відсутнє поле `inventory-processes-filter-resource-name`; fill завершується timeout.

У поточному staging функціональність недоступна. Ймовірна причина — відмінність
розгорнутої версії від контракту у вихідному коді; факт deployment цим прогоном не перевірявся.
Вміст XLSX на staging не перевірено, оскільки endpoint не повертає книгу.
Очікування не послаблені. Backend/frontend не змінювалися.

## Валідація та очищення

Збірка фінального набору успішна. Окремий framework suite: **100 PASS / 0 FAIL / 0 SKIP**,
зокрема перевірка повноти `regression.xml`. Python-скрипти компілюються,
PowerShell runner проходить перевірку синтаксису; XML усіх змінених наборів валідний.

Після кожного тесту незмінність процесів і залишків підтверджена.
Cleanup завершився без помилок: власні залишки прибрані, ресурси деактивовані,
локації архівовані. Історичні записи лишаються в архівованих тестових локаціях.

## TCM та докази

[TCM run 146](https://tcm.lab/test-runs/146): `COMPLETED`, environment=`staging`, всі 7 кейсів FAIL.
Імпорт зіставив всі 7 automation IDs, `unmatched` та `outOfScope` порожні.
Повторне читання підтвердило результати.

- [Машинні результати та SHA-256 знімків](inventory-process-export-staging-results.json).
- [Збережений TCM run](inventory-process-export-staging-tcm-run.json).
- TestNG XML: `target/inventory-process-export-staging-verified-20261021/surefire-reports/testng-results.xml`.
- XLSX немає, оскільки всі API експорту повернули 404. Два PNG збережено поруч у каталозі доказів.

## Повторення

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File scripts/run_inventory_process_export_staging.ps1
```

Початкова sandbox-спроба: 7 BLOCKED через DNS/ініціалізацію браузера, 4 configuration failures.
Це окремий [діагностичний результат](inventory-process-export-staging-initial-results.json), його не імпортовано в TCM.
Наступний запуск: 7 FAIL, configuration failures=0; обидва UI-тести спершу залежали від поля пошуку.
Для фінальної перевірки повної книги цю зайву залежність прибрано: UI-001 тепер безпосередньо перевіряє кнопку Excel.
Попередній результат збережено в `inventory-process-export-staging-attempt2-results.json`.
Повний framework-прогін у sandbox завис; його зупинено. Завершений повтор поза sandbox дав 100 PASS.
