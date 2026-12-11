# Докази API, cleanup і framework

Профіль сценарію AC-04 — e5071301-445b-455a-879d-53fbf8ebb4c7. Вибірку полів збережено з фактичних запитів і відповідей в Allure.

~~~json
[
  {
    "method": "POST",
    "path": "/api/v1/users",
    "status": 200,
    "rankSent": "Головний сержант підрозділу",
    "rankReturned": null,
    "rankPresentInResponse": false
  },
  {
    "method": "GET",
    "path": "/api/v1/users/e5071301-445b-455a-879d-53fbf8ebb4c7",
    "status": 200,
    "rankSent": null,
    "rankReturned": null,
    "rankPresentInResponse": true
  },
  {
    "method": "PUT",
    "path": "/api/v1/users/e5071301-445b-455a-879d-53fbf8ebb4c7",
    "status": 200,
    "rankSent": "Головний сержант підрозділу",
    "rankReturned": null,
    "rankPresentInResponse": true
  },
  {
    "method": "GET",
    "path": "/api/v1/users/e5071301-445b-455a-879d-53fbf8ebb4c7",
    "status": 200,
    "rankSent": null,
    "rankReturned": null,
    "rankPresentInResponse": true
  }
]
~~~

Cleanup після сценаріїв фічі завершився з PASS. Шість повторних GET перевірили `enabled=false` для цих ізольованих ID.

- `2651ae77-ca10-4951-9d4d-faad2da396eb`
- `29fe9382-2b6d-4dab-894b-0882bd47f286`
- `97affdb7-8a0f-466f-9471-c0aec5001213`
- `d28bcecb-1ed6-4198-82c3-d284ac8fea9c`
- `e3c10cc8-6836-4832-9717-14b730233ef6`
- `e5071301-445b-455a-879d-53fbf8ebb4c7`

Фінальний framework suite — 190 PASS, 0 FAIL, 0 SKIP. Метод `allRunnableErpTestsAreRegisteredInRegressionSuite` має PASS.
