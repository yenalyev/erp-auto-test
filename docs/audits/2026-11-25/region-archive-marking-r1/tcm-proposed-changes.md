# Конкретні зміни TCM для публікації

**Історичний payload попереднього контракту.** Користувач 25.11.2026 дозволив синхронізацію та змінив правило ресурсів на приглушення з «Неактивний», без перекреслення. Для поточного стану див. [оновлений контракт, ретест і readback](../region-archive-marking-accepted-resource-rule/report.md). Первісний payload нижче збережено для історії.

Payload: [REQ/AC/кейси](tcm-pending-contract.md), [фактичний прогін](region-archive-marking-dev-20261125-r1-results.md). Без видалень, стабільні REQ/AC/TC ID зберігаються. Перевірено чинні об’єкти перед зміною: [stage](stage-before.md), [production](prod-before.md).

- **Stage:** http://localhost:18100, project 1, feature DB id=198.
- **Production:** http://tcm.local, project 1, feature DB id=200.
- **REQ-REGION-ARCHIVE-MARKING:** доповнити документацію повторним запитом 25.11.2026, baseline й GET доказами.
- **AC-01–05:** тексти залишаються чинними; після запису перевірити зв’язки через GET.
- **TC-RAM-UI-003:** уточнити кроки двох активних ресурсів → UI baseline → archive target → GET target=false/control=true → очікувані перекреслення та «Архів» → пошук/reset/reload. Зберегти automation=true, метод і TC ID.
- **TC-RAM-UI-001/002/004/005:** повторно синхронізувати чинні поля без зміни очікувань; automation=true та зв’язки зберегти.
- **Новий прогін:** remoteRunId=region-archive-marking-dev-20261125-r1, environment=dev; 4 PASS / 1 FAIL за TC (8 PASS / 1 FAIL виконань). TC-003 залишається FAIL. Попередні прогони не переписувати.

Після дозволеної публікації обов’язковий GET readback вимоги, усіх кейсів і нового прогону в кожному TCM. Наразі жодного запису цього виклику не синхронізовано; [причина](tcm-permission-blocked.md).
