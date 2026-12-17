# Повтор рольових сценаріїв REQ-EQU-SREQ

ERP dev. Виправлення передумов тесту не змінює бізнес-обмеження AC-10/11. Усі локації/служби/майно/користувачі створюються динамічно, grants і відсутні права перечитуються через effective API.

| AC | TC → метод | До виконання |
|---|---|---|
| AC-10 | API-011 → onlyMarkingServiceCanRemoveItsMark | B без manage: відмова й незмінність; A з update/read/manage на фізичній локації: лише service=null, повернення до free A/B, контроль. |
| AC-11 | API-020 → administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment | ADMIN free та A marked з update/read на фізичній target; GET status/поля/контроль, restore AVAILABLE до cleanup. |
| AC-11 | API-010 → locationEditorCannotWriteOffFreeOrMarkedEquipment | Початковий негативний сценарій: редактор target не має decide A/service.manage, списання free/marked заборонене; на продуктовому дефекті залишається FAIL. |
| AC-08/09/10 | API-004 → notMineIsPrivateAndClaimChangesOnlyService | Близька регресія позначки, особистого приховування та контролю. |
| AC-13 | API-006 → scopedRolesCannotCrossLocationOrService | Близька регресія ізоляції scoped ролей. |

Використовується підтримуваний suite equipment-service-requests, group equipment-service-role-retest; жодного нового класу/suite. Після Java змін — framework/RegressionSuiteCompletenessTest. Cleanup: відновлення власних RETIRED, видалення власних receipts/equipment, архівація моделей/локацій, відключення акторів і повторні GET. Незворотних переміщень у цьому scope немає. Нових конкурентних інваріантів зміна grants не додає; create/claim races вже покриті попередніми API-007/013.

Історичні FAIL API-011/r2 та API-020/completion-r1 класифікуються як помилки передумов зі збереженням статусу, часу та первісної помилки. Новий прогін публікується окремо в обидва TCM. Решта 30 кейсів не ретестується цим scope.
