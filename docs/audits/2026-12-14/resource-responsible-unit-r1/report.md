# CPMA-1298 — перевірка відповідальної служби та суміжних функцій

ERP **dev**, 2026-12-14, Europe/Kyiv. Продукт: поле та перевірені бізнес-потоки працюють; знайдено суміжний дефект Excel. Робота агента **частково виконана**: перевірки й cleanup завершені, production TCM синхронізований; stage TCM недоступний.

## Фактичний результат

| Виконання | PASS | FAIL | SKIP | Configuration failures |
|---|---:|---:|---:|---:|
| Основний фінальний suite r2 | 15 | 1 | 0 | 0 |
| Суміжні назви накладних / каталог / картка | 8 | 0 | 0 | 0 |
| Реальне UI-завантаження Excel, окрема спроба | 1 | 0 | 0 | 0 |
| **ERP разом, фінальні виконання** | **24** | **1** | **0** | **0** |
| Framework final | 191 | 0 | 0 | 0 |

Власні нові перевірки служби: **13 invocation PASS**, це 11 стабільних TC (негативний TC виконується для трьох значень). TCM має 11 PASS-кейсів фічі; це не підміна 13 TestNG виконань. RegressionSuiteCompletenessTest — PASS.

Історичний r1: 12 PASS / 2 FAIL / 0 SKIP. Один FAIL — власна помилка arrange UI (не заповнений обов'язковий Постачальник), виправлено підготовку даних, повторний сценарій PASS. Інший FAIL — дефект Excel, повторився у r2. Історію збережено окремими прогонами.

## Що змінилося та що перевірено

Джерела та точні SHA — [source-manifest.md](source-manifest.md). Зміни у свіжому Forgejo develop зачіпають три поверхні: довідник/форму ресурсу, порівняння та погодження заявок на зміну, Excel-експорт ресурсів. Для інших функцій окремого нового відображення служби у цій зміні не знайдено.

Перевірено:

- Створення з default NONE та явно SZU, повторний GET, autocomplete; API DTO і JSON schema підтримують поле.
- ADMIN реально обирає СЗУ, зберігає, відкриває повторно й перезавантажує форму, очищає до «Без служби». Скріншоти та API readback підтверджують обидва стани.
- Повний PUT, PUT без поля/із null, PATCH notes, архівація/відновлення; інші поля й контрольний ресурс незмінні.
- Невалідні unknown/szu/порожній рядок → 400 без мутації. Власний scoped reader читає дозволений ресурс, але PUT заборонено; anonymous теж не редагує.
- Фільтри SZU/NONE/усі, пошук, count, page/size, обидва global/restricted query, порожня контрольна локація, відсутність витоку hidden; UI-фільтр зберігається після reload.
- Два одночасні PUT через barrier: прогріта авторизація, клієнтські інтервали перекриваються; фінальний service/notes — цілий payload одного запиту, сусід і решта полів незмінні.
- Заявка на зміну служби: base/proposed/diff, погодження та applied snapshot, повторне погодження 409, відмова від зміни NONE не скидає SZU.
- Excel: одинадцята колонка, точні старі позиції, СЗУ/порожня клітинка, ID/name/status власних рядків, анонімна заборона, справжній UI download. Окремо перевірено унікальність всіх ID — виявлений FAIL.
- Наскрізна регресія: отримати 30 одиниць сировини, змінити службу у сировини та першого output; stock, рецепт, ціни й контрольна локація незмінні. План 6/6 потребує 3 одиниці сировини; 3 виготовлення дають залишки **27/6/9**. Видалення виготовлення повертає точний початковий stock; SZU збережено, другий output лишається NONE. План та пов'язані об'єкти прибрано.
- Наявні 8 API/UI тестів назв накладних: пошук, регістр, ізоляція, пагінація, tooltip, підсвічування, підписи, картка та reload — PASS.

## AC → TC → автотест → результат / доказ

Контракт: [REQ-RES-SERVICE](../../../../docs/REQ-RES-SERVICE.md). Перелік NONE/SZU прийнято як **припущення з реалізації**; користувач не підтвердив його окремо, натомість розширив scope на суміжні функції.

| AC | TC / метод | Фактичний результат | Доказ |
|---|---|---|---|
| AC-01 | [API-001](http://tcm.local/test-cases/2765), createDefaultAndExplicitService | PASS | r2 TestNG, API readback; null/default POST, явно SZU та autocomplete. POST з фізично пропущеним JSON ключем окремо не запускався. |
| AC-02 | [UI-001](http://tcm.local/test-cases/2773), adminEditsAndClearsServiceWithReload; API-002 | PASS | r2 PNG до save/після reload, повторні GET |
| AC-03 | [API-003](http://tcm.local/test-cases/2767), invalidServiceCannotMutateResource ×3; [API-004](http://tcm.local/test-cases/2768), readerAndAnonymousCannotEditService | PASS | 400/401/403, повторні GET без змін, scoped reader GET 200 |
| AC-04 | [API-005](http://tcm.local/test-cases/2769), serviceFilterPreservesVisibilityAndPagination; [UI-002](http://tcm.local/test-cases/2774), dictionaryFilterAndReloadPreserveServiceAndVisibility | PASS | точні ID/count, PNG, reload, контрольна локація |
| AC-05 | [API-002](http://tcm.local/test-cases/2766), updatePreservesMetadataAndLegacyFlows; [API-006](http://tcm.local/test-cases/2770), concurrentEditsPersistWholePayload; API-001 | PASS | persisted snapshots; інтервали nanoTime та валідний фінальний payload |
| AC-06 | [API-007](http://tcm.local/test-cases/2771), excelContainsServiceWithoutShiftingLegacyColumns; TC-RES-XLS-ID-API-001/002/003 та UI-001 | **Поле/метадані PASS; цілісність експорту FAIL** | 11 заголовків, власні значення; повторені глобальні ID у r1/r2 XLSX; окремий UI download PASS |
| AC-07 | [API-008](http://tcm.local/test-cases/2772), changeRequestSnapshotsApplyAndRejectService | PASS | base/proposed/applied, changedFields, GET, reject/replay |
| AC-08 | [API-009](http://tcm.local/test-cases/2775), serviceChangePreservesStockRecipePlanAndProduction; TC-RES-INAMES-API-001/002/003, UI-001…005 | PASS у виконаному scope; дефект експорту враховано в AC-06 | stock 27/6/9 та rollback, рецепт/ціни/control, окремі 8 PASS |

Код: [API](../../../../src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/ResourceResponsibleUnitUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/ResourceResponsibleUnitFixture.java), [domain suite](../../../../src/test/resources/suites/resource-responsible-unit.xml).

## Знайдений дефект

**Нестабільний Excel ресурсів містить дублікати ідентифікаторів.**

Відтворення: ADMIN → Експорт даних → Ресурси (Довідник) → Експорт в Excel; той самий серверний запит `GET /api/v1/export-analytics/export-resource` без query/body. Перевірити ID всіх рядків завантаженої книги.

Expected: один ресурс представлено одним рядком, його ID унікальний, додана служба не змінює цілісності експорту.

Actual: у файлі TC-RES-XLS-ID-API-002 r2 **17 400 рядків / 16 929 унікальних ID**, **471 повторений ID**. Наприклад, ID **6346** у рядках **3822** та **5760**. Той самий шаблон повторів є у r1. Одна r1-книга та пізніша UI-книга перевірку унікальності пройшли: дефект нестабільний, одиничний PASS його не спростовує.

Вплив: дублювання довідникових записів і спотворення подальшої обробки Excel. Повнота каталогу та конкретні пропущені ID не звірялися з окремим консистентним snapshot, тому пропуски не оголошуються доведеними.

Докази: [аналіз XLSX](export-duplicate-analysis.md), оригінальні книги та прив'язка до тестів — у [r2 evidence](res-service-dev-20261214-r2-evidence.md). Assert унікальності збережений і дає FAIL. Виправлення SUT не виконувалось. На момент початкового прогону причина залишалася непідтвердженою.

**Подальша діагностика встановила причину:** [окремий звіт](../resource-excel-duplicates-root-cause-r1/report.md). Перехід custom Seq Scan → generic Index Scan на порції 9 при OFFSET-пагінації без ORDER BY відтворив ті самі 471 дублікат та 471 пропущений ID. Стара проєкція без відповідальної служби дає ідентичний результат; ORDER BY id усуває повтори й пропуски на одному snapshot. Це давній дефект експорту, а не помилка нового поля.

## Cleanup, межі та стан роботи

Всі configuration methods завершилися PASS. Власні ресурси та локації архівовані з повторним GET `active=false`; region видалено з GET 404. Scoped reader деактивовано, binding відновлено. Заявки завершені apply/reject; їхня історія збережена, тестові ресурси архівовані. Власні виготовлення та отримання скасовано, план видалено, карти архівовані, точний rollback stock перевірений. У nested multi-output cleanup failures=[]; r2 містить 19 явних cleanup/readback attachments. Суміжний invoice suite — 16, export UI — 2.

Повна ERP-регресія та всі можливі ролі/облікові категорії не запускались. Не перевіряли окремо інвентаризаційний lifecycle, заявки на ресурси/замовлення, повний логістичний lifecycle, розбір, усі експорти чи зовнішні інтеграції. Міграцію V263 прочитано, але не виконано на окремій pre-migration БД. Lost-update policy/optimistic locking не погоджені; concurrency доводить атомарність поля та payload, не пріоритет переможця й не перекриття транзакцій БД.

## TCM

Production `http://tcm.local`, project 1: [вимога та 8 AC](http://tcm.local/features/222/detail), 11 кейсів [2765](http://tcm.local/test-cases/2765)–[2775](http://tcm.local/test-cases/2775), усі фактично PASS. Збережені поля та зв'язки перевірені повторним читанням; наявний контракт експорту оновлено без зміни його AC унікальності/ID.

- Фінальний прогін служби: [582](http://tcm.local/test-runs/582), 11 PASS-кейсів / 13 TestNG invocation.
- Суміжний експорт API: [583](http://tcm.local/test-runs/583), 2 PASS / 1 FAIL.
- Назви накладних: [584](http://tcm.local/test-runs/584), 8 PASS.
- UI-завантаження Excel: [585](http://tcm.local/test-runs/585), 1 PASS.
- Історичний r1: [580](http://tcm.local/test-runs/580), [581](http://tcm.local/test-runs/581).

Stage `http://localhost:18100`, project 1: **заблоковано**, ConnectionRefusedError / WinError 10061, включно з повторною перевіркою з мережевим доступом. REQ/AC/TC, оновлення експорту й прогони там не синхронізовані. [Причина та умова продовження](tcm-stage-blocked.md): відновити stage endpoint і повторити підготовлені sync/import команди. Старі MCP endpoints 8100/tcm.lab не використовувались.

Фінальні артефакти: [r2 TestNG](res-service-dev-20261214-r2-testng-results.xml), [r2 докази/PNG/XLSX/cleanup](res-service-dev-20261214-r2-evidence.md), [назви накладних](res-service-dev-20261214-invoice-evidence.md), [реальний UI export](res-service-dev-20261214-export-ui-evidence.md), [framework](framework-final.md), [TCM final readback](tcm-production-final-verification.md).
