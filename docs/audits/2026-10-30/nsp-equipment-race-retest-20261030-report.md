# Ретест гонки створення обладнання — 2026-10-30

Середовище: **dev**, `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Дата/час — Europe/Kyiv. Production ERP не тестувався. Запит користувача: повторно перевірити кейс і оформити баг-тікет у чаті.

**Результат роботи агента: завершено; дефект повторно підтверджено.** Новий прогін `nsp-equipment-race-retest-20261030-01`: **2PASS/1FAIL/0SKIP**, configuration failures0, усі3 cleanup PASS. Погоджений вузький scope виконано; немає неприбраних даних або блокувань синхронізації. Загальний стан усієї фічі за цим вузьким ретестом не переоцінюється.

## Кейс і покриття

- REQ-NSP-OUTPUT AC-06 → TC-NSP-OUT-API-006 → `NonSeriesOutputApiTest#compatibleOutputs`: **FAIL**, 13:35:41, тривалість26969ms. Початковий сценарій повторено без зміни Java: та сама нова модель/категорія, різні серійні номери, достатня спільна сировина, прогріта авторизація та barrier.
- AC-06 → TC-NSP-OUT-API-005 → `conflictingOutputs`: **PASS**, 13:36:20. Конфліктна витрата20 проти двох операцій по14 не перевитрачає запас.
- AC-03, близька API-регресія → TC-NSP-OUT-API-002 → `equipmentOutput`: **PASS**, 13:36:44. Звичайне створення двох обладнань, повторний GET, видалення та повернення сировини. UI-частина AC-03 цим запуском не перевірялася.

Кейс006 уточнено в обох TCM: обидва запити використовують **одну й ту саму ще відсутню модель**, одну категорію та неперетинні серійні номери. Збережено expectedResult, AC-зв'язок і automation ID. Бізнес-очікування не переписувалось під HTTP500. Дублікати кейсів та зовнішні bug issues не створювалися; текст тікета надано в чаті.

## Фактичні докази гонки

Підготовка: власна A6951, контрольна C6952, raw6849; залишки20/9; категорія265. Модель `nsp-output-1f51d387-73d7-4143-b979-eaba0957003f` до запитів не створювалася. У двох POST `productKind=EQUIPMENT`, amount2, workerQty1, витрата raw3 на одиницю. Перший запит має серійні номери з суфіксами1/2, другий3/4. Загальна потрібна сировина12 ≤20.

Запити до `POST /api/v1/non-series-production`:

- HTTP200: клієнтський монотонний інтервал `968388655842800..968390109405500`ns.
- HTTP500: `968388655860300..968390109407700`ns; тіло `Something went wrong`.

Клієнтське перекриття доведене; перекриття транзакцій БД і серверна причина не встановлені.

Повторний GET одразу після обох відповідей: один виробничий запис1359, amount2; два обладнання2774/2775, інвентарні номери `EQ-2026-1632`/`EQ-2026-1633`; raw14, контроль9. Другого запису й ще двох обладнань немає. Часткового другого результату або подвійного списання у цьому snapshot не виявлено.

Очікуваний кінцевий результат для двох валідних операцій — два записи, чотири обладнання з різними інвентарними номерами та raw8. Допустимий контрольований409 із безпечним повтором після GET. Системний500 замість обробленого конфлікту не відповідає очікуванню. Незмінний дефект повторно не запускався після підтвердження цією спробою.

Посилання на докази:

- [Фактичний запит1](nsp-equipment-race-request-1.json), [запит2](nsp-equipment-race-request-2.json). ID належать вже прибраним даним; для нового відтворення створюються нові fixtures/ID.
- [Сира HTTP500 відповідь](nsp-equipment-race-http500-1.txt).
- [Перекриття запитів](nsp-equipment-race-retest-intervals.txt).
- [Повторний GET стану](nsp-equipment-race-retest-state.txt).
- [TestNG XML](nsp-equipment-race-retest-20261030-01-testng.xml), [результати та cleanup](nsp-equipment-race-retest-20261030-01-results.json).
- Повні redacted HTTP/Allure матеріали: `nsp-equipment-race-retest-20261030-01-evidence/`.

## Запуск, код та cleanup

Команда з кореня erp-auto-test:

```powershell
.\scripts\run_nsp_output_dev.ps1 -RunId nsp-equipment-race-retest-20261030-01 -Tests 'NonSeriesOutputApiTest#compatibleOutputs+conflictingOutputs+equipmentOutput'
```

Одноразова селекція `-Dtest` підтримувана, suite listeners не завантажує; результати опубліковано окремим явним імпортом. Масовий sweep, DB/SSH і зовнішній Google Sheets репортинг вимкнені. Усі прийняті відповіді відстежені для cleanup. Три `cleanupOutputs` завершилися PASS; виробництва й обладнання видалені, власні залишки прибрані, ресурси/локації архівовані з повторними GET; категорії видалені. Java, framework і suite XML не змінювалися, тому новий framework suite для цього ретесту не запускався.

Автотест: [NonSeriesOutputApiTest](../../../src/test/java/com/erp/tests/functional/non_series_production/NonSeriesOutputApiTest.java); fixture: [NonSeriesOutputFixture](../../../src/main/java/com/erp/fixtures/NonSeriesOutputFixture.java). Початкові результати29.10 залишені в [попередньому звіті](../2026-10-29/nsp-output-20261029-report.md).

## SUT ревізії

`git fetch origin` успішний для обох SUT. Checkout/ff не виконано через незбережені зміни; stash/reset/продуктових правок немає. Локальна develop в обох репозиторіях має0 комітів поза origin/develop.

- tk: гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, origin/develop і прочитаний контракт `4479b4cf30e918756dcdbf50a446480a90c116b3`,67 змінених/untracked шляхів.
- tk-ui: гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, origin/develop і прочитаний контракт `c710b23138b9261d7f809d8284252f5a0a15d5b1`,57 змінених/untracked шляхів.

Читання через `git show origin/develop:<path>`: EquipmentService#getOrCreateModelByName та EQUIPMENT productPayload форми. Локальний HEAD не є свіжим develop; свіжість саме прочитаного remote-контракту підтверджена fetch. SHA розгорнутого dev не встановлено; ретест є окремим доказом фактичної поведінки середовища. Знайдений у коді find→save може пояснювати гонку нової моделі, але без серверних логів це лише гіпотеза.

## TCM

- Production: [вимога та кейси](http://tcm.lab/features/193), [кейс006](http://tcm.lab/test-cases/2367), [новий прогін323](http://tcm.lab/test-runs/323). [Readback прогону](nsp-equipment-race-production-run.json), [уточнений кейс](nsp-equipment-race-production-case-after.json).
- Local: [вимога та кейси](http://localhost:18100/features/188), [новий прогін384](http://localhost:18100/test-runs/384). [Readback прогону](nsp-equipment-race-retest-20261030-01-local-tcm-run.json), [уточнений кейс](nsp-equipment-race-local-case-after.json).

Обидва імпорти: matched3/3, unmatched/outOfScope0; збережені статуси прочитані повторно й звірені з фактичними2PASS/1FAIL. Local MCP спрямований на8100, тому використано правильний AI API18100 та підтримуваний імпорт autotest API з окремим GET suite. Історичні прогони не змінені. Вимоги й AC залишені за погодженим контрактом.
