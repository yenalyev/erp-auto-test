# Локальний паралельний ERP-прогін

Пілот запускає API- та UI-набори на ізольованих стеках ERP. Кожен стек отримує власні PostgreSQL, Keycloak, сховище вкладень і Docker-мережу. Усі воркери використовують однакові незмінні образи backend, frontend і тестового фреймворку. Runner зупиняє підготовку, якщо фактична збірка відрізняється від зафіксованої.

## Підготовка

З каталогу `erp-auto-test` із PowerShell 7, Python 3.11+ і запущеним Docker Desktop:

```powershell
pwsh -NoProfile -File scripts/prepare-local-parallel.ps1
```

Скрипт збирає образ тестів з кешем Maven для офлайн-запуску, пакує локальний Forgejo frontend і записує `target/local-parallel-inputs/manifest.json`. Маніфест містить повні Git SHA обох частин AUT, Docker image ID, frontend build ID, версію схеми та SHA-256 дампа. Вихідні дані беруться з `../tk/build/local-runtime/dev-refresh-20261123`, а шаблон Keycloak із сусіднього `tk-realm.json`.

Файл Compose приймає локальні шляхи через `ERP_LOCAL_PARALLEL_INPUTS` (каталог із `manifest.json`), `ERP_LOCAL_PARALLEL_DUMP`, `ERP_LOCAL_PARALLEL_REALM` і `ERP_LOCAL_PARALLEL_SOURCE`. Вкажіть підтверджений дамп dev, локальний шаблон Keycloak і каталог фреймворку з тієї самої ревізії, з якої зібрано образ тестів.

Після змін у тестах оновіть образ фреймворку в чинному маніфесті окремою командою.

```powershell
pwsh -NoProfile -File scripts/prepare-local-parallel-framework.ps1
```

Команда збирає поточну локальну робочу копію, включно з незакоміченими змінами. Маніфест і звіт зберігають Git SHA, SHA-256 вхідних файлів і Docker image ID. Перед стартом runner звіряє поточний код з образом. Якщо код змінився, повторіть підготовку фреймворку.

## Запуск із TCM

Додайте overlay `../erp-auto-test/scripts/local-parallel/compose.tcm-local.yml` після `docker-compose.local.yml` до команди локального TCM. Overlay збирає TCM і runner з окремими тегами `parallel-pilot`. Приклад із каталогу `tcm`:

```powershell
docker compose --env-file .env --env-file .env.runner-local -p tcm-local -f docker-compose.yml -f docker-compose.local.yml -f ../erp-test-runner/docker-compose.vpn.yml -f ../erp-auto-test/scripts/local-parallel/compose.tcm-local.yml --profile with-runner up -d --build tcm test-runner
```

Відкрийте [локальну консоль автотестів TCM](http://localhost:18100/autotest), виберіть проєкт і кількість воркерів від одного до п’яти. За замовчуванням два воркери виконують базові набори API й UI одночасно. Один воркер виконує їх послідовно. Три використовують один API-воркер без Chromium і два змішані API/UI. Чотири використовують два API і два змішані, п’ять — два API і три змішані. Ці режими призначені для локального смоуку й перевірки ресурсів. Усі тестові процеси стартують після перевірки готовності стеків.

TCM показує фазу підготовки, профілі воркерів, прогрес, результати, навантаження та версію AUT. Орієнтовний час завершення з'являється за наявності історії успішних аналогічних прогонів. Після завершення результати й Allure доступні з одного запису прогону. Покрокові артефакти зберігаються в окремих каталогах воркерів у локальному томі логів runner.

## Повна локальна регресія

У консолі TCM виберіть **Повна регресія · 5 воркерів**. Runner розподіляє блоки `regression.xml` за історичними тривалостями, коли вони доступні. Усі п’ять воркерів виконують API й UI. Chromium потрібен і частині API-тестів, які створюють користувачів та завершують перший вхід через Keycloak.

Під час скасування runner зупиняє процеси тестів і контейнери воркерів. PostgreSQL, Keycloak, ERP, сховище файлів і мережа лишаються доступними для повторного запуску. Ідентифікатор прогону й перелік збережених стеків записуються в `retained-workers.json` поруч із маніфестом.

Для повторного запуску введіть UUID попереднього прогону у поле повторного використання воркерів. API runner приймає цей ідентифікатор у `reuseRunId` разом із `env=local`, `suite=local-parallel-regression` та `workerCount=5`. Runner перевіряє збережені стеки за маніфестом і готує відсутні воркери з того самого дампа. Збережена база містить зміни попередніх тестів. Нові логи й результати записуються в окремий каталог.

## Перевірка без TCM

Команда запускає той самий пілот і зберігає артефакти у поточній робочій копії:

```powershell
$snapshot = '../tk/build/local-runtime/dev-refresh-20261123'
$runId = [guid]::NewGuid().ToString()
python scripts/run_local_parallel.py --run-id $runId --workers 2 --manifest target/local-parallel-inputs/manifest.json --dump "$snapshot/dev.dump" --realm "$snapshot/../tk-realm.json" --output "target/local-parallel/$runId"
```

У каталозі прогону є `progress.json`, підсумковий `summary.json`, окремі логи й результати Surefire кожного воркера та об'єднані Allure-дані в `target/allure-results`.
