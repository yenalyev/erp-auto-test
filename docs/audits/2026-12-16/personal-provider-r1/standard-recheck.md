# Повторна перевірка зі стандартним pom.xml

Запит користувача 2026-12-16: усунути compile errors у
`EquipmentServiceRequestApiTest` і повторити перевірки без виключення класу.

Статус роботи: завершено. Компіляційний блокер знято без виключення класів.
Повторні ERP-перевірки виявили продуктовий дефект обробки конкурентного
ручного номера: **6 PASS / 1 FAIL / 0 SKIP** у suite «Особисте».
Попередній зелений прогін з тимчасовим POM збережено в історії.

## Стан коду

На початку повторної перевірки в робочому дереві вже наявні обидві
endpoint-константи, яких бракувало під час початкової компіляції:

- `SERVICE_EQUIPMENT_OVERVIEW`: GET `/api/v1/service-dashboards/{serviceId}/overview`.
- `SERVICE_EQUIPMENT_ASSETS`: GET `/api/v1/service-dashboards/{serviceId}/assets`.

Вони визначені у [ApiEndpointDefinition](../../../../src/main/java/com/erp/api/endpoints/ApiEndpointDefinition.java).
Dashboard-тест використовує ці константи через наявний static import.
Додаткових змін бізнес-assert чи обходів у тесті не потрібно.
Авторство вже наявних змін не приписується цьому повторному прогону.

Використовується лише кореневий `pom.xml`; `testExcludes` / `testIncludes`
і прапорці пропуску компіляції відсутні. Тимчасового POM немає.
Окремий build directory — `target/personal-provider-standard-build`.
Продуктовий код не змінюється.

## План і фактичне виконання

| Перевірка | Запуск | Фактичний результат |
|---|---|---|
| Повна компіляція main/test та framework | `mvn -o test -Denv=dev -Dsuite=framework` | 704 main / 524 test sources успішно; 193 PASS / 0 FAIL / 0 SKIP |
| Фіча «Особисте» на dev | `mvn -o surefire:test -Denv=dev -Dsuite=equipment-provider` | 6 PASS / 1 FAIL / 0 SKIP; configuration failures = 0 |
| Метод, що використовує обидві константи | `mvn -o surefire:test -Denv=dev -Dtest=EquipmentServiceRequestApiTest#markedEquipmentCountsInServiceDashboardAndLocationFilters` | 1 PASS / 0 FAIL / 0 SKIP; configuration failures = 0 |

Усі три запуски використовують стандартний POM і один новий build directory.
Спочатку скомпільовано весь main/test-код; далі Surefire використовував ці
незмінні класи. Вибір одного diagnostic методу не виключав Java-клас із
компіляції. Framework і ERP-перевірки запускалися в окремих JVM; обидва
ERP-прогони мали незалежні fixture, ID і cleanup.

- [Повний framework і підтвердження присутності class-файлу EquipmentServiceRequestApiTest](standard-framework-evidence.md).
- [Кожен результат «Особисте», response bodies, скріншоти й cleanup](personal-provider-standard-dev-r1-evidence.md).
- [Dashboard: overview counters і фільтри локацій](service-dashboard-standard-dev-r1-evidence.md).
- [Cleanup усіх власних локацій із GET](standard-cleanup-readback.md).

ERP: frontend `https://dev.cukerochka.sbs`, backend
`https://dev.cukerochka.sbs/server`; JDBC/SSH та suite sweep вимкнені,
fixture cleanup увімкнений. Результати TCM публікуються окремо після
перевірки TestNG, Allure та cleanup. Повний suite запитів до служби й
повна ERP-регресія не входять у цю перевірку помилки компіляції.

## Покриття AC після повтору

AC-01…04 — PASS: вибір кнопки й незалежність позицій, збереження та reload,
комплект і три складові, обов'язковість і невідомий enum, scope прав.
AC-05 — FAIL у `TC-EQU-PERSONAL-API-004`:

- Сумісна фаза: два успіхи, кожний GET прочитано, унікальні авто номери;
  HTTP overlap **485.9716 ms**.
- Конфліктна фаза: **201 + 500**, а не успіх + контрольоване 400/409;
  HTTP overlap **331.5553 ms**. Один успішний payload повернув одиницю
  `3964`, provider PERSONAL, номер `IP5fd343376b32-MANUAL`.
- Assert на HTTP 500 правильно завершив тест FAIL. Подальші asserts
  загальної кількості та відсутності дублів цієї фази не виконані через
  падіння; повний PASS атомарності конфліктної фази не заявляється.
- Усі успішні відповіді зареєстровано до assert; cleanup навіть після FAIL
  завершився успішно. Незмінні повтори для отримання зеленого результату
  не виконувалися. Попередній PASS означає, що проблема відтворюється
  залежно від конкурентного порядку виконання.

## Виявлений продуктовий дефект

Назва: конкурентне отримання майна з однаковим ручним інвентарним номером
повертає HTTP 500.

Кроки: ADMIN у власній локації одночасно через два прогріті клієнти і barrier
надсилає два реальні multipart POST `/api/v1/equipment/receipts`.
Обидва payload мають PERSONAL, різні моделі та один ручний inventoryNumber.

Expected: одне успішне отримання; інший запит отримує контрольоване 400/409
без часткового збереження.

Actual: один запит успішний, інший **500 `Something went wrong`**.
Вплив: конкурентний конфлікт показує внутрішню помилку замість зрозумілої
валідації/конфлікту; клієнт не отримує придатної причини відмови.

Причина конкретного серверного винятку не доведена без server log. Прочитаний
backend Forgejo SHA `3a7351663a3a5d83e8066a1ad18fc08bbe2e0176` показує
ризик: `EquipmentValidator` спочатку перевіряє `findByInventoryNumber`,
`equipment_inventory_number_uidx` забезпечує унікальність у БД, а загальний
`ExceptionHandlerConfig.handleException` повертає саме 500 з цим текстом
для неперехоплених винятків; спеціальний mapping конкурентних stock indexes
не є загальною обробкою всіх unique conflicts. Це гіпотеза механізму,
не підтверджений stack trace dev-сервера. Продуктовий код не змінювався.

## Cleanup та TCM

«Особисте»: **7/7 cleanup PASS**, усі **28** власних локацій GET active=false.
Dashboard: **1/1 cleanup PASS**, усі **6** власних локацій GET active=false.
Fixture також перевіряють видалення власних одиниць/отримань, архівацію
моделей/шаблону, деактивацію ресурсів та scoped actor. Загальний sweep вимкнено.

Нові прогони в обох TCM збережені й повторно прочитані; попередні прогони
не переписані. Фактичне ERP-середовище кожного прогону — dev.

- «Особисте»: [production №683](http://tcm.local/test-runs/683),
  [stage №355](http://localhost:18100/test-runs/355). **5 PASS / 1 FAIL кейсів**,
  що відповідає 6 PASS / 1 FAIL TestNG-виконань: API-002 має два PASS rows.
  [Production readback](personal-provider-standard-dev-r1-20261216-tcm-production-run.md),
  [stage readback](personal-provider-standard-dev-r1-20261216-tcm-stage-run.md).
- Dashboard TC-EQU-SREQ-API-012: [production №682](http://tcm.local/test-runs/682),
  [stage №354](http://localhost:18100/test-runs/354), по одному PASS.
  [Production readback](service-dashboard-standard-dev-r1-20261216-tcm-production-run.md),
  [stage readback](service-dashboard-standard-dev-r1-20261216-tcm-stage-run.md).

Бізнес-вимоги й очікуваний 400/409 не змінювалися під HTTP 500. Стабільні
REQ/AC/TC ID та автоматизація збережені. Компіляційна перевірка завершена;
стан продукту в суміжній конкурентній перевірці — виявлено дефект.
