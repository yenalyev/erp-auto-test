# Експорт залишків в Excel — dev, 21.10.2026

**Результат: 9 PASS / 0 FAIL / 0 SKIP; помилок конфігурації немає.**
ERP: `https://dev.cukerochka.sbs`. TestNG suite: `inventory-excel-export`.
Фактичний час suite: **09:38:59–09:43:52 Europe/Kyiv** (разом із setup/cleanup).
Повторний framework suite: **100 PASS / 0 FAIL / 0 SKIP**, включно з перевіркою повноти regression.xml.

## Що додано

- [Документація й 9 сценаріїв](../../INVENTORY_EXCEL_EXPORT_TEST_PLAN.md), 4 критерії приймання.
- `InventoryExcelFixture`: власні A/B, дочірня, порожня й чужа локації; унікальні ресурси, дробові залишки, постачальники, теги та нульовий рядок.
- `InventoryExcelAssertions`: точні ключі склад/ресурс і кількості в обох аркушах, числові типи, бронювання, Unicode, заголовки, порядок складських колонок, порожні комірки та відсутність зайвих рядків.
- `InventoryExcelExportApiTest` (7) і `InventoryExcelExportUiTest` (2); окремий suite, реєстрація в inventory та regression.
- Повторювані скрипти синхронізації TCM і збору фактичних результатів/доказів.

## Фактичні перевірки

- `TC-INV-XLSX-API-001`: дві явні локації, дробові кількості, точні рядки та підсумки — PASS.
- `TC-INV-XLSX-API-002`: Admin бачить доступну ієрархію; locations=A обмежує вибірку; owner з LOCATION-grants на A/B не отримує child — PASS.
- `TC-INV-XLSX-API-003`: пошук, категорія, ресурс, тег, постачальник, OR постачальників і перетин — PASS.
- `TC-INV-XLSX-API-004`: showZeroStock false → true → false та default; числовий 0 тільки при true — PASS.
- `TC-INV-XLSX-API-005`: порожня книга, потім повна вибірка після скидання — PASS.
- `TC-INV-XLSX-API-006`: A+foreign повертає 403, дозволений контроль успішний — PASS.
- `TC-WMS-007-026`: реальна бронь 0.5/1.25 при валових залишках 2.25/3.5; агрегат 5.75 та окрема бронь 1.75 — PASS.
- `TC-INV-XLSX-UI-001`: пошук R → B-only → очистити, три справжні завантаження та актуальний payload — PASS.
- `TC-INV-XLSX-UI-002`: порожній пошук, потім нульовий ресурс із перемикачем on/off — PASS.

Усі сценарії перевіряють незмінність залишків fixture, включно з чужою локацією.
Залишки очищені, власні ресурси, локації й користувачі деактивовані; замовлення для броні скасовані.
У фінальному логу немає повідомлень про невдалий cleanup.

## TCM

Production: `http://tcm.lab`, project 1, фіча `REQ-WMS-007-EXCEL`, DB id **130**.
[Прогін 144](https://tcm.lab/test-runs/144): **COMPLETED, environment=dev, 9 PASS**.
Імпорт зіставив усі 9 automation IDs; unmatched/outOfScope порожні. Повторне читання run підтвердило статуси та час виконання кожного тесту.

Stage TCM (локальний, адресу підтверджено користувачем 21.10.2026): `http://localhost:18100`, project 1, та сама фіча, DB id **133**.
[Stage-прогін 209](http://localhost:18100/test-runs/209): **COMPLETED, environment=dev, 9 PASS**.
Усі 9 IDs зіставлено, unmatched/outOfScope порожні; результат перевірено повторним читанням.
Локальний сервер повернув 405 для нового AI endpoint імпорту, тому фактичні результати записані через його штатний `/api/autotest/runs`.

В обох середовищах повне повторне читання підтвердило точні документацію, тексти AC, кейси, кроки й API/UI automation links.
Існуючі TC-WMS-007-023/024/025/028 збережені. TC-WMS-007-026 оновлено під реальну перевірку ненульової броні.
Документація, кейси та результати dev-прогону синхронізовані в обидва запитані середовища TCM: production і stage. Позначка `environment=dev` у прогонах означає середовище ERP, на якому виконувалися тести.

## Артефакти

- [Результати й manifest доказів](inventory-excel-dev-results.json): 25 XLSX та 4 PNG з фінального Allure run; самі файли у `inventory-excel-evidence/`.
- [Prod: перевірка документації/кейсів](inventory-excel-tcm-prod-sync.json), [результат і readback run](inventory-excel-tcm-prod-run.json).
- [Stage (local): перевірка документації/кейсів](inventory-excel-tcm-local-sync.json), [результат і readback run](inventory-excel-tcm-local-run.json).
- [TCM payload](inventory-excel-tcm-payload.json).

Команда фінального запуску:

```powershell
mvn test -Denv=dev -Dsuite=inventory-excel-export -Duse.database=false -Dssh.enabled=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dtest.output.directory=target/inventory-excel-dev-final-20261021 -Dallure.results.directory=target/inventory-excel-dev-final-20261021/allure-results -Drunner.progress.file=target/inventory-excel-dev-final-20261021/progress.json
```

TCM reporting під час Maven вимкнено; опубліковані тільки фактичні фінальні результати з TestNG XML.
Тести не змінюють backend/frontend. Серверна пагінація понад 100 ресурсів цим suite окремо не перевірена.

## Історія перевірки

Перший dev-прогін: 8 PASS / 1 FAIL. Тест ієрархії помилково очікував child від owner з grant лише на A/B.
Виправлено arrange/очікування: Admin перевіряє всю доступну ієрархію, owner — свою дозволену частину.
Додано перевірку suppliers. Фінальний повний suite: 9 PASS.

Одна спроба фінальної збірки була заблокована неоднозначним `assertThat(Row)` у `InventoryProcessExcelAssertions.java` зі спільного workspace.
Мінімальне приведення до `Object` усунуло неоднозначність overload; повторний framework suite пройшов 100/100.
