# Погоджена поведінка UI, TCM і деплой тестів — 20.10.2026

**Результат dev: 17/17 PASS — 13 API та 4 UI; 0 FAIL, 0 SKIP. BUILD SUCCESS, exitCode=0.** Помилок конфігурації й cleanup немає.

## Що змінено

За рішенням користувача активна кнопка та відправка конфліктного POST є нормальною поведінкою: бекенд повертає 400, форма пояснює конфлікт, дані не змінюються. Створено [нову документацію v2](../../PRODUCTION_RAW_BATCH_VALIDATION.md), оновлено AC-07 та `TC-PRB-UI-003`. Позначення `BUG-PRB-UI-001` більше не є чинним дефектом; історичний FAIL від 19.10 не переписувався.

Автотест `ProductionRawBatchValidationUiTest#conflictingRawBatchIsRejectedWithoutChangingData` тепер перевіряє реальний HTTP 400 із полем `batchUuid`, відкриту форму зі збереженим номером F, видиме пояснення та незмінність журналу, загальних/попартійних залишків й інгредієнтів. Помилково прийнятий POST залишається падінням і реєструється для cleanup.

## Розгортання

Оновлений код тестів розгорнуто в чинному **локальному Docker runner** як `erp-auto-test:local`.

- Image ID: `sha256:6b5cdaaec8f5863dbfd632216ea4cc44166879c230b24aa522a3fcd27f2c131f`.
- Збірка образу виконана штатною фазою `IMAGE_BUILD`; перезапуск сервісів не знадобився.
- Хеш UI-джерела всередині образу збігається з manifest; наявність нового скомпільованого методу підтверджена через `javap`.
- Runner run: `dd1780a6-e995-4c1e-bd00-f38c6d2b0d73`, `SUCCESS`, `importConfirmed=true`.
- Фактичне виконання тестів — приблизно 10:05–10:07 за Києвом, 20.10.2026. Власні випуски й виробничі зміни очищені, власні довідники та локації деактивовані; тимчасовий attempt-контейнер видалено.

Використано дозволений набір `production` із TCM scope фічі, який містить рівно 17 automation IDs. Саме 17 тестів виконано за TestNG; поле `total=210` у загальному progress runner рахує методи XML до фільтра й не є кількістю виконаних кейсів.

ERP `tk`/`tk-ui` не змінювалися. Образ зібрано з чинної робочої копії; Git push цим розгортанням не виконувався.

## TCM

В обох TCM створено/звірено `REQ-PROD-RAW-BATCH` під `REQ-WMS-013`: актуальна документація, **8 AC і 17 ACTIVE автокейсів** зі зв'язками API/UI. Кожен AC має принаймні один кейс; `TC-PRB-API-013` прив'язаний до AC-08 для явного покриття атомарності.

- Локальний TCM: feature DB ID `166`, [прогін 208](http://localhost:18100/test-runs/208), імпорт runner підтверджений, UI-кейс має PASS.
- Production TCM: feature DB ID `169`, [прогін 141](https://tcm.lab/test-runs/141), **17 PASS**, `unmatched=[]`, `outOfScope=[]`. Статуси прочитані назад після імпорту.

Прогін стосується **ERP dev**; публікація в production TCM не означає виконання на ERP production.

## Артефакти

- [Результати 17 тестів](production-raw-batch-dev-results.json), [TestNG XML](production-raw-batch-approved-testng.xml).
- [Manifest, статус runner і перевірка образу](production-raw-batch-deployment.json).
- [Local TCM sync](production-raw-batch-tcm-local-sync.json), [production TCM sync](production-raw-batch-tcm-prod-sync.json), [імпорт і readback прогону 141](production-raw-batch-tcm-prod-run.json).
- [HTTP 400 у прийнятому UI-кейсі](production-raw-batch-evidence/7ed53e3f-a3a3-40b3-bec9-37775e8b6220-attachment.txt), [стан форми після відхилення](production-raw-batch-evidence/664bbad7-a97d-4eb9-84d8-c246788ebf84-attachment.png).

Повний Maven log та Allure скопійовані в `target/production-raw-batch-runner-20261020/`. Додаткові EXT-сценарії з каталогу залишаються NOT_RUN і не входять до цих 17 результатів.
