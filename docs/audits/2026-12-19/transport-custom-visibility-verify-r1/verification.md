# Перевірка наявного виконання, 19.12.2026

Нових ERP-прогонів у цій перевірці не запускали. Статуси нижче звірено з первинними XML сьогоднішніх виконань; це не новий run.

- `transport-custom-dev-r2`: {'PASS': 9, 'FAIL': 13, 'SKIP': 0}; configuration failures=0. Джерело: [testng-results.xml](../../../../target/transport-custom-dev-r2/surefire-reports/testng-results.xml).
- `transport-custom-dev-r3`: {'PASS': 0, 'FAIL': 4, 'SKIP': 0}; configuration failures=0. Джерело: [testng-results.xml](../../../../target/transport-custom-dev-r3/surefire-reports/testng-results.xml).
- `transport-custom-framework-final`: {'PASS': 193, 'FAIL': 0, 'SKIP': 0}; configuration failures=0. Джерело: [testng-results.xml](../../../../target/transport-custom-framework-final/surefire-reports/testng-results.xml).

Останні результати 22 кейсів: **9 PASS / 13 FAIL / 0 SKIP**. Framework: 193 PASS; suite completeness PASS. Cleanup records наявні, errors порожні. Історичні GET-докази cleanup наведено у початковому звіті.

## Forgejo

Fetch обох Forgejo remotes успішний у цій перевірці. Checkout не змінено через локальні зміни.

- Backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git; branch codex/planerka; HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; fetched/read develop 95fb2fcbca2021196264ed01b66856eb5e4164b7.
- Frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git; branch codex/planerka; HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; fetched/read develop c0ee33e929ac0385cb48109cd6d6710a5dd30923. Logistics form/API не змінилися від попереднього прочитаного SHA 41d25c31f4c184c614a2d65963ed42423e9506d6 (git diff порожній).

Конфігурація ERP dev: https://dev.cukerochka.sbs/server. Deployed SHA цією перевіркою не встановлено.

[Контракт, AC→TC→метод→доказ, шість дефектів та межі перевірки](../transport-custom-visibility-r1/report.md).

## TCM

Повторну синхронізацію REQ-LOG-TR AC-04/19/20/24 та 20 visibility кейсів виконано на чинних production і stage endpoint; незмінні сторонні AC перевірено. [Production definitions](production-cases-readback.md), [stage definitions](stage-cases-readback.md). Нових кейсів чи прогонів не створено. Перший запуск у sandbox не мав мережевого доступу; запуск із дозволеним мережевим доступом завершив синхронізацію успішно.

Python verifier перевірено через py_compile; diff --check тестових активів успішний. Java-код цією перевіркою не змінювався, повторного framework/ERP запуску не було.

Повторне читання результатів: [production](production-execution-readback.md), [stage](stage-execution-readback.md). Звірено два існуючі прогони та останні статуси 22 автоматизованих кейсів у кожному TCM. Нові прогони не створювалися. Перший повільний readback перервано; DNS кешування у verifier усунуло затримку повторного вирішення локальної адреси.
