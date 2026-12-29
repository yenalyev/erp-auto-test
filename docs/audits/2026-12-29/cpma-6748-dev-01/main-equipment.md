# Основне робоче дерево · 29.12.2026 · dev

Спільний метод StorageFixture.awaitHierarchyRegistration опитує GET локації з інтервалом 500 мс до збігу milInfo.id, з лімітом 30 с. У тесті з імітацією HTTP перший GET повернув null у milInfo, другий повернув чужий ID, третій повернув потрібний ID. Опитування завершилося після третього запиту. Реєстр очищення від читання не змінився.

## Суміжні перевірки на dev

| Тест | Результат |
|---|---|
| TC-LRA-API-004 · activeChildBlocksArchiveWithoutChangingRegions | PASS |
| TC-LRA-API-002 · unenrollAllIsPersistedAuditedAndNotRestored | PASS |
| TC-LRA-UI-002 · emptyAndArchivedCardsKeepRegionSection | PASS |
| TC-LOC-PROVIDER-API-002 · updateClearAndPreserveMetadata | PASS |

Повторні GET підтвердили архівацію 11 локацій у сценаріях регіонів та 3 у перевірці джерела постачання. Видалено 6 регіонів з ID 86–91. У сценаріях майна видалено 10 одиниць і підтверджено архівацію ще 16 локацій. Нижче наведені дані Allure для чотирьох тестів майна.


## concurrentEditsPreserveOneSpelling · passed

- Concurrent PUT intervals (ns) · [Attempt[suffix=Philips, start=1507408118768400, end=1507408410570200, status=200], Attempt[suffix=Philips, start=1507408118743100, end=1507408478259000, status=200]]
- Concurrent PUT intervals (ns) · [Attempt[suffix=pHILIPS, start=1507410583861500, end=1507411021284300, status=200], Attempt[suffix=philips, start=1507410583897300, end=1507410943944900, status=200]]
- Model GET · 1100 eqqty-091c4f65-PHILIPS × 1
- Equipment GET · 3768 eqqty-091c4f65-PHILIPS → eqqty-091c4f65-Philips
- Model GET · 1100 eqqty-091c4f65-Philips × 1
- Equipment GET · 3768 eqqty-091c4f65-Philips → eqqty-091c4f65-pHILIPS
- Model GET · 1100 eqqty-091c4f65-pHILIPS × 1

## preservesSpellingAndModel · passed

- Model GET · 1102 eqqty-e4b10328-DELTA × 1
- Equipment PUT · 3770 eqqty-e4b10328-Delta HTTP 200
- Equipment GET · 3770 eqqty-e4b10328-DELTA → eqqty-e4b10328-Delta
- Model GET · 1102 eqqty-e4b10328-Delta × 1
- Equipment GET · 3770 eqqty-e4b10328-DELTA → eqqty-e4b10328-dELTa
- Model GET · 1102 eqqty-e4b10328-dELTa × 2

## respectsLocationPermissions · passed

- Equipment PUT · 3774 eqqty-93fe0f14-Philips HTTP 403
- Equipment PUT · 3773 eqqty-93fe0f14-Маяк HTTP 200
- Equipment GET · 3773 eqqty-93fe0f14-МАЯК → eqqty-93fe0f14-Маяк

## reloadShowsEnteredNames · passed

[Після оновлення сторінки](main-reload.png) видно Delta та Philips із префіксом eqqty-c54f1b1a. Перевірено GET обох одиниць і незмінність контрольної.


## Очищення

- Equipment quantity cleanup · marker=eqqty-c54f1b1a, locations=[4162, 4163, 4164, 4165], deleted equipment=[3782, 3781, 3780], retained retired history=[], errors=0
- Equipment quantity cleanup · marker=eqqty-091c4f65, locations=[4132, 4133, 4134, 4135], deleted equipment=[3769, 3768], retained retired history=[], errors=0
- Equipment quantity cleanup · marker=eqqty-e4b10328, locations=[4139, 4140, 4141, 4142], deleted equipment=[3772, 3771, 3770], retained retired history=[], errors=0
- Equipment quantity cleanup · marker=eqqty-93fe0f14, locations=[4147, 4148, 4149, 4150], deleted equipment=[3773, 3774], retained retired history=[], errors=0
