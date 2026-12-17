# Історія операцій — таби «Ресурси», «Обладнання»: dev-прогін

27.10.2026, Europe/Kyiv. Результат: **8 PASS, 0 FAIL, 0 SKIP**. Framework: **112 PASS**, включно з `RegressionSuiteCompletenessTest`.

## Покриття

Вимога й повні сценарії: [REQ-OPER-HIST-TABS](../../REQ-OPER-HIST-TABS.md).

- `TC-HIST-TABS-UI-001` — початково вибрані «Ресурси», є обидва таби й одна активна панель — PASS.
- `TC-HIST-TABS-UI-002` — ресурсні отримання по 3 одиниці, ресурсні картки, відсутність обладнання в ресурсній панелі — PASS.
- `TC-HIST-TABS-UI-003` — створене обладнання з операцією «Додано», картка «Отримано (Обладнання)», відсутність ресурсних даних — PASS.
- `TC-HIST-TABS-UI-004` — три цикли перемикання без втрати, зміни або дублювання рядків обох таблиць — PASS.
- `TC-HIST-TABS-UI-005` — пошук першого ресурсу, відсутність другого, збереження після повернення та відновлення другого після очищення пошуку — PASS.
- `TC-HIST-TABS-UI-006` — пресет «7 днів», фактичні GET-запити обох історій з вибраними датами та збереження періоду між табами — PASS.
- `TC-HIST-TABS-UI-007` — порожні стани власної локації в обох табах і після повернення — PASS.
- `TC-HIST-TABS-UI-008` — стрілки та Enter, фокус, aria-selected і aria-controls — PASS.

Початковий таб, збереження пошуку/періоду та ARIA-поведінка були UX-припущеннями короткої задачі. Поточний dev підтвердив їх у цьому прогоні. Новий експорт обладнання, пошук обладнання та нові права доступу не входять до цих восьми кейсів.

## Виконання та докази

ERP: `https://dev.cukerochka.sbs`; ADMIN, Chrome headless, реальні UI та API без route mocks. JDBC/SSH і глобальний sweep вимкнено.

```powershell
./scripts/run_operation_history_tabs_dev.ps1 -RunId history-tabs-dev-20261027-verified
```

Maven: `BUILD SUCCESS`, 8 виконань, завершено о 12:18:46 за Києвом. Набір `operation-history-tabs`; клас також у `ui` та `regression`.

- [Фактичні результати й індекс 23 скріншотів](history-tabs-dev-results.json).
- [TestNG XML UI-прогону](history-tabs-dev-20261027-verified-testng.xml).
- [TestNG XML framework, 112 PASS](history-tabs-framework-testng.xml).
- [Окреме підтвердження очищення першої спроби, 1 PASS](history-tabs-cleanup-recovery-testng.xml).

Початкові спроби виявили помилки нового тестового коду: очікування «Отримано» замість «Додано» для створення обладнання, відбір таблиць через роль заголовка та пропущене очищення нульових складських рядків. Ці помилки виправлено до наведеного повного прогону. Попередні невдалі технічні спроби не імпортовано як фінальний результат.

У фінальному прогоні всі `cleanupTabsData` пройшли: власні отримання видалено, нульові складські рядки прибрано, кожен ресурс прочитано повторно з `active=false`, власні локації прочитано з `active=false`. Залишки першої спроби також прибрано та повторно перевірено. На покритих сценаріях після виправлень тестів продуктових збоїв не зафіксовано.

## TCM prod та stage

Створено дочірню вимогу `REQ-OPER-HIST-TABS` під `REQ-OPER-HIST`: однакова документація, 5 AC та 8 ACTIVE UI-кейсів із відповідними automation IDs. Після запису повторно перевірено документацію, батьківську вимогу, тексти AC, поля кейсів, кроки й automation links.

- [Prod TCM, feature 183](http://tcm.lab/projects/1?feature=183): прогін **176**, `COMPLETED`, environment=`dev`, 8 PASS; matched=8, unmatched=0, outOfScope=0. [Синхронізація](history-tabs-tcm-prod-sync.json), [імпорт і readback прогону](history-tabs-tcm-prod-run.json).
- [Stage TCM, feature 178](http://localhost:18100/projects/1?feature=178): прогін **237**, `COMPLETED`, environment=`dev`, 8 PASS; matched=8, unmatched=0, outOfScope=0. [Синхронізація](history-tabs-tcm-stage-sync.json), [імпорт і readback прогону](history-tabs-tcm-stage-run.json).

Production TCM змінено через `tcm-ai-prod` MCP; stage — через локальний API `localhost:18100`. У налаштуваннях MCP `tcm-ai` виявлено інший endpoint, тому його не використано для запису stage.

## Ключові скріншоти

Таб обладнання:

![Обладнання: окрема таблиця й картки](history-tabs-dev-20261027-verified-evidence/5d6acf9b-f1f1-4daf-8930-540093873ff7-attachment.png)

Таб ресурсів:

![Ресурси: два контрольні отримання по 3 одиниці](history-tabs-dev-20261027-verified-evidence/b84be602-2c9f-4bab-a3e6-e751ee1339f0-attachment.png)
