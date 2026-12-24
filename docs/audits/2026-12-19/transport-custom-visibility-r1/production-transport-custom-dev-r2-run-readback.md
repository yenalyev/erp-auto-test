# production-transport-custom-dev-r2-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 830,
    "name": "AUTO Видимість логістичних селекторів — transport-custom-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 133,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-19T10:35:53.098251",
    "completedAt": "2026-12-19T10:35:54.298634",
    "createdAt": "2026-12-19T10:35:53.098365",
    "items": [
      {
        "id": 23064,
        "testId": "TC-TR-API-009",
        "title": "Конкурентні сумісні заявки: унікальні номери та ізоляція",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-009",
        "executedAt": "2026-12-19T12:30:52"
      },
      {
        "id": 23065,
        "testId": "TC-TR-UI-001",
        "title": "Порожня форма підсвічує всі обов’язкові поля",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have attribute 'aria-invalid': true\nReceived: null\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-form-date\\\"]\")\n    9 × locator resolved to <button type=\"button\" data-slot=\"button\" data-size=\"default\" data-state=\"closed\" aria-expanded=\"false\" data-variant=\"outline\" aria-haspopup=\"dialog\" aria-controls=\"radix-_r_1d_\" data-testid=\"logistics-form-date\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>\n      - unexpected value \"null\"\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-001",
        "executedAt": "2026-12-19T12:31:23"
      },
      {
        "id": 23066,
        "testId": "TC-TR-VIS-API-001",
        "title": "дерево містить власну й відкриту локації, не містить контрольну приховану.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-001",
        "executedAt": "2026-12-19T12:29:53"
      },
      {
        "id": 23067,
        "testId": "TC-TR-VIS-API-002",
        "title": "пошук за маркером і точною назвою не розкриває приховану локацію.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]\nnot to contain\n  [20283L, 20284L]\nbut found\n  [20283L, 20284L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:30)\n-- failure 2 --\nExpecting empty but was: [20283L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:32)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-002",
        "executedAt": "2026-12-19T12:29:52"
      },
      {
        "id": 23068,
        "testId": "TC-TR-VIS-API-003",
        "title": "дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (3 failures)\n-- failure 1 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:39)\n-- failure 2 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:42)\n-- failure 3 --\nExpecting empty but was: [19099L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:43)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-003",
        "executedAt": "2026-12-19T12:29:13"
      },
      {
        "id": 23069,
        "testId": "TC-TR-VIS-API-004",
        "title": "без storageId немає переходу до глобального довідника прихованих ресурсів.",
        "status": "FAIL",
        "actualResult": "\n              \nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-004",
        "executedAt": "2026-12-19T12:29:18"
      },
      {
        "id": 23070,
        "testId": "TC-TR-VIS-API-005",
        "title": "storageId сторонньої локації не розкриває її залишків через логістичний API.",
        "status": "FAIL",
        "actualResult": "\n              \nExpecting\n  [19099L]\nnot to contain\n  [19099L]\nbut found\n  [19099L]\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-005",
        "executedAt": "2026-12-19T12:29:48"
      },
      {
        "id": 23071,
        "testId": "TC-TR-VIS-API-006",
        "title": "arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting empty but was: [19098L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:66)\n-- failure 2 --\nExpecting\n  [19097L, 19099L, 19098L]\nnot to contain\n  [19098L, 19099L]\nbut found\n  [19098L, 19099L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:67)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-006",
        "executedAt": "2026-12-19T12:29:57"
      },
      {
        "id": 23072,
        "testId": "TC-TR-VIS-API-007",
        "title": "повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-007",
        "executedAt": "2026-12-19T12:29:59"
      },
      {
        "id": 23073,
        "testId": "TC-TR-VIS-API-008",
        "title": "власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.",
        "status": "FAIL",
        "actualResult": "\n              \nExpecting ArrayList:\n  [20281L]\nto contain:\n  [20280L, 20282L, 20283L, 20284L]\nbut could not find the following element(s):\n  [20280L, 20282L, 20283L, 20284L]\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-008",
        "executedAt": "2026-12-19T12:29:48"
      },
      {
        "id": 23074,
        "testId": "TC-TR-VIS-API-009",
        "title": "чотири комбінації custom/dictionary/mixed, приховані назви, точні текстові snapshots без ID, repeated GET і незмінні довідники/залишки/переміщення.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-009",
        "executedAt": "2026-12-19T12:29:18"
      },
      {
        "id": 23075,
        "testId": "TC-TR-VIS-API-010",
        "title": "відсутні mandatory поля та невалідні вантажі відхиляються; неочікувані успіхи tracked для cleanup.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\n[missing loadingDate] \nexpected: 400\n but was: 200\nat TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)\n-- failure 2 --\n[missing loadingTime] \nexpected: 400\n but was: 200\nat TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-010",
        "executedAt": "2026-12-19T12:29:42"
      },
      {
        "id": 23076,
        "testId": "TC-TR-VIS-API-011",
        "title": "відкликання локації, replay tree/search, незалежне збереження її назви текстом.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --\nExpecting empty but was: [20282L]\nat TransportRequestVisibilityApiTest.revokedLocationDisappearsButCustomTextStillSaves(TransportRequestVisibilityApiTest.java:127)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-011",
        "executedAt": "2026-12-19T12:29:53"
      },
      {
        "id": 23077,
        "testId": "TC-TR-VIS-API-012",
        "title": "keyset q/after/size=1 та доступні/приховані аліаси.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]\nnot to contain\n  [20283L, 20284L]\nbut found\n  [20283L, 20284L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:141)\n-- failure 2 --\nExpecting UnmodifiableList:\n  []\nto contain:\n  [20282L]\nbut could not find the following element(s):\n  [20282L]\nat TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:142)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-012",
        "executedAt": "2026-12-19T12:29:49"
      },
      {
        "id": 23078,
        "testId": "TC-TR-VIS-UI-001",
        "title": "реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-001",
        "executedAt": "2026-12-19T12:33:26"
      },
      {
        "id": 23079,
        "testId": "TC-TR-VIS-UI-002",
        "title": "та сама перевірка для «Куди».",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-002",
        "executedAt": "2026-12-19T12:34:08"
      },
      {
        "id": 23080,
        "testId": "TC-TR-VIS-UI-003",
        "title": "«Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-testid^='logistics-cargo-'][data-testid$='-option-19104']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-003",
        "executedAt": "2026-12-19T12:32:24"
      },
      {
        "id": 23081,
        "testId": "TC-TR-VIS-UI-004",
        "title": "ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.",
        "status": "FAIL",
        "actualResult": "\n              [Revoked resource must disappear from cargo suggestions] \nExpecting value to be true but was false\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-004",
        "executedAt": "2026-12-19T12:32:34"
      },
      {
        "id": 23082,
        "testId": "TC-TR-VIS-UI-005",
        "title": "реальне custom введення трьох прихованих назв без підстановки атрибутів, submit та edit reload.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-005",
        "executedAt": "2026-12-19T12:33:29"
      },
      {
        "id": 23083,
        "testId": "TC-TR-VIS-UI-006",
        "title": "довідникова й змішана форма через UI, GET і повторне відкриття.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-006",
        "executedAt": "2026-12-19T12:32:49"
      },
      {
        "id": 23084,
        "testId": "TC-TR-VIS-UI-007",
        "title": "autocomplete до вибору from і після зміни відправника.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [19102L, 19104L, 19103L]\nnot to contain\n  [19104L]\nbut found\n  [19104L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)\n-- failure 2 --\nExpecting\n  [19102L, 19104L, 19103L]\nnot to contain\n  [19104L]\nbut found\n  [19104L]\nat TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:113)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-007",
        "executedAt": "2026-12-19T12:32:43"
      },
      {
        "id": 23085,
        "testId": "TC-TR-VIS-UI-008",
        "title": "reload після відкликання локації, відсутня entity-option, власний текст доступний.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-008",
        "executedAt": "2026-12-19T12:34:01"
      }
    ]
  },
  "importResponse": {
    "runId": 830,
    "matched": 22,
    "created": 22,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-TR-UI-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-009",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-VIS-API-010",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-008",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-005",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-012",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-VIS-API-011",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-006",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-007",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-VIS-UI-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-UI-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-UI-007",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-UI-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-VIS-UI-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-VIS-UI-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-VIS-UI-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-VIS-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-009",
      "executionStatus": "PASS"
    }
  ],
  "verified": true
}
```
