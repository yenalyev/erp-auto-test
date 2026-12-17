```json
{
  "feature": {
    "id": 106,
    "featureId": "REQ-EQU-004",
    "title": "Історія одиниці обладнання",
    "description": "Діалог одиниці на /equipment: секції «Історія» та «Історія закріплень».",
    "documentation": "# Історія одиниці обладнання (REQ-EQU-004)\n\n## Суть\nУ діалозі одиниці на журналі `/equipment` відображаються хронологія операцій та закріплень.\n\nСкасування переміщення (RETURNED) на /history прибирає рядок SENT (регулює REQ-OPER-HIST AC-11); у діалозі одиниці маркер «Повернено» для скасованого переміщення не вимагається.\n\nВидалення відправлення (не постачальник): `/history` прибирає SENT (REQ-OPER-HIST AC-14). У діалозі одиниці «Відправлено» теж має зникнути; edit send не має дублювати рядок (AC-04). Зараз продукт лишає SENT у `GET /equipment/{id}/history` і при edit пише другий SENT.\n\nВидалення отримання від стороннього постачальника видаляє одиницю (CASCADE історії) — REQ-OPER-HIST AC-13.\n\n## UI\n- Журнал: `/equipment` → клік по одиниці → діалог\n- Секція **«Історія»**: дата/час, тип операції (badge), склад, повідомлення\n- Секція **«Історія закріплень»**: хронологія assign/return — колонки Користувач / Видано / Повернено / Примітка / Видав, активне закріплення позначене бейджем «Поточний»\n\n## API\n- `GET /api/v1/equipment/{id}/history`\n- `POST /api/v1/equipment/{id}/assignments`, `PUT /api/v1/equipment/{id}/assignments/return`\n\n## Типи операцій\nДодано, Закріплено, Повернено (з закріплення), Пошкоджено, Відремонтовано, Списано, Відправлено, Отримано.\n\n## Acceptance criteria\n- **AC-01** секція «Історія» з типом, датою, складом → TC-UI-EQ-HIST-001, TC-UI-EQ-HIST-002\n- **AC-02** після закріплення рядок у «Історія закріплень» → TC-UI-EQ-HIST-003\n- **AC-03** edit send → оновлений опис в «Історія» → TC-UI-EQ-HIST-005\n- **AC-04** delete send → немає «Відправлено»; без дублікатів → TC-UI-EQ-HIST-006, TC-UI-EQ-HIST-007\n- **AC-05** повернення із закріплення → «Повернено» у «Історія», закрите закріплення → TC-UI-EQ-HIST-004\n\n## Об’єднання історії закріплень, CPMA-1235\n\n- AC-02. Після закріплення в таблиці «Історія» картки одиниці є рядок «Закріплено» з відповідальним співробітником поруч з іншими операціями обладнання. Окремої секції «Історія закріплень» немає.\n- AC-05. Після повернення в цій таблиці з’являється «Повернено», попередній запис «Закріплено» зберігається, поточне закріплення закривається.\n- AC-06. Закріплення й повернення є операціями єдиної історії обладнання. Кожен успішний перехід має один запис. Повторне читання картки та історії операцій повертає той самий запис у відповідній локації.\n- AC-07. Міграція переносить попередні закріплення та повернення до єдиної історії зі збереженням відповідної одиниці, співробітника, часу події та наявної примітки. Для події, яка вже має запис в історії, міграція не створює дубль. Інші операції зберігаються.",
    "module": "EQU",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-EQU",
    "acceptanceCriteria": [
      {
        "id": 419,
        "acId": "AC-01",
        "text": "Діалог одиниці обладнання на /equipment показує секцію «Історія» з типом операції, датою та складом",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-UI-EQ-HIST-001",
          "TC-UI-EQ-HIST-002"
        ]
      },
      {
        "id": 420,
        "acId": "AC-02",
        "text": "Після закріплення в таблиці «Історія» картки одиниці є рядок «Закріплено» з відповідальним співробітником поруч з іншими операціями обладнання. Окремої секції «Історія закріплень» немає.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-EQ-AH-UI-001",
          "TC-UI-EQ-HIST-003"
        ]
      },
      {
        "id": 423,
        "acId": "AC-03",
        "text": "Після редагування переміщення обладнання (edit send) у діалозі одиниці в «Історія» видимий оновлений опис",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-UI-EQ-HIST-005"
        ]
      },
      {
        "id": 425,
        "acId": "AC-04",
        "text": "Після скасування або прибирання відправлення обладнання (RETURNED / видалення з журналу) у діалозі одиниці в «Історія» немає «Відправлено»; edit send не дублює рядок. Запис «Додано» лишається.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-UI-EQ-HIST-006",
          "TC-UI-EQ-HIST-007"
        ]
      },
      {
        "id": 427,
        "acId": "AC-05",
        "text": "Після повернення в цій таблиці з’являється «Повернено», попередній запис «Закріплено» зберігається, поточне закріплення закривається.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-UI-EQ-HIST-004"
        ]
      },
      {
        "id": 532,
        "acId": "AC-06",
        "text": "Закріплення й повернення є операціями єдиної історії обладнання. Кожен успішний перехід має один запис. Повторне читання картки та історії операцій повертає той самий запис у відповідній локації.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-EQ-AH-API-001",
          "TC-EQ-AH-API-002"
        ]
      },
      {
        "id": 533,
        "acId": "AC-07",
        "text": "Міграція переносить попередні закріплення та повернення до єдиної історії зі збереженням відповідної одиниці, співробітника, часу події та наявної примітки. Для події, яка вже має запис в історії, міграція не створює дубль. Інші операції зберігаються.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-EQ-AH-MIG-001"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1322,
      "testId": "TC-EQ-AH-API-001",
      "title": "Закріплення і повернення утворюють спільну історію обладнання",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1323,
      "testId": "TC-EQ-AH-API-002",
      "title": "Два перекриті повернення створюють одну подію повернення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1326,
      "testId": "TC-EQ-AH-MIG-001",
      "title": "V228 переносить кожне старе закріплення та повернення без дублів",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-07",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1324,
      "testId": "TC-EQ-AH-UI-001",
      "title": "Картка показує додавання, закріплення і повернення в одній таблиці",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1079,
      "testId": "TC-UI-EQ-HIST-001",
      "title": "UI — «Історія» після створення з постачальником",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1080,
      "testId": "TC-UI-EQ-HIST-002",
      "title": "UI — «Історія» після send і FINISHED",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1081,
      "testId": "TC-UI-EQ-HIST-003",
      "title": "Історія обладнання показує закріплення за відповідальним",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1090,
      "testId": "TC-UI-EQ-HIST-004",
      "title": "«Повернено» в історії одиниці після повернення із закріплення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-05",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1084,
      "testId": "TC-UI-EQ-HIST-005",
      "title": "UI — оновлений опис переміщення в історії одиниці",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-03",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1087,
      "testId": "TC-UI-EQ-HIST-006",
      "title": "UI — скасування відправлення прибирає «Відправлено» з історії одиниці",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-EQU-004"
    },
    {
      "id": 1088,
      "testId": "TC-UI-EQ-HIST-007",
      "title": "UI — edit send не дублює «Відправлено» в історії одиниці",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-04",
      "featureId": "REQ-EQU-004"
    }
  ]
}
```
