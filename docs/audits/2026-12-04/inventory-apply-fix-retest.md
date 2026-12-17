# Ретест виправлення подвійного застосування інвентаризації

ERP dev `https://dev.cukerochka.sbs/server`. Контрольний тест виконано 03.12.2026 о 17:56 за Києвом. Розгорнутий backend повідомив ревізію `e7da2cb`, до якої входить виправлення `da1d4b42`. [Коміт виправлення](https://forgejo.faita.army/CandyShop/candyshop-backend/commit/da1d4b42b1adce4d14968444ee1dd23d5f65fc02)

## Перевірка виправлення

- **Розгортання підтверджено.** Автентифікований GET `/actuator/info` на dev повернув `200` і `git.commit.id=e7da2cb`. У Forgejo цей SHA відповідає `e7da2cbeb174d76901af3f3d614be9ea6cc7aa08`. Перевірка Git підтвердила, що `da1d4b42` є його предком. [Звірка версії та очищення](../../../target/inventory-apply-sequential-retest-20261203-175446/dev-readback-evidence.txt)
- **Захист від подвійного застосування перевірено в коді.** Backend бере блокування PostgreSQL на рівні локації до кінця транзакції й перечитує актуальний запис. Перевірка `REQUESTED` відбувається після блокування, до зміни залишку й додавання події. Дія після успішного застосування бачить закритий процес і завершується конфліктом.
- **REQ-INV-COMMENTS → AC-04 → TC-INV-COMMENTS-API-003 → PASS.** `InventoryEventApiTest#applyingEditedChangesAppendsEventAndChangesStockExactlyOnce` перевірив підсумковий залишок 14, одну нову подію `APPLIED` із коментарем успішної дії, стан `CLOSED` та ізоляцію контрольної локації. Наступна послідовна дія повернула `409`. Повторне читання підтвердило той самий залишок і журнал. TestNG зафіксував 1 PASS / 0 FAIL / 0 SKIP. Підготовка й очищення пройшли. [Результат TestNG](../../../target/inventory-apply-sequential-retest-20261203-175446/surefire-reports/testng-results.xml)
- **REQ-INV-COMMENTS → AC-04 → TC-INV-COMMENTS-API-004 → конкурентний ретест на dev не виконано.** Історичний `FAIL` від 02.12.2026 збережено. Статично підтверджене виправлення та послідовний `PASS` не закривають перевірку одночасного застосування. [Попередні докази](../2026-12-02/inventory-event-history/inventory-history-r2-results.json)

## Свіжість коду Forgejo

- Backend. `git fetch forgejo` успішний. Робоча гілка `codex/planerka`, SHA `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, має локальні зміни. Локальна `develop` має 0 власних комітів і відстає на 354. Прочитано отриману ревізію `e7da2cbeb174d76901af3f3d614be9ea6cc7aa08` через `git show`. [Backend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend)
- Frontend. `git fetch forgejo` успішний. Робоча гілка `codex/planerka`, SHA `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, має локальні зміни. Локальна `develop` має 0 власних комітів і відстає на 449. Отримано `03448ad310dd6a7c3c94134266611fe55e3fbb24`. Перевірка виправлення стосувалася backend. Обидва робочі дерева збережено на їхніх гілках через наявні локальні зміни. [Frontend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-frontend)

## Очищення та TCM

- Повторний GET підтвердив архівацію та нульові залишки трьох тестових локацій `14896`, `14897`, `14898` і деактивацію чотирьох тестових ресурсів `17137`–`17140`. [Звірка очищення](../../../target/inventory-apply-sequential-retest-20261203-175446/dev-readback-evidence.txt)
- Опубліковано й перечитано окремий результат `PASS` для `TC-INV-COMMENTS-API-003` із середовищем `dev` у двох TCM. Код автотестів і вимоги правок не потребували. [Прогін production TCM](http://tcm.local/test-runs/461) · [Прогін stage TCM](http://localhost:18100/test-runs/158)
