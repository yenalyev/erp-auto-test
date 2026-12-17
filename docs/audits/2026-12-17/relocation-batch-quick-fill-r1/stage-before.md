# stage-before

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 17,
    "featureId": "REQ-WMS-001-01-03",
    "title": "Блок \"Список продукції\"",
    "description": "@Owner може обирати що він відправляє з своїх наявних залишків. Не можна відправити те чого у тебе немає, не можна відправити запаси з негативними залишками, не можна відправити більше ніж в тебе є в наявності",
    "documentation": null,
    "module": "WMS",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 3,
    "parentFeatureId": "REQ-WMS-001-01",
    "acceptanceCriteria": [
      {
        "id": 23,
        "acId": "AC-01",
        "text": "Показуються тільки вироби з залишком > 0 на поточному складі",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": [
          "TC-WMS-004"
        ]
      },
      {
        "id": 24,
        "acId": "AC-02",
        "text": "Пошук по назві виробу - автокомпліт",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 25,
        "acId": "AC-03",
        "text": "В селекті \"оберіть ресурс\" показується назва ресурсу, поточний залишок, одиниці виміру",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 26,
        "acId": "AC-04",
        "text": "В полі кількість можна ввести дробне число (0,25) на розкладках клавіатури Укр та Eng",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 27,
        "acId": "AC-05",
        "text": "Не можна ввести більше 1 рядка для кожного виробу (не можна ввести вата-5, а потім додати ще один рядок вата-5)",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 28,
        "acId": "AC-06",
        "text": " Поле одиниць виміру по дефолту порожнє, після вибору в селекті \"Оберіть ресурс\" - заповнюється (одиниця вимірювання виробу)",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 29,
        "acId": "AC-07",
        "text": "Можна видалити рядок - форма буде в робочому стані",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 30,
        "acId": "AC-08",
        "text": "Не можна в рядок блоку \"Список продукції\" записати видачу продукції в більшій кількості ніж є в наявності",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      },
      {
        "id": 31,
        "acId": "AC-09",
        "text": "Не можна видалити всі рядки з блоку \"Список продукції\"",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Блок \"Список продукції\"",
        "testIds": []
      }
    ]
  },
  "cases": [
    {
      "id": 4,
      "testId": "TC-WMS-004",
      "title": "Список продукції в формі видачі продукції",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-WMS-001-01-03"
    }
  ]
}
```
