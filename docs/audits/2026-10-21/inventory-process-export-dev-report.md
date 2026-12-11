# Інвентаризація — експорт в Excel: dev, 21.10.2026

**Актуальний повтор: [7 PASS / 0 FAIL / 0 SKIP](inventory-process-export-dev-recheck-report.md), TCM run 148.** Нижче — історія збою 503; залишені тестові дані вже очищено.

**Оновлення 10:47:56 Europe/Kyiv:** dev відновився; залишені дані локації 4508 та ресурсів 5303/5304/5305 очищено й перевірено повторним читанням. [Доказ відновленого cleanup](inventory-process-export-dev-recovery.json). Нижче збережено історичний результат прогону під час 503.

**5 PASS / 1 FAIL / 1 BLOCKED. Повний UI-прогін не підтверджено через HTTP 503.**
ERP: `https://dev.cukerochka.sbs`, suite `inventory-process-export`.
Час завершеного фінального прогону: **10:22:43–10:26:48 Europe/Kyiv**.
3 configuration failures: дві перевірки незмінності даних після UI-тестів та cleanup UI-фікстури.

## Результати

- `TC-INV-EXPORT-API-001` — PASS: повні 14 колонок, 4 процеси / 6 рядків, точні числові дельти, 12 merged regions, усі автори/коментарі, дати Kyiv; коментар 1000 символів з Unicode, переносом та початковим `=` збережено текстом.
- `TC-INV-EXPORT-API-002` — PASS: CLOSED/REJECTED, ручне закриття та відхилення без даних проведення й ресурсних розбіжностей.
- `TC-INV-EXPORT-API-003` — PASS: включні межі дати запиту, автор, AND та порожні негативні вибірки.
- `TC-INV-EXPORT-API-004` — PASS: size=1/page=1 не обмежують книгу; повторний експорт у requestedAt DESC/id DESC.
- `TC-INV-EXPORT-API-005` — PASS: ресурс AND категорія, порожня книга, відновлення всіх рядків і merged regions після скидання.
- `TC-INV-EXPORT-UI-001` — FAIL: перша реальна книга завантажена й повністю перевірена; після reload друге завантаження завершилося timeout. Наступний контроль API повернув 503 `no available server`.
- `TC-INV-EXPORT-UI-002` — BLOCKED: TestNG SKIP через помилку попереднього AfterMethod, який отримав HTTP 503. Це не PASS і не підтвердження дефекту експорту.

Неавторизований контроль `/server/api/v1/users/me` після прогону також повертав 503
кілька разів. Проблема відтворена поза sandbox. За доступного API очікувався б
HTTP-результат авторизації; 503 підтверджує недоступність сервісу, а не проблему тестової сесії.
Успіх API-тестів не підтверджує невиконані браузерні сценарії.

## Очищення

API-фікстура, локація **4507**: cleanup PASS, власні залишки прибрані,
ресурси деактивовані, локація архівована.

UI-фікстура, локація **4508**, ресурси **5303/5304/5305**: cleanup FAIL через 503.
На момент цього прогону очищення цих даних **не було підтверджено**; о 10:47:56 його успішно завершено (див. оновлення вище). Точні назви, marker і джерело доказу володіння
збережені в [manifest](inventory-process-export-dev-pending-cleanup.json).
Не слід очищати інші локації чи ресурси за схожим префіксом.

Підготовлено й скомпільовано прицільний recovery-helper:
`target/InventoryProcessExportRecovery.java`, `target/inventory-process-export-recovery/`.
Перед змінами він звіряє base URL, точні ID/назви всіх чотирьох об’єктів і відсутність
чужих ресурсів на локації; потім прибирає власні залишки, деактивує ресурси й архівує локацію.
На момент початкового звіту через недоступність dev helper ще не виконував мутацій; пізніше він завершив очищення успішно.

Після відновлення dev, з кореня цього workspace:

```powershell
$env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD='1'
$taskRecoveryClasspath='target/inventory-process-export-recovery;' + (Get-Content target/inventory-process-export-recovery-classpath.txt -Raw).Trim()
& 'C:/Users/gigam/.jdks/corretto-21.0.9/bin/java.exe' '-Denv=dev' '-Duse.database=false' '-Dssh.enabled=false' '-Dframework.browser.channel=chrome' '-Dsuite.artifact.sweep=false' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' -cp $taskRecoveryClasspath InventoryProcessExportRecovery docs/audits/2026-10-21/inventory-process-export-dev-pending-cleanup.json
```

Повний повтор тестів після відновлення API та очищення:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File scripts/run_inventory_process_export_staging.ps1 -Environment dev
```

## Документація, TCM та докази

[Контракт, 3 AC та 7 автокейсів](../../REQ-INV-EXPORT.md).
[TCM run 147](https://tcm.lab/test-runs/147): `COMPLETED`, environment=`dev`,
5 PASS / 1 FAIL / 1 BLOCKED. Всі 7 automation IDs зіставлено,
`unmatched`/`outOfScope` порожні; повторне читання підтвердило статуси.

- [Машинні результати й SHA-256 доказів](inventory-process-export-dev-outage-results.json): 13 XLSX та 2 PNG.
- [Імпорт і повторне читання TCM](inventory-process-export-dev-tcm-run.json).
- TestNG XML: `target/inventory-process-export-dev-final-20261021/surefire-reports/testng-results.xml`.
- Maven log: `target/inventory-process-export-dev-final-20261021/maven.log`.
- Framework suite: 100 PASS / 0 FAIL / 0 SKIP, включно з повнотою regression.xml.
- [Окремий результат staging](inventory-process-export-staging-report.md): 7 FAIL через відсутність endpoint/елементів UI, помилок cleanup немає.

## Попередня спроба dev

Початковий dev-прогін: 7 FAIL / configuration failures=0 через помилку нового assertion.
API повертає diff-об’єкт з null-полями для процесу без розбіжностей; тест помилково
перетворював його на ресурс `null` з дельтою 0. Нормалізацію виправлено, очікування
порожніх Excel-комірок залишено незмінним. Cleanup цієї спроби успішний.
[Початкові результати](inventory-process-export-dev-initial-results.json) не імпортовано в TCM.
Фінальні п’ять API PASS отримані після цього виправлення; UI зупинила недоступність dev.
