# TCM evidence

```json
{
  "id": 3002,
  "testId": "TC-EQU-RESP-MIG-001",
  "title": "V268 зберігає legacy тимчасове використання та додає незалежне nullable FK",
  "description": "REQ-EQU-RESP/AC-12; src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentMigrationTest.java#responsibleMigrationPreservesLegacyTemporaryUse. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
  "testData": null,
  "expectedResult": "V268 зберігає legacy тимчасове використання та додає незалежне nullable FK",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-RESP-MIG-001"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T11:30:41.32956",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1302,
  "acId": "AC-12",
  "featureDbId": 236,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані фікстурою та виконати responsibleMigrationPreservesLegacyTemporaryUse",
      "expectedText": "V268 зберігає legacy тимчасове використання та додає незалежне nullable FK"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T11:23:36.057068",
  "updatedAt": "2026-12-17T11:35:08.495454"
}
```
