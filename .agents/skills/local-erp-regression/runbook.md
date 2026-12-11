# Запуск і діагностика

Використовуй PowerShell 7, Python і Docker Desktop. Прочитай `docs/LOCAL_PARALLEL_PILOT.md` з checkout, з якого запускаєш runner. Повну регресію задає режим `regression`. Docker-стеки готує runner, тож Testcontainers для цієї процедури не потрібен.

## Завантаження свіжих версій AUT

Перед запуском і повтором виконай `git fetch` з Forgejo для обох репозиторіїв. Перевір URL remote `forgejo` у `../tk` і `../tk-ui`. Команди нижче завантажують `develop` і фіксують SHA. Виконай їх із каталогу `erp-auto-test`.

```powershell
git -C ../tk fetch forgejo refs/heads/develop
if ($LASTEXITCODE -ne 0) { throw 'Could not fetch backend develop from Forgejo.' }
$backendCommit = git -C ../tk rev-parse --verify FETCH_HEAD
if ($LASTEXITCODE -ne 0) { throw 'Could not resolve fetched backend revision.' }

git -C ../tk-ui fetch forgejo refs/heads/develop
if ($LASTEXITCODE -ne 0) { throw 'Could not fetch frontend develop from Forgejo.' }
$frontendCommit = git -C ../tk-ui rev-parse --verify FETCH_HEAD
if ($LASTEXITCODE -ne 0) { throw 'Could not resolve fetched frontend revision.' }
```

Якщо ім’я remote відрізняється, використовуй налаштований Forgejo remote або URL репозиторію. Готуй образи з точних SHA в окремому checkout, щоб зберегти локальні зміни. Використовуй наявний образ лише після звірки його ревізії із завантаженим SHA. Якщо ревізія змінилася, підготуй актуальний образ і онови маніфест. Для використання збережених стеків пара AUT і дамп мають збігатися з їхніми маніфестами. Якщо пара змінилася, підготуй окремі стеки з сумісного дампа dev, а попередні стеки залиш доступними.

## Маніфест та образ

Звір `aut.backend`, `aut.frontend`, `images`, `framework`, `schemaVersion` і `seedSha256`. Після успішного завантаження обох гілок можна скопіювати попередній маніфест для повтору, якщо SHA бекенду й фронтенду, дамп та їхні образи збігаються. Запис фреймворку онови для нового прогону.

З каталогу обраного checkout задай `$manifest` і `$dump` та виконай команди нижче.

```powershell
Get-FileHash -LiteralPath $dump -Algorithm SHA256
pwsh -NoProfile -File scripts/prepare-local-parallel-framework.ps1 -ManifestPath $manifest
python scripts/run_local_parallel.py --framework-fingerprint
```

Для нового AUT використовуй `scripts/prepare-local-parallel.ps1` з явними `-SnapshotDirectory`, `-BackendImage` і `-OutputDirectory`. Звір знімок, образи й схему перед використанням типового маніфесту. Якщо runner використовує копію джерел, звір SHA-256 у його контейнері. Відбиток залежить від байтів файлів, включно з кінцями рядків.

## Локальний TCM

Консоль зазвичай доступна на `http://localhost:18100/autotest`. Compose overlay знаходиться в `scripts/local-parallel/compose.tcm-local.yml`. Підстав `ERP_LOCAL_PARALLEL_SOURCE`, `ERP_LOCAL_PARALLEL_INPUTS`, `ERP_LOCAL_PARALLEL_DUMP` і `ERP_LOCAL_PARALLEL_REALM`. Звір змонтовані шляхи чинного контейнера. Конфігурацію оновлюй, коли локальний runner вільний.

Для запуску з консолі вибери проєкт і режим регресії. Для програмного запуску використовуй локальний `POST /api/v1/runs` із заголовком `X-Runner-Api-Token` із налаштованого середовища. Передай `env=local`, `suite=local-parallel-regression`, `workerCount=5`, `projectId` і `testPlanId` чинного плану **AUTO TP CONSOLE**. Для повторного використання додай `reuseRunId` із перевіреного реєстру. Прямий API-запит створює запис у runner та дозволяє імпорт у TCM. Запис для стеження в консолі TCM створюється запуском із консолі. Токени й паролі залишай у конфігурації середовища.

Читай `GET /api/v1/runs/{runId}` та артефакти. Типовий шлях у контейнері runner — `/var/runner/logs/{runId}`. Після завершення перевір імпорт і відкрий Test Run у локальному TCM за його номером.

## Dry-run фікстур для чотирьох воркерів

Виконуй перед основним запуском і повтором. Використовуй заплановані ревізії бекенду й фронтенду, код фікстур, профіль `local-parallel` і незалежні копії запланованих даних. Для повтору на збережених воркерах перевіряй копії їхніх даних, оскільки `setup` і `teardown` можуть змінювати БД. Для основного прогону використовуй його власні стеки.

1. У тимчасовій копії фреймворку додай у `src/test/java` TestNG listener, що реалізує `org.testng.IHookable`. Залиши метод `run(IHookCallBack callback, ITestResult result)` порожнім і зареєструй listener у `<listeners>` файлу `regression.xml`. Так TestNG виконає конфігураційні методи з оригінального набору й обійде тіла `@Test`. Звір на одному класі, що `@Before*` і `@After*` фактично відпрацьовують. Прапорець `-Dtestng.mode.dryrun=true` вимикає виконання фікстур.
2. Збери тимчасовий образ фреймворку через `scripts/prepare-local-parallel-framework.ps1 -ManifestPath $manifest -TestImage $preflightImage`, де `$manifest` вказує на окрему копію маніфесту, а `$preflightImage` задає окремий тег Docker. Запусти через CLI з `--suite regression --workers 4 --dynamic-dispatch`, окремим UUID і каталогом артефактів. Використовуй `maven.log` і записи `is-config="true"` у `testng-results.xml` як результати перевірки фікстур. Якщо потрібна фікстура викликається всередині `@Test`, перевір її окремою цільовою пробою. Збережи звіти dry-run локально.
3. Для кожного відтворюваного збою підтвердь, що саме зміна в ERP ламає передумову тесту. Збережи імена залежних методів або класів, повідомлення першої помилки, доказ зміни контракту та шлях до звіту. Перед рішенням про вилучення перевір окремо тимчасові збої інфраструктури, вимкнені інтеграції та очищення, яке потребує даних із тіла тесту. Якщо зміна ERP блокує спільну фікстуру всього набору, зупинися до основного запуску й повідом причину.
4. Якщо є підтверджені блокування, у чистій тимчасовій копії фреймворку без hook відфільтруй `src/test/resources/suites/regression.xml` на рівні відповідних методів або класів. Збережи решту тестів і порядок залежностей TestNG, включно зі спільними фікстурами та методами, від яких залежать тести. Перед запуском перевір склад пакетів через `plan_regression` у `scripts/run_local_parallel.py` з `worker_count=4` і `dynamic=True`. Збери образ з окремим тегом і маніфестом з тими самими AUT і даними. Після старту звір `regression-plan.json` із перевіреним складом. Якщо всі фікстури готові, використай оригінальний фреймворк і набір.
5. Запусти основний прогін за командою нижче, підставивши `--workers 4 --dynamic-dispatch` замість `--workers 5`. Для звіту й імпорту використовуй артефакти основного запуску.

## Прямий запуск без TCM

З checkout, який збігається з маніфестом, підстав шляхи до `$manifest`, `$dump` і `$realm`. Шаблон Keycloak має відповідати локальному ERP.

```powershell
$runId = [guid]::NewGuid().ToString()
$output = "target/local-parallel/$runId"
python scripts/run_local_parallel.py --suite regression --workers 5 `
  --run-id $runId --manifest $manifest --dump $dump --realm $realm `
  --output $output --keep-workers-on-cancel
```

Прапорець `--keep-workers-on-cancel` зберігає ресурси після штатного скасування. Нові одноразові стеки видаляються в кінці звичайного прогону. Запозичені стеки зупиняються зі збереженням даних. Для повтору на збережених CLI-стеках додай `--reuse-workers-from $sourceRunId` і використай той самий батьківський каталог артефактів, у якому лежать реєстр і маніфести попередніх прогонів.

У каталозі прогону шукай `regression-plan.json`, `progress.json`, фінальний `summary.json`, логи кожного воркера й об’єднані Allure-результати в `target/allure-results`.

## Типові збої

- **Нестача RAM або Docker HTTP 500.** Перевір Docker, виконання простої команди в WSL, останнє оновлення прогресу та стан процесів. Використовуй обмеження JVM, які задає runner. У попередньому прогоні на цьому ПК Docker мав ліміт 18 ГіБ RAM і 6 ГіБ swap. Оціни фактичні ресурси хоста. Перед перезапуском Docker з’ясуй вплив на інші контейнери. Перед повторною подачею запиту перевір, чи runner уже видав UUID.
- **Keycloak падає на setup.** Перевір готовність realm, issuer, callback та авторизацію конкретного воркера. Використовуй фреймворк зі штатним повтором OAuth після тимчасового тайм-ауту та обробкою `VERIFY_PROFILE` після зміни пароля. Якщо повтор вичерпано, збережи журнали Keycloak, бекенду й тестів та зафіксуй первинний збій.
- **HTTP 401 і багато SKIP.** Знайди першу помилку підготовки користувача та зістав її з залежними пропусками. Окремо порахуй очікувані пропуски вимкнених інтеграцій і помилки очищення. Кількість збоїв конфігурації звіряй з остаточним звітом TestNG.
