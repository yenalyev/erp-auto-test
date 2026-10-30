# description=null — фактичний HTTP і Excel

Run: `nsp-null-description-dev-20261030`, dev, ADMIN, TC-NSP-XLSX-API-011.

Джерело: sanitized HTTP attachments із Allure; заголовки авторизації й cookies не включені.

## POST /server/api/v1/non-series-production

```json
{
  "productKind": "STOCK",
  "equipment": null,
  "start": [
    2026,
    10,
    30
  ],
  "end": [
    2026,
    10,
    30
  ],
  "workerQty": 2,
  "product": null,
  "productResourceId": null,
  "newProduct": {
    "name": "nspfilter-9d5514f6 null description",
    "measurementUnitId": 1,
    "categoryId": 1
  },
  "amount": 1.0,
  "description": null,
  "status": null,
  "storageId": 6945,
  "resourceUsageList": []
}
```

## POST → HTTP 200

Вибрані бізнес-поля відповіді:

```json
{
  "id": 1331,
  "description": "",
  "productKind": "STOCK",
  "product": "nspfilter-9d5514f6 null description",
  "productResource": {
    "id": 6818,
    "name": "nspfilter-9d5514f6 null description"
  },
  "amount": 1.0,
  "workerQty": 2,
  "storage": {
    "id": 6945,
    "name": "nsp-filter--loc_1793358571250_T1"
  },
  "resourceUsageList": []
}
```

## Повторний GET → HTTP 200

Вибрані бізнес-поля відповіді:

```json
{
  "id": 1331,
  "description": "",
  "productKind": "STOCK",
  "product": "nspfilter-9d5514f6 null description",
  "productResource": {
    "id": 6818,
    "name": "nspfilter-9d5514f6 null description"
  },
  "amount": 1.0,
  "workerQty": 2,
  "storage": {
    "id": 6945,
    "name": "nsp-filter--loc_1793358571250_T1"
  },
  "resourceUsageList": []
}
```

## XLSX

[Файл null-сценарію](non-series-null-description.xlsx). Аркуш «Несерійне виробництво»: B2=`nspfilter-9d5514f6 null description`, C1=`Опис`, C2 порожня. Перевірено реальний вміст OOXML; один запис без сировини.

Allure: `createsNullDescriptionAndExportsBlank=passed`; перевірки приросту готового виробу на 1, незмінності решти залишків, попередніх записів і контрольної локації виконані в цьому ж методі.
