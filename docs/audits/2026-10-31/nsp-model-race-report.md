# Одночасне створення обладнання однієї нової моделі — dev, 2026-10-31

Поточний scope: запит користувача про HTTP500 у двох одночасних POST несерійного виробництва. ERP dev: `https://dev.cukerochka.sbs/server`; ADMIN. Production ERP не входить до scope. Час Europe/Kyiv. Попередня історія 29–30.10 збережена окремо.

**Стан продукту:** описаний HTTP500 не відтворився. Фінальний прогін `nsp-model-race-dev-20261031-02`: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures0, усі4 cleanup PASS. Framework після останньої зміни Java: **145 PASS / 0 FAIL / 0 SKIP**; RegressionSuiteCompletenessTest PASS.

**Стан роботи агента: частково виконано.** Тестовий scope, докази, cleanup і local TCM завершені. Production TCM не оновлено через недоступний DNS `tcm.lab`; умова завершення — відновити доступ і застосувати збережений контракт/два фактичні прогони з readback. Це блокування синхронізації, не дефект ERP.

## Контракт і фактичне покриття

- REQ-NSP-OUTPUT / AC-06 → TC-NSP-OUT-API-006 → `NonSeriesOutputApiTest#compatibleOutputs`: **PASS**, 09:44:08,40620ms. Власні динамічні локації A/control з PRODUCE/EQUIPMENT, сировина20/9, нова модель (відсутність підтверджена GET), одна категорія. Два payload: EQUIPMENT, amount2, raw3/од., неперетинні serialNumbers. Прогріта авторизація, barrier, клієнтське перекриття підтверджене. Обидва HTTP200, без повтору. Кінцево2 виробництва,4 обладнання, одна модель, raw8, control9 без нових сутностей. Гілка сумісного409/retry не виконувалася, оскільки обидві операції одразу успішні. Доказ: [HTTP та GET](nsp-model-race-http-evidence.md).
- AC-06 → TC-NSP-OUT-API-005 → `conflictingOutputs`: **PASS**,09:45:08,23206ms. raw20 проти двох витрат14: HTTP200/400, один збережений запис, raw6, контроль незмінний. Інтервали `1040949324925800..1040949741135900` та `1040949324954800..1040949853245000`ns перекриваються. Доказ: [Allure матеріали фінального прогону](nsp-model-race-dev-20261031-02-evidence/).
- AC-03/05, суміжна регресія → TC-NSP-OUT-API-002 → `equipmentOutput`: **PASS**,09:45:45,17115ms. Звичайний POST2 обладнання → GET → DELETE, повернення6 сировини та ізоляція. Доказ: [TestNG](nsp-model-race-dev-20261031-02-testng.xml) і відповідні Allure кроки.
- AC-05 → TC-NSP-OUT-API-004 → `invalidOutputIsAtomic`: **PASS**,09:46:22,20837ms. Порожня назва NONE, відсутня категорія EQUIPMENT та перевитрата у всіх режимах: HTTP400 без запису/обладнання/списання. Доказ: ті самі TestNG/Allure матеріали.
- UI (AC-01 та UI-частини AC-02/03/04), STOCK/NONE lifecycle, ролі AC-07 і повна ERP-регресія поза scope цього дефекту: запит про API ADMIN і конкурентне створення EQUIPMENT. Наявність цих тестів у репозиторії не означає їх виконання цим запуском.

Ризик перегонів обов’язковий: спільна нова модель, генерація інвентарних номерів і спільний залишок. Клієнтське перекриття не доводить перекриття транзакцій БД. Початковий план був зафіксований до результату; статуси вище замінені фактичними. Повтор проведений через виправлення власної помилки тесту, не для маскування продуктового збою.

## Зміни тесту

Розширено наявний стабільний TC-NSP-OUT-API-006 без дубля. До старту GET перевіряє відсутність моделі й початковий stock; після — точні journal/equipment ID, serialNumbers, категорію, локацію, одну модель та equipmentCount4, незмінний контрольний журнал/обладнання.409 повторюється після GET без уже збережених серійних номерів цього payload. Фікстура відстежує кожну успішну відповідь до assert; cleanup завжди запускається.

Виправлено також старий helper cleanup довідника: параметр `modelName` замість `name`, очікуваний статус архівації204; після архівації GET підтверджує ARCHIVED і equipmentCount0. [Тест](../../../src/test/java/com/erp/tests/functional/non_series_production/NonSeriesOutputApiTest.java), [fixture](../../../src/main/java/com/erp/fixtures/NonSeriesOutputFixture.java).

Клас уже зареєстрований у підтримуваних `non-series-output`, `non-series-production`, `regression`. Одноразова селекція `-Dtest` не завантажує suite listeners; фактичні результати імпортуються окремо. Runner вимикає DB/SSH, масовий sweep і Google Sheets; використовує Playwright-сесію. Framework suite і RegressionSuiteCompletenessTest обов’язкові після зміни Java.

## SUT ревізії

Fetch origin успішний в обох репозиторіях; локальна develop має0 комітів поза origin/develop. Checkout/ff не виконано через незбережені зміни. Stash/reset/продуктових правок немає.

- tk: гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, прочитаний origin/develop `4fccad1ed02a4ab9163181d91217b8e590033e41`.
- tk-ui: гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, прочитаний origin/develop `4caf3780bebd6151f2cfcb2b36895e0c22cc8ab5`.

Контракт прочитано через git show origin/develop: NonSeriesProductionRequest, EquipmentService#getOrCreateModelByName, EquipmentModelRepository і productPayload форми NonSeriesProductionFormPage. Backend remote уже містить INSERT ON CONFLICT LOWER(name) DO NOTHING з повторним читанням моделі. Це свідчення коду; SHA розгорнутого dev невідомий. Фактичний прогін окремо встановлює поведінку середовища.

## Докази та історія прогонів

Фінальна підготовка: A6970, контроль6971, raw6887, категорія272; модель `nsp-output-38a71d7c-27f1-4f34-9f52-46a86d52c4b3` відсутня до POST. Відповіді200 у монотонних інтервалах `1040903558320900..1040904319959500` та `1040903558344700..1040904193838900`ns. GET: виробництва1371/1372, обладнання2790–2793, інвентарні номери `EQ-2026-1644`–`EQ-2026-1647`, точні серійні суфікси1–4, raw8, control9; одна модель1202 з equipmentCount4. За журналом списання становить рівно12, без змішаних рецептів чи втраченого результату.

- [Фінальні результати й cleanup](nsp-model-race-dev-20261031-02-results.json), [TestNG](nsp-model-race-dev-20261031-02-testng.xml), [HTTP payload/відповіді/GET](nsp-model-race-http-evidence.md), [повні redacted Allure матеріали](nsp-model-race-dev-20261031-02-evidence/).
- [Фінальний framework TestNG](nsp-model-race-framework-final-testng.xml):145PASS,0FAIL,0SKIP; configuration failures0. Метод `allRunnableErpTestsAreRegisteredInRegressionSuite` PASS.
- Початковий `nsp-model-race-dev-20261031-01`: [3PASS/1FAIL/0SKIP](nsp-model-race-dev-20261031-01-results.json), configuration failures0. FAIL006 — **помилка тесту**, helper використовував `name` і читав нерелевантну першу сторінку довідника; новий assert очікував1 модель і отримав0. При цьому POST були200/200, GET вже2 виробництва/4 обладнання/raw8. Після звірки SUT-фільтра виправлено на `modelName`; весь зачеплений scope повторено окремим прогоном. Початкова історія не переписана.
- Початкова спроба Maven до запуску тестів була заблокована sandbox-доступом до .m2; ERP-результатів не мала. Лог збережений у `target/nsp-model-race-dev-20261031-01/maven-initial-sandbox-blocked.log`. Далі виконано компіляцію з Java21. Фінальний код fixture/test окремо скомпільовано javac з уже отриманим classpath, після чого запущено підтримуваний `mvn -o surefire:test` із suite/метод-селекцією; одноразові XML не створювалися.

Повторюваний запуск поточного коду з кореня репозиторію (новий RunId зберігає історію):

```powershell
.\scripts\run_nsp_output_dev.ps1 -RunId nsp-model-race-dev-NEW -Tests 'NonSeriesOutputApiTest#compatibleOutputs+conflictingOutputs+equipmentOutput+invalidOutputIsAtomic'
```

## Cleanup

Фінальні4 `cleanupOutputs` PASS, без configuration failures: власні виробництва/обладнання видалені з повторними GET, залишки прибрані, ресурси й локації архівовані з GET, категорії видалені. Власні моделі архівовані204; GET підтверджує ARCHIVED та0 обладнання. Усі успішні конкурентні результати tracked до assert.

Перші4 cleanup формально PASS, але виявлений неправильний фільтр міг пропустити модель у довіднику. Три порожні моделі саме першого виконання1197/1199/1200 архівовані окремим [recovery](../../../scripts/NonSeriesOutputModelRecovery.java); точні UUID взято з Owned output location attachments цього прогону. Перед зміною count0, після — той самий ID, ARCHIVED/count0. Для четвертого marker моделей немає. [GET-доказ cleanup](nsp-model-race-initial-model-cleanup.md). Чужі моделі або дані не змінювалися; неприбраних артефактів цих виконань не залишилося.

## TCM

Local: [REQ/AC](http://localhost:18100/features/188), [TC006](http://localhost:18100/test-cases/2276), [початковий прогін397](http://localhost:18100/test-runs/397), [фінальний прогін399](http://localhost:18100/test-runs/399). Вимога/AC уточнені за погодженим очікуванням, case ID та automation ID збережені. [Readback контракту](nsp-model-race-local-verified.json), [початковий імпорт](nsp-model-race-dev-20261031-01-local-tcm-run.json), [фінальний імпорт](nsp-model-race-dev-20261031-02-local-tcm-run.json). Обидва імпорти matched4/4, unmatched/outOfScope0, статуси GET звірені з фактичними3PASS/1FAIL і4PASS. Початковий FAIL позначено TEST_ERROR; фінальний прогін окремий. [Фінальний окремий GET](nsp-model-race-local-final-readback.json) підтвердив незмінні збережені поля REQ/AC/TC, automation-зв’язки та executionStatus=PASS усіх чотирьох кейсів.

Production MCP повернув fetch failed; прямий доступ до того самого endpoint `http://tcm.lab` дав DNS getaddrinfo failed, системний Resolve-DnsName поза sandbox — timeout. Налаштування мережі не змінювалися. Через неможливість прочитати поточний об’єкт production REQ/AC/TC і результати **не оновлено**. Відомі історичні посилання: [REQ193](http://tcm.lab/features/193), [TC2367](http://tcm.lab/test-cases/2367); вони не є доказом поточного оновлення. Користувачу поставлене питання про VPN/endpoint. Для продовження збережені [початковий payload](nsp-model-race-dev-20261031-01-tcm-import.json), [фінальний payload](nsp-model-race-dev-20261031-02-tcm-import.json) і [скрипт read-before/update/readback](../../../scripts/sync_tcm_nsp_model_race.py); remoteRunId сталі, без дублів. Після відновлення доступу потрібно прочитати production контракт, синхронізувати його та імпортувати обидва прогони з повторним GET.

Local MCP спрямований на8100, тому використано явний AI API `http://localhost:18100`, project1, з local token. AI import повернув405, застосовано підтримуваний autotest API з перевіркою scope через GET suite і повторним AI GET результатів. Облікові токени не копіювалися в докази.
