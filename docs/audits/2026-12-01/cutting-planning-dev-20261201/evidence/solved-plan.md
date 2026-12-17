# Збережений план розкрою

```json
{
  "id": 10,
  "version": 3,
  "storageId": 14678,
  "periodType": "WEEK",
  "periodStart": "2026-12-07",
  "periodEnd": "2026-12-13",
  "startDate": "2026-12-07",
  "status": "SOLVED",
  "score": "0hard/0medium/-80soft",
  "kpis": {
    "supply": [
      {
        "inStock": 0,
        "neededBy": "2026-12-07T08:00",
        "required": 2,
        "toSupply": 2,
        "resourceId": 16741,
        "resourceName": "tm-mo-78684f1b-sheet-_1796137633796_T3",
        "neededByOptional": null,
        "requiredOptional": 0,
        "requiredMandatory": 2,
        "requiredUnplanned": 0,
        "toSupplyMandatory": 2
      }
    ],
    "warnings": [],
    "notModeled": [],
    "utilization": {
      "E3274": 0.013
    },
    "presentStaff": [
      {
        "staffId": 399,
        "busyMinutes": 30,
        "presentMinutes": 2400
      }
    ],
    "dayUtilization": {
      "2026-12-07": 0.062,
      "2026-12-08": 0.0,
      "2026-12-09": 0.0,
      "2026-12-10": 0.0,
      "2026-12-11": 0.0
    },
    "optionalOutput": [],
    "overproduction": [],
    "rawStockIgnored": true,
    "reconfigurations": 0,
    "staffUtilization": {
      "399": 0.013
    },
    "staffWithPresence": 1,
    "optionalBatchesTotal": 0,
    "mandatoryBatchesTotal": 2,
    "reconfigurationGrains": 0,
    "optionalBatchesPlanned": 0,
    "equipmentDayUtilization": {
      "E3274": {
        "2026-12-07": {
          "share": 0.063,
          "capHours": 8.0,
          "capShare": 0.063,
          "workHours": 0.5,
          "setupHours": 0.0,
          "dailyFactor": null,
          "workingHours": 8.0
        },
        "2026-12-08": {
          "share": 0.0,
          "capHours": 8.0,
          "capShare": 0.0,
          "workHours": 0.0,
          "setupHours": 0.0,
          "dailyFactor": null,
          "workingHours": 8.0
        },
        "2026-12-09": {
          "share": 0.0,
          "capHours": 8.0,
          "capShare": 0.0,
          "workHours": 0.0,
          "setupHours": 0.0,
          "dailyFactor": null,
          "workingHours": 8.0
        },
        "2026-12-10": {
          "share": 0.0,
          "capHours": 8.0,
          "capShare": 0.0,
          "workHours": 0.0,
          "setupHours": 0.0,
          "dailyFactor": null,
          "workingHours": 8.0
        },
        "2026-12-11": {
          "share": 0.0,
          "capHours": 8.0,
          "capShare": 0.0,
          "workHours": 0.0,
          "setupHours": 0.0,
          "dailyFactor": null,
          "workingHours": 8.0
        }
      }
    },
    "mandatoryBatchesPlanned": 2,
    "unschedulableOperations": [],
    "equipmentMonthUtilization": {
      "E3274": {
        "2026-12": {
          "share": 0.013,
          "capHours": 40.0,
          "capShare": 0.013,
          "workHours": 0.5,
          "setupHours": 0.0,
          "workingHours": 40.0,
          "monthlyFactor": null
        }
      }
    }
  },
  "rules": [
    {
      "code": "RESOURCE_CAPACITY",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Ресурс має більше одночасних запусків, ніж дозволяє його місткість"
    },
    {
      "code": "MANDATORY_UNPLANNED",
      "level": "MEDIUM",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Обов'язкова потреба не спланована (штраф = партії × вага пріоритету)"
    },
    {
      "code": "OPTIONAL_BEFORE_MANDATORY",
      "level": "MEDIUM",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Перевиробництво заплановане, поки обов'язкова партія тієї ж операції не спланована (штраф = партії × вага пріоритету)"
    },
    {
      "code": "OPTIONAL_UNPLANNED",
      "level": "SOFT",
      "weight": 1,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Дозволене перевиробництво не сплановане (штраф = партії × вага пріоритету × 100; для запусків, що лише готують інгредієнти, × 10)"
    },
    {
      "code": "RUN_STARTS_LATE",
      "level": "SOFT",
      "weight": 1,
      "enabled": true,
      "matchCount": 1,
      "score": -80,
      "message": "Запуск починається пізніше (штраф = 30-хвилинні кроки від початку плану × вага пріоритету)"
    },
    {
      "code": "OPERATION_CHANGES",
      "level": "SOFT",
      "weight": 1,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Зміна операції на обладнанні, тобто переналаштування (штраф 20 + 5 за кожні 30 хвилин переналаштування)"
    },
    {
      "code": "STAFF_LOAD_BALANCE",
      "level": "SOFT",
      "weight": 0,
      "enabled": false,
      "matchCount": null,
      "score": 0,
      "message": "Нерівномірне завантаження виконавців (штраф = розкид завантаження у проміль від присутності; за замовчуванням вимкнено)"
    },
    {
      "code": "DAY_LOAD_BALANCE",
      "level": "SOFT",
      "weight": 0,
      "enabled": false,
      "matchCount": null,
      "score": 0,
      "message": "Нерівномірне завантаження днів плану (штраф = розкид завантаження у проміль від робочого часу; за замовчуванням вимкнено)"
    },
    {
      "code": "RUN_WITHOUT_STAFF",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Запланований запуск без виконавця"
    },
    {
      "code": "STAFF_NOT_ALLOWED",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Виконавець не має допуску до цього обладнання"
    },
    {
      "code": "STAFF_NOT_PRESENT",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Виконавця немає на роботі протягом усього запуску"
    },
    {
      "code": "STAFF_CAPACITY",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Виконавець веде більше одночасних запусків, ніж дозволено"
    },
    {
      "code": "TOO_MANY_STAFF_PER_SHIFT",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Забагато різних виконавців на одному обладнанні за зміну"
    },
    {
      "code": "RUN_WITHOUT_INGREDIENTS",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Запуск починається без інгредієнтів на складі"
    },
    {
      "code": "RECONFIGURATION_TOO_CLOSE",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Між різними операціями на обладнанні замало часу на переналаштування"
    },
    {
      "code": "RECONFIGURATION_STAFF_NOT_PRESENT",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Виконавця немає на роботі під час переналаштування"
    },
    {
      "code": "RECONFIGURATION_STAFF_BUSY",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Виконавець зайнятий іншим запуском під час переналаштування"
    },
    {
      "code": "TOO_MANY_RECONFIGURATIONS_PER_DAY",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Забагато переналаштувань обладнання за добу"
    },
    {
      "code": "RUN_LEAVES_WORKING_TIME",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Запуск не вміщується в робочий час"
    },
    {
      "code": "EQUIPMENT_DAILY_LOAD",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Обладнання завантажене вище добової межі"
    },
    {
      "code": "EQUIPMENT_PERIOD_LOAD",
      "level": "HARD",
      "weight": null,
      "enabled": true,
      "matchCount": 0,
      "score": 0,
      "message": "Обладнання завантажене вище місячної межі"
    },
    {
      "code": "PLAN_CHANGES",
      "level": "SOFT",
      "weight": 0,
      "enabled": false,
      "matchCount": null,
      "score": 0,
      "message": "Зміни відносно останнього розрахованого варіанту плану (штраф 10 + 1 за кожні 30 хвилин зсуву запуску, 10 за іншого виконавця, 20 за запуск, що випав з плану; за замовчуванням вимкнено)"
    },
    {
      "code": "STAFF_PLACE_CHANGES",
      "level": "SOFT",
      "weight": 0,
      "enabled": false,
      "matchCount": null,
      "score": 0,
      "message": "Виконавець працює на кількох місцях (обладнанні або ручних операціях) за одну зміну (штраф 20 за кожне додаткове місце; за замовчуванням вимкнено)"
    },
    {
      "code": "STAFF_IDLE_GAPS",
      "level": "SOFT",
      "weight": 0,
      "enabled": false,
      "matchCount": null,
      "score": 0,
      "message": "Простій виконавця між запусками в межах однієї зміни (штраф 10 за кожні 30 хвилин простою; за замовчуванням вимкнено)"
    },
    {
      "code": "EQUIPMENT_LOAD_BALANCE",
      "level": "SOFT",
      "weight": 0,
      "enabled": false,
      "matchCount": null,
      "score": 0,
      "message": "Нерівномірне завантаження обладнання, що виконує одну операцію (штраф = розкид завантаження у проміль від робочого часу; за замовчуванням вимкнено)"
    },
    {
      "code": "SLOWER_CHOICE",
      "level": "SOFT",
      "weight": 0,
      "enabled": false,
      "matchCount": null,
      "score": 0,
      "message": "Запуск триває довше, ніж міг би: на повільнішому обладнанні або з повільнішим виконавцем (штраф 10 за кожні зайві 30 хвилин; за замовчуванням вимкнено)"
    },
    {
      "code": "COSTLY_HOURS",
      "level": "SOFT",
      "weight": 0,
      "enabled": false,
      "matchCount": null,
      "score": 0,
      "message": "Робота вночі (22:00–06:00) або у вихідні (штраф 10 за кожні 30 хвилин; за замовчуванням вимкнено)"
    }
  ],
  "input": {
    "periodType": "WEEK",
    "periodStart": "2026-12-07",
    "startDate": "2026-12-07",
    "demand": [
      {
        "resourceId": 16743,
        "month": "2026-12",
        "priority": 1,
        "targetDate": null,
        "remaining": 40,
        "derivedRequired": 11.2,
        "required": 4,
        "overridden": true,
        "overProductionMode": "DISALLOWED"
      },
      {
        "resourceId": 16745,
        "month": "2026-12",
        "priority": 1,
        "targetDate": null,
        "remaining": 40,
        "derivedRequired": 11.2,
        "required": 6,
        "overridden": true,
        "overProductionMode": "DISALLOWED"
      }
    ],
    "problems": [],
    "requirements": [
      {
        "operationId": 170,
        "techMapId": 5813,
        "mandatoryBatches": 2,
        "priority": 1
      }
    ],
    "shortages": [
      {
        "resourceId": 16741,
        "missing": 2.0
      }
    ],
    "techMapChoices": {},
    "ruleWeights": {},
    "solverSettings": null,
    "rawStockIgnored": true,
    "alternativeChoices": {},
    "alternativeGroups": []
  },
  "createdBy": "system",
  "createdAt": "2026-12-01T15:07:29.438366Z",
  "tasks": [
    {
      "id": 11467,
      "operationId": 170,
      "techMapId": 5813,
      "techMapName": "tm-mo-78684f1b-two-outputs",
      "techMapType": "CUTTING",
      "batches": 2,
      "outputs": [
        {
          "resourceId": 16743,
          "resourceName": "tm-mo-78684f1b-A-_1796137634244_T3",
          "amount": 4
        },
        {
          "resourceId": 16745,
          "resourceName": "tm-mo-78684f1b-B-_1796137634694_T3",
          "amount": 6
        }
      ],
      "setupStartTime": null,
      "startTime": "2026-12-07T08:00:00",
      "endTime": "2026-12-07T08:30:00",
      "equipmentId": 3274,
      "workspace": null,
      "staffIds": [
        399
      ],
      "shiftId": 356,
      "staffEfficiency": 1,
      "optional": false
    }
  ]
}
```
