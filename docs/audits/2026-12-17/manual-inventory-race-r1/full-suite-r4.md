# Повний equipment-provider — dev r4

2026-12-17, Europe/Kyiv. Запит: повний suite після виправлення тестів,
підтвердити чистий прогін та синхронізувати фактичні результати в обох TCM.
Статус виконання: завершено, чистий повний прогін. TCM синхронізовано й перевірено.

ERP frontend: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server.
Підтримуваний runner: `scripts/run_equipment_provider_dev.ps1 -RunId manual-inventory-race-dev-r4 -Suite equipment-provider`.
Стандартний POM, повна компіляція, без -Dtest і без виключень. Склад suite:
PersonalProviderApiTest та PersonalProviderUiTest — 9 TC / 10 invocations
(API-002 має два DataProvider rows). Попередні r1/r2/r3 збережені.

## Заплановане покриття

| AC | TC → метод | План |
|---|---|---|
| Початковий AC-1 / AC-05 | API-004 → concurrentPersonalReceiptsKeepUniqueNumbers | 201 + 400/409, зрозумілий конфлікт, без 500; повторний GET |
| Початковий AC-2 / AC-06 | API-005 → rejectedConcurrentReceiptRollsBackAllPositions | повний rollback, немає часткових даних; успішне й контрольне майно незмінні |
| Початковий AC-3 / AC-07 | API-006 → concurrentDistinctManualNumbersPersistIndependently | два 201, власні точні дані та унікальні ручні номери |
| Регресія / AC-07 | API-007 → concurrentAutomaticNumbersRemainUnique | два 201 та різні автоматичні номери |
| Суміжна регресія / AC-01…04 | API-001…003; UI-001…002 | джерела, count>1, негативні значення, RBAC, UI після reload, комплекти |

Fixture створює власні локації й дані; cleanup увімкнений. JDBC/SSH, загальний
sweep та зовнішні reporting listeners вимкнені. Результат імпортується один раз
за remoteRunId в явні TCM endpoint production http://tcm.local і stage
http://localhost:18100, project 1, після перевірки TestNG/Allure/cleanup.
Production ERP не тестується. HTTP overlap не доводить overlap транзакцій БД.

Тестовий код у цьому повторі не змінюється; framework r3 вже мав 193 PASS
після останніх виправлень. Повторного framework у цьому scope немає.
Контракт і SUT-ревізії описані в [основному звіті](report.md); SUT у цьому
повторі не перечитувався й не редагувався, нова свіжість його коду не заявляється.

## SHA-256 активів перед запуском

| Файл | SHA-256 |
|---|---|
| `src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java` | `1d4ac57cd16201b1ed622dda5238e93092ee0997cf8e12d3ebb6c14953bc331f` |
| `src/test/java/com/erp/tests/ui/PersonalProviderUiTest.java` | `f34584c604ffedac92de05dc79afb58d31f8fe40bb8665a3bc7e50dd8b6de886` |
| `src/main/java/com/erp/fixtures/PersonalProviderFixture.java` | `b743b64555ec2d7fbcd6f4c56aec3222c2a87d4ba2990ecc70513f1b4337bdf6` |
| `src/test/resources/suites/equipment-provider.xml` | `ab0e1afd7a02a3ff03bff78d18a4acb31088537f1a0ac32f555b83c32297d1da` |

## Фактичний результат r4

**Повний suite: 10 PASS / 0 FAIL / 0 SKIP.** TestNG і Allure узгоджені;
configuration failures/skips = 0, Maven exit 0 / BUILD SUCCESS.
10/10 fixture cleanup PASS; збережено 5 UI PNG. SHA-256 усіх перелічених
активів до й після запуску збігаються. Тестовий код під час прогону не змінювався.

[Повні результати, API GET, cleanup і UI-скріншоти](manual-inventory-race-dev-r4-evidence.md).
TCM payload містить 9 кейсів PASS; обидва DataProvider rows API-002 PASS,
тому агреговано в один PASS без втрати фактичної історії виконань.

## Фактичне покриття конкурентних AC

### concurrentAutomaticNumbersRemainUnique — PASSED

```text
conflict=false; companion=false; automatic=true; a=472967382031900..472967785439500; b=472967382021000..472967769403000; overlapMs=387.3711
statusA=201; statusB=201
```

```text
equipmentBefore=1; equipmentAfter=3; receiptsBefore=1; receiptsAfter=3; expectedEquipmentIds=[4153, 4152]; receiptEquipmentIds=[4153, 4152]; control and resource stock unchanged
```

### concurrentDistinctManualNumbersPersistIndependently — PASSED

```text
conflict=false; companion=false; automatic=false; a=473019318019700..473019762429400; b=473019317948000..473019842336700; overlapMs=444.4097
statusA=201; statusB=201
```

```text
equipmentBefore=1; equipmentAfter=3; receiptsBefore=1; receiptsAfter=3; expectedEquipmentIds=[4155, 4156]; receiptEquipmentIds=[4156, 4155]; control and resource stock unchanged
```

### concurrentPersonalReceiptsKeepUniqueNumbers — PASSED

```text
conflict=true; companion=false; automatic=false; a=473080440063400..473080875492800; b=473080439878700..473080833538600; overlapMs=393.4752
statusA=400; statusB=201
{"errors": [{"field": "items[0].inventoryNumber", "messages": ["Інвентарний номер «IP45cc66475485-MANUAL» вже існує", "Інвентарний номер «IP45cc66475485-MANUAL» вже існує"]}]}
```

```text
equipmentBefore=1; equipmentAfter=2; receiptsBefore=1; receiptsAfter=2; expectedEquipmentIds=[4158]; receiptEquipmentIds=[4158]; control and resource stock unchanged
```

### rejectedConcurrentReceiptRollsBackAllPositions — PASSED

```text
conflict=true; companion=true; automatic=false; a=473233995075600..473234294384500; b=473233995046600..473234300203300; overlapMs=299.3089
statusA=409; statusB=201
{"errors": [{"field": null, "messages": ["Інвентарний номер вже використовується в іншому отриманні. Вкажіть інший номер і повторіть"]}]}
```

```text
equipmentBefore=1; equipmentAfter=3; receiptsBefore=1; receiptsAfter=2; expectedEquipmentIds=[4170, 4172]; receiptEquipmentIds=[4170, 4172]; control and resource stock unchanged
```

Усі три AC первісного запиту PASS у цьому одному повному прогоні:
API-004 — зрозумілий конфлікт; API-005 — атомарність; API-006 — різні
ручні номери. API-007 — суміжна регресія автоматичних номерів. Інші
API/UI тести suite також PASS. Контрольні сутності й залишки незмінні;
власні отримання/майно видалені, ресурси/користувачі деактивовані,
моделі/локації архівовані з повторними GET. Сторонні дані не прибиралися.

Нових дефектів і блокувань виконання не виявлено. Повна ERP-регресія та
production ERP поза запитаним scope; цей прогін перевіряє equipment-provider.

TCM синхронізація завершена з перевіркою повторним GET: 9/9 кейсів PASS,
environment=dev, matched=9, unmatched=0. Історичні r1/r2/r3 не переписувалися.

- Production: [повний прогін 714](http://tcm.local/test-runs/714), [readback](manual-inventory-race-dev-r4-20261217-tcm-production-run.md).
- Stage: [повний прогін 386](http://localhost:18100/test-runs/386), [readback](manual-inventory-race-dev-r4-20261217-tcm-stage-run.md).

Статус роботи агента: завершено. Статус продукту в запитаному scope:
усі AC та повний equipment-provider suite PASS в одному виконанні r4.

