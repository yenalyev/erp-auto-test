# Обладнання — поле «Кількість»

26 листопада 2026, Europe/Kyiv. ERP dev. Фронтенд `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Прогін під ADMIN із власними локаціями, зовнішнім постачальником і категорією.

**Фінальний прогін `eqqty-20261126-r2`: 8 PASS, 1 FAIL, 0 SKIP.** Усі конфігураційні методи пройшли. Виявлено один дефект UI. [TestNG](eqqty-20261126-r2/testng-results.xml) · [Результати, докази та cleanup](eqqty-20261126-r2/verification.json)

## AC-04 — початковий стан і підказка

- **PASS** — `TC-EQU-QTY-UI-001` → `defaultsToOneAndIsDisabledBesideSerialNumber`. Числове поле «Кількість» розташоване поряд із серійним номером, заблоковане і містить `1`. [Початковий стан](eqqty-20261126-r2/TC-EQU-QTY-UI-001-1.png)
- **FAIL** — `TC-EQU-QTY-UI-002` → `showsAvailabilityTooltipFromInfoIcon`. Точний текст тултіпа про режим без серійного номера відображається при наведенні на поле. Інфозначок відсутній. [Тултіп при наведенні на поле](eqqty-20261126-r2/TC-EQU-QTY-UI-002-1.png)

## AC-05 — доступність і мінімум 1

- **PASS** — `TC-EQU-QTY-UI-003` → `enablesCountWithoutSerialAndEnforcesMinimum`. Чекбокс відкриває поле для редагування. Під час спроби відправлення з `0` або `-1` спрацьовує валідація браузера і POST не відбувається. Після виходу з поля значення повертається до `1`. Зняття чекбокса блокує кількість і повертає значення `1`. [Значення 0](eqqty-20261126-r2/TC-EQU-QTY-UI-003-1.png) · [Значення −1](eqqty-20261126-r2/TC-EQU-QTY-UI-003-2.png)
- **PASS ×3** — `TC-EQU-QTY-API-002` → `rejectsInvalidCountWithoutCreatingEquipment`. API повертає HTTP 400 із помилкою `count` для `0`, `-1` і `2` із серійним номером. Валідна сусідня позиція в тому ж запиті не створюється. Повторні GET підтверджують відсутність нових одиниць і отримань. [TestNG](eqqty-20261126-r2/testng-results.xml)

## AC-06 — створення та інвентарні номери

- **PASS** — `TC-EQU-QTY-API-001` → `createsExactlyTheRequestedUnits`. Один рядок multipart із `count=3` створив одне отримання з трьома одиницями. Повторні GET підтвердили спільні назву, категорію, опис і локацію, відсутність серійних номерів та різні інвентарні номери. [TestNG](eqqty-20261126-r2/testng-results.xml)
- **PASS** — `TC-EQU-QTY-UI-004` → `savesQuantityAndSerialCardsInTheSameReceipt`. При `3` поле номера блокується, тултіп пояснює генерацію. Після збереження двох позицій одне отримання містить три аналогічні одиниці з автоматичними номерами і одну серійну одиницю з ручним номером. Це також покриває суміжну регресію кількох позицій в одному отриманні. [Тултіп](eqqty-20261126-r2/TC-EQU-QTY-UI-004-1.png) · [Дві позиції](eqqty-20261126-r2/TC-EQU-QTY-UI-004-2.png)
- **PASS** — `TC-EQU-QTY-API-003` → `generatesDistinctNumbersAcrossConcurrentBatches`. На спільній локації два POST з `count=2` дали два окремі отримання і чотири різні номери. Інтервали HTTP-викликів перекрилися приблизно на 489 мс. Виміряно час на клієнті. [Часові інтервали](eqqty-20261126-r2/TC-EQU-QTY-API-003-1.txt) · [TestNG](eqqty-20261126-r2/testng-results.xml)

## Дефект — біля поля «Кількість» відсутній інфозначок

1. Відкрити «Обладнання» → «Нове обладнання» на dev.
2. Залишити чекбокс «Без серійного номера» знятим.
3. Перевірити підпис поля «Кількість» і навести курсор на саме поле.

**Очікувано.** Біля поля є інфозначок. Наведення на нього показує «Доступно при внесенні без серійного номера».

**Фактично.** Інфозначка немає. Той самий текст відображається при наведенні на заблоковане поле. Користувач не бачить окремої підказки про те, як увімкнути редагування. [Скриншот](eqqty-20261126-r2/TC-EQU-QTY-UI-002-1.png)

## Framework і cleanup

`framework` завершився з **160 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest` підтвердив реєстрацію в `regression.xml`. Перший запуск framework зупинено після помилки loopback. Повторний запуск із доступом до локальних HTTP-серверів пройшов. [Framework TestNG](framework-testng-results.xml)

Початковий ERP-прогін мав 7 PASS і 2 FAIL. Тест мінімуму спочатку вимагав блокування кнопки збереження. Після виправлення перевірки підтверджено, що браузер блокує відправлення через валідацію поля. [Початковий TestNG](eqqty-20261126-r1/testng-results.xml)

В обох прогонах cleanup видалив власні отримання і 11 одиниць за прогін. GET за ID повернули 404, власні моделі архівовано з `equipmentCount=0`, категорії видалено, усі вісім локацій кожного прогону прочитані з `active=false`. [Cleanup початкового прогону](eqqty-20261126-r1/verification.json) · [Cleanup фінального прогону](eqqty-20261126-r2/verification.json)

## Ревізії ERP

- Бекенд `tk`. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Fetch успішний. Отримано і прочитано `forgejo/develop` на `a1ab0e774a4c4a090f912806429356e1245384de`. Локальний `develop` відстає на 243 коміти. Через локальні зміни контракт прочитано через Git із remote ref. [Forgejo бекенду](https://forgejo.faita.army/CandyShop/candyshop-backend.git)
- Фронтенд `tk-ui`. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Fetch успішний. Отримано і прочитано `forgejo/develop` на `b174579ba2e4d60681a1e2eec6f042f2eda99c7b`. Локальний `develop` відстає на 339 комітів. Через локальні зміни DOM і payload прочитано через Git із remote ref. [Forgejo фронтенду](https://forgejo.faita.army/CandyShop/candyshop-frontend.git)

## TCM

До чинної `REQ-EQU-002` додано AC-04–06 та сім кейсів із посиланнями на автотести. Початковий та фінальний прогони мають окремі ідентифікатори. Три параметризовані перевірки API згруповано в один кейс TCM, тому фінальний підсумок TCM — 6 PASS, 1 FAIL. [Production — вимога й кейси](http://tcm.local/features/96) · [Stage — вимога й кейси](http://localhost:18100/features/96)

- Production. [Початковий прогін 395](http://tcm.local/test-runs/395) · [Фінальний прогін 396](http://tcm.local/test-runs/396) · [Перевірені записи](tcm-prod-records.json) · [Перевірені результати](eqqty-20261126-r2/tcm-prod-run.json)
- Stage. [Початковий прогін 491](http://localhost:18100/test-runs/491) · [Фінальний прогін 492](http://localhost:18100/test-runs/492) · [Перевірені записи](tcm-stage-records.json) · [Перевірені результати](eqqty-20261126-r2/eqqty-20261126-r2-tcm-stage-run.json)
