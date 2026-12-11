# Інвентаризація — експорт в Excel: повтор dev, 21.10.2026

**7 PASS / 0 FAIL / 0 SKIP. Помилок setup/cleanup: 0. Maven exit code: 0.**
ERP: `https://dev.cukerochka.sbs`, suite `inventory-process-export`.
Час виконання suite: **10:49:27–10:51:32 Europe/Kyiv**, включно з підготовкою та очищенням даних.

## Доступність та очищення попереднього прогону

Dev відновився: контроль API без авторизації повернув 401 замість попереднього 503;
авторизовані операції очищення й усі наступні тести виконалися успішно.

**О 10:47:56 очищено локацію 4508 та ресурси 5303/5304/5305.**
Перед змінами звірено точні ID/назви зі збереженими відповідями API та перевірено,
що на локації немає чужих ресурсів. Повторне читання підтвердило порожні залишки,
неактивність усіх трьох ресурсів та архівування локації.
[Доказ очищення](inventory-process-export-dev-recovery.json),
[manifest володіння зі статусом RECOVERED](inventory-process-export-dev-pending-cleanup.json).

## Повторний прогін

- **5 API PASS:** повна структура книги й метадані; CLOSED/REJECTED; дати та автор; незалежність від пагінації; ресурс/категорія, порожня вибірка та скидання.
- **2 UI PASS:** реальні завантаження через кнопку Excel, повтор після reload; порожній пошук, один ресурс та відновлення повної книги після очищення поля.

Перевірено 14 колонок, числові ID й дробові дельти, дати Kyiv, авторів і незалежні
коментарі, 1000-символьний Unicode-текст, відсутність виконуваних формул,
точний склад рядків та merged regions. Після кожного тесту підтверджено
незмінність процесів і залишків.

Обидва AfterClass cleanup мають PASS: нові тестові локації **4509/4510** очищені
й архівовані, ресурси **5306–5311** деактивовані. Даних цього чату, які очікують
очищення після попереднього збою 503, більше немає. Історичні процеси збережено
в архівованих тестових локаціях.

Код тестів у цьому повторі не змінювався. [Контракт і 7 автокейсів](../../REQ-INV-EXPORT.md).

## TCM та докази

[TCM run 148](https://tcm.lab/test-runs/148): `COMPLETED`, environment=`dev`, всі 7 кейсів PASS.
Імпорт зіставив усі automation IDs; `unmatched` та `outOfScope` порожні.
Повторне читання підтвердило всі статуси.

- [Машинні результати та SHA-256 доказів](inventory-process-export-dev-recheck-results.json): **17 XLSX та 4 PNG**.
- [TCM import/readback](inventory-process-export-dev-recheck-tcm-run.json).
- TestNG XML: `target/inventory-process-export-dev-recheck-20261021-1048/surefire-reports/testng-results.xml`.
- Maven log: `target/inventory-process-export-dev-recheck-20261021-1048/maven.log`.
- [Попередній dev-прогін під час 503](inventory-process-export-dev-report.md) збережено як історичний.

Команда виконаного повтору:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File scripts/run_inventory_process_export_staging.ps1 -Environment dev -RunId inventory-process-export-dev-recheck-20261021-1048
```

ERP staging цим повтором не перевірявся; його [окремий попередній результат](inventory-process-export-staging-report.md) не змінено.
