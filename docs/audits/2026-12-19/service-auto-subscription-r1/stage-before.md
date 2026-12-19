# stage-before

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 90,
    "featureId": "REQ-NOTIF",
    "title": "Система нотифікацій (WhatsApp chatbot)",
    "description": "Конфігурація отримувачів, шаблонів, підписок і журналу сповіщень з доставкою через зовнішній chatbot API.",
    "documentation": "# REQ-NOTIF — Нотифікації (chatbot)\n\nAdmin API `/api/v1/notifications*` + UI `/notifications`.\nRecipients (addressInfo), seeded templates, subscriptions, journal.\nDelivery via POST chatbot `/messages/notifications-update`.\n",
    "module": "NOTIF",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-INTEGRATION",
    "acceptanceCriteria": [
      {
        "id": 365,
        "acId": "AC-01",
        "text": "CRUD отримувачів нотифікацій: create/get/update; addressInfo маскується у відповіді; DISABLED замість delete",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-001",
          "TC-NOTIF-002",
          "TC-NOTIF-003",
          "TC-NOTIF-004",
          "TC-NOTIF-005",
          "TC-NOTIF-006"
        ]
      },
      {
        "id": 366,
        "acId": "AC-02",
        "text": "GET шаблонів повертає seeded коди stock_red, stock_yellow, tech_map_mode_changed з полями code/description/template/state",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-010"
        ]
      },
      {
        "id": 367,
        "acId": "AC-05",
        "text": "RBAC: без notification* permission → 403 на всі /api/v1/notifications* endpoints",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-RBAC-001"
        ]
      },
      {
        "id": 368,
        "acId": "AC-06",
        "text": "UI /notifications: вкладки Отримувачі, Шаблони, Підписки, Журнал сповіщень; створення отримувача через діалог",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-UI-001",
          "TC-NOTIF-UI-002",
          "TC-NOTIF-UI-003",
          "TC-NOTIF-UI-004"
        ]
      },
      {
        "id": 369,
        "acId": "AC-04",
        "text": "Журнал нотифікацій: paged list з templateCode, state, attempt, recipientNames, timestamps; без message/addressInfo",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-030"
        ]
      },
      {
        "id": 370,
        "acId": "AC-03",
        "text": "Підписки: upsert за (recipientId, templateCode); storages=[] означає всі локації; DELETE ідемпотентний",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-020",
          "TC-NOTIF-021",
          "TC-NOTIF-022",
          "TC-NOTIF-023",
          "TC-NOTIF-024"
        ]
      },
      {
        "id": 371,
        "acId": "AC-07",
        "text": "Назви локацій/ресурсів зі спецсимволами (* ( ) : - _, лапки тощо) коректно потрапляють у нотифікацію; WhatsApp не ламає форматування через *текст*",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-ESC-001",
          "TC-NOTIF-ESC-002",
          "TC-NOTIF-ESC-003"
        ]
      },
      {
        "id": 445,
        "acId": "AC-08",
        "text": "Дзвіночок «Перейти» на relocation_incoming перемикає контекст на відправника: на /relocations — «Робочий простір» = локація відправника; на /logistics — фільтр «Відправник» = відправник",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-UI-010",
          "TC-NOTIF-UI-011",
          "TC-NOTIF-UI-012"
        ]
      }
    ]
  },
  "cases": {
    "002": null,
    "003": null
  }
}
```
