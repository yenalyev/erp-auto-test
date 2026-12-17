# Інвентаризація — розгорнуті коментарі: dev

22.10.2026, 13:00:36–13:01:14 Europe/Kyiv: **6 PASS, 0 FAIL, 0 SKIPPED**. Maven exit code 0. Помилок підготовки, перевірки незмінності історії та cleanup: 0.

Перевірено Chrome на `https://dev.cukerochka.sbs`, suite `inventory-expanded-comments`, без JDBC/SSH. Власна локація `inv-comments-e0380a94-*`, п’ять процесів. Після запуску сесію закрито, власну локацію архівовано. Наявні ресурси й залишки не змінювалися.

- TC-INV-COMMENTS-UI-001 — три коментарі завершеного процесу видимі без hover; автори відповідають API.
- TC-INV-COMMENTS-UI-002 — причину запиту та відхилення видно; дані проведення відсутні.
- TC-INV-COMMENTS-UI-003 — причина запиту й погодження при ручному закритті видимі; проведення відсутнє.
- TC-INV-COMMENTS-UI-004 — необов’язкові коментарі порожні без null/undefined і чужого тексту.
- TC-INV-COMMENTS-UI-005 — повні українські багаторядкові коментарі у трьох клітинках, без обрізання або tooltip.
- TC-INV-COMMENTS-UI-006 — фільтр без збігів, очищення й reload відновлюють точні процеси та їхні коментарі.

Усі шість — PASS. Після кожного тесту API-історія власних процесів порівнювалася з початковим станом. Перед тестами перевірено точне збереження введених коментарів і відповідність типу закриття. Скриншоти переглянуті: текст видимий у рядках таблиці, довгі коментарі перенесені повністю.

Документація, 3 AC і 6 кейсів із automation links: [prod TCM](http://tcm.lab/projects/1?feature=178), [stage TCM](http://localhost:18100/projects/1?feature=173). Прогони [prod 166](http://tcm.lab/test-runs/166) та [stage 227](http://localhost:18100/test-runs/227): COMPLETED, environment=dev, 6 PASS, 6 matched, unmatched/outOfScope порожні; результат прочитано назад.

Докази: `inventory-expanded-comments-dev-results.json`, `inventory-expanded-comments-dev-evidence/testng-results.xml`, шість PNG у `inventory-expanded-comments-dev-evidence/`. Лог і повний Allure: `target/inventory-expanded-comments-dev-20261022-final/`.

Перший dev-прогін: 5 PASS, 1 FAIL через локатор довгого коментаря запиту, який не враховував унікальний префікс. Локатор виправлено, перевірки збережених даних посилено, весь набір виконано повторно. У TCM імпортовано фінальний прогін. Клас зареєстровано у suite inventory-expanded-comments, inventory-process, inventory, ui та regression.

Повторний запуск: `powershell -ExecutionPolicy Bypass -File scripts/run_inventory_expanded_comments_dev.ps1`. Результати збирає `scripts/report_inventory_expanded_comments.py`, документацію та кейси готує `scripts/sync_tcm_inventory_expanded_comments.py`.
