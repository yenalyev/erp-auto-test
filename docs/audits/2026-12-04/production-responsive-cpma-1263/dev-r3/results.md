# TestNG і докази — dev-r3

Підсумок TestNG `{'ignored': '0', 'total': '3', 'passed': '1', 'failed': '2', 'skipped': '0'}`.

- `disassembleAdaptsWithoutHorizontalScroll` — FAIL.

```text
Multiple Failures (2 failures)
-- failure 1 --
[Горизонтальне переповнення на 769 px] 
Expecting empty but was: ["DIV: scrollWidth=568, clientWidth=497",
    "DIV: scrollWidth=580, clientWidth=521",
    "DIV: scrollWidth=580, clientWidth=521",
    "DIV: scrollWidth=580, clientWidth=521",
    "sidebar-inset: scrollWidth=580, clientWidth=521",
    "sidebar-wrapper: scrollWidth=828, clientWidth=769",
    "DIV: scrollWidth=828, clientWidth=769",
    "BODY: scrollWidth=828, clientWidth=769",
    "HTML: scrollWidth=828, clientWidth=769",
    "BUTTON Експорт в Excel: right=828, limit=769, left=669, limit=0"]
at ProductionResponsiveUiTest.lambda$verifyJournal$3(ProductionResponsiveUiTest.java:132)
-- failure 2 --
[Горизонтальне переповнення на 768 px] 
Expecting empty but was: ["DIV: scrollWidth=568, clientWidth=496",
    "DIV: scrollWidth=580, clientWidth=520",
    "DIV: scrollWidth=580, clientWidth=520",
    "DIV: scrollWidth=580, clientWidth=520",
    "sidebar-inset: scrollWidth=580, clientWidth=520",
    "sidebar-wrapper: scrollWidth=828, clientWidth=768",
    "DIV: scrollWidth=828, clientWidth=768",
    "BODY: scrollWidth=828, clientWidth=768",
    "HTML: scrollWidth=828, clientWidth=768",
    "BUTTON Експорт в Excel: right=828, limit=768, left=669, limit=0"]
at ProductionResponsiveUiTest.lambda$verifyJournal$3(ProductionResponsiveUiTest.java:132)
```

- `nonSeriesAdaptsWithoutHorizontalScroll` — PASS.
- `productionAdaptsWithoutHorizontalScroll` — FAIL.

```text
Multiple Failures (2 failures)
-- failure 1 --
[Горизонтальне переповнення на 769 px] 
Expecting empty but was: ["DIV: scrollWidth=568, clientWidth=497",
    "DIV: scrollWidth=580, clientWidth=521",
    "DIV: scrollWidth=580, clientWidth=521",
    "DIV: scrollWidth=580, clientWidth=521",
    "sidebar-inset: scrollWidth=580, clientWidth=521",
    "sidebar-wrapper: scrollWidth=828, clientWidth=769",
    "DIV: scrollWidth=828, clientWidth=769",
    "BODY: scrollWidth=828, clientWidth=769",
    "HTML: scrollWidth=828, clientWidth=769",
    "BUTTON Експорт в Excel: right=828, limit=769, left=669, limit=0"]
at ProductionResponsiveUiTest.lambda$verifyJournal$3(ProductionResponsiveUiTest.java:132)
-- failure 2 --
[Горизонтальне переповнення на 768 px] 
Expecting empty but was: ["DIV: scrollWidth=568, clientWidth=496",
    "DIV: scrollWidth=580, clientWidth=520",
    "DIV: scrollWidth=580, clientWidth=520",
    "DIV: scrollWidth=580, clientWidth=520",
    "sidebar-inset: scrollWidth=580, clientWidth=520",
    "sidebar-wrapper: scrollWidth=828, clientWidth=768",
    "DIV: scrollWidth=828, clientWidth=768",
    "BODY: scrollWidth=828, clientWidth=768",
    "HTML: scrollWidth=828, clientWidth=768",
    "BUTTON Експорт в Excel: right=828, limit=768, left=669, limit=0"]
at ProductionResponsiveUiTest.lambda$verifyJournal$3(ProductionResponsiveUiTest.java:132)
```

- `cleanupResponsiveData` — PASS.

## TC-MFG-RESP-UI-002

```text
width=2048; headers=[Дата, Локація, Ресурс для розбору, Об'єм, Тех. карта, Номер партії, Зміна, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1920; headers=[Дата, Локація Зміна, Ресурс для розбору, Об'єм, Тех. карта, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1919; headers=[Дата, Локація Зміна, Ресурс для розбору, Об'єм, Тех. карта, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1440; headers=[Дата, Локація Зміна, Ресурс для розбору, Об'єм, Тех. карта, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1024; headers=[]; overflow=[]; navigation=scrollWidth=956, clientWidth=712, overflow-x=auto
width=1023; headers=[]; overflow=[]; navigation=scrollWidth=956, clientWidth=711, overflow-x=auto
width=769; headers=[]; overflow=[DIV: scrollWidth=568, clientWidth=497, DIV: scrollWidth=580, clientWidth=521, DIV: scrollWidth=580, clientWidth=521, DIV: scrollWidth=580, clientWidth=521, sidebar-inset: scrollWidth=580, clientWidth=521, sidebar-wrapper: scrollWidth=828, clientWidth=769, DIV: scrollWidth=828, clientWidth=769, BODY: scrollWidth=828, clientWidth=769, HTML: scrollWidth=828, clientWidth=769, BUTTON Експорт в Excel: right=828, limit=769, left=669, limit=0]; navigation=scrollWidth=956, clientWidth=457, overflow-x=auto
width=768; headers=[]; overflow=[DIV: scrollWidth=568, clientWidth=496, DIV: scrollWidth=580, clientWidth=520, DIV: scrollWidth=580, clientWidth=520, DIV: scrollWidth=580, clientWidth=520, sidebar-inset: scrollWidth=580, clientWidth=520, sidebar-wrapper: scrollWidth=828, clientWidth=768, DIV: scrollWidth=828, clientWidth=768, BODY: scrollWidth=828, clientWidth=768, HTML: scrollWidth=828, clientWidth=768, BUTTON Експорт в Excel: right=828, limit=768, left=669, limit=0]; navigation=scrollWidth=956, clientWidth=456, overflow-x=auto
width=767; headers=[]; overflow=[]; navigation=scrollWidth=980, clientWidth=735, overflow-x=auto
width=375; headers=[]; overflow=[]; navigation=scrollWidth=980, clientWidth=343, overflow-x=auto
width=2048; headers=[Дата, Локація, Ресурс для розбору, Об'єм, Тех. карта, Номер партії, Зміна, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=375; headers=[]; overflow=[]; navigation=scrollWidth=980, clientWidth=343, overflow-x=auto
```

[1440](TC-MFG-RESP-UI-002-1440.png) · [2048](TC-MFG-RESP-UI-002-2048.png) · [375](TC-MFG-RESP-UI-002-375.png) · [767](TC-MFG-RESP-UI-002-767.png) · [768](TC-MFG-RESP-UI-002-768.png) · [769](TC-MFG-RESP-UI-002-769.png) · [edit-375](TC-MFG-RESP-UI-002-edit-375.png)

## TC-MFG-RESP-UI-003

```text
width=2048; headers=[Дата, Локація, Продукт, Об'єм, Опис, Використана сировина, Люди, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1920; headers=[Дата, Локація Люди, Продукт Опис, Об'єм, Використана сировина, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1919; headers=[Дата, Локація Люди, Продукт Опис, Об'єм, Використана сировина, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1440; headers=[Дата, Локація Люди, Продукт Опис, Об'єм, Використана сировина, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1024; headers=[]; overflow=[]; navigation=scrollWidth=956, clientWidth=712, overflow-x=auto
width=1023; headers=[]; overflow=[]; navigation=scrollWidth=956, clientWidth=711, overflow-x=auto
width=769; headers=[]; overflow=[]; navigation=scrollWidth=956, clientWidth=457, overflow-x=auto
width=768; headers=[]; overflow=[]; navigation=scrollWidth=956, clientWidth=456, overflow-x=auto
width=767; headers=[]; overflow=[]; navigation=scrollWidth=980, clientWidth=735, overflow-x=auto
width=375; headers=[]; overflow=[]; navigation=scrollWidth=980, clientWidth=343, overflow-x=auto
width=2048; headers=[Дата, Локація, Продукт, Об'єм, Опис, Використана сировина, Люди, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=375; headers=[]; overflow=[]; navigation=scrollWidth=980, clientWidth=343, overflow-x=auto
```

[1440](TC-MFG-RESP-UI-003-1440.png) · [2048](TC-MFG-RESP-UI-003-2048.png) · [375](TC-MFG-RESP-UI-003-375.png) · [767](TC-MFG-RESP-UI-003-767.png) · [768](TC-MFG-RESP-UI-003-768.png) · [769](TC-MFG-RESP-UI-003-769.png) · [edit-375](TC-MFG-RESP-UI-003-edit-375.png)

## TC-MFG-RESP-UI-001

```text
width=2048; headers=[Дата, Локація, Продукт, Об'єм, Тех. карта, Номер партії, Зміна, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1920; headers=[Дата, Локація Зміна, Продукт, Об'єм, Тех. карта, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1919; headers=[Дата, Локація Зміна, Продукт, Об'єм, Тех. карта, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1440; headers=[Дата, Локація Зміна, Продукт, Об'єм, Тех. карта, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=1024; headers=[]; overflow=[]; navigation=scrollWidth=956, clientWidth=712, overflow-x=auto
width=1023; headers=[]; overflow=[]; navigation=scrollWidth=956, clientWidth=711, overflow-x=auto
width=769; headers=[]; overflow=[DIV: scrollWidth=568, clientWidth=497, DIV: scrollWidth=580, clientWidth=521, DIV: scrollWidth=580, clientWidth=521, DIV: scrollWidth=580, clientWidth=521, sidebar-inset: scrollWidth=580, clientWidth=521, sidebar-wrapper: scrollWidth=828, clientWidth=769, DIV: scrollWidth=828, clientWidth=769, BODY: scrollWidth=828, clientWidth=769, HTML: scrollWidth=828, clientWidth=769, BUTTON Експорт в Excel: right=828, limit=769, left=669, limit=0]; navigation=scrollWidth=956, clientWidth=457, overflow-x=auto
width=768; headers=[]; overflow=[DIV: scrollWidth=568, clientWidth=496, DIV: scrollWidth=580, clientWidth=520, DIV: scrollWidth=580, clientWidth=520, DIV: scrollWidth=580, clientWidth=520, sidebar-inset: scrollWidth=580, clientWidth=520, sidebar-wrapper: scrollWidth=828, clientWidth=768, DIV: scrollWidth=828, clientWidth=768, BODY: scrollWidth=828, clientWidth=768, HTML: scrollWidth=828, clientWidth=768, BUTTON Експорт в Excel: right=828, limit=768, left=669, limit=0]; navigation=scrollWidth=956, clientWidth=456, overflow-x=auto
width=767; headers=[]; overflow=[]; navigation=scrollWidth=980, clientWidth=735, overflow-x=auto
width=375; headers=[]; overflow=[]; navigation=scrollWidth=980, clientWidth=343, overflow-x=auto
width=2048; headers=[Дата, Локація, Продукт, Об'єм, Тех. карта, Номер партії, Зміна, Примітки, Дії]; overflow=[]; navigation=scrollWidth=956, clientWidth=956, overflow-x=auto
width=375; headers=[]; overflow=[]; navigation=scrollWidth=980, clientWidth=343, overflow-x=auto
```

[1440](TC-MFG-RESP-UI-001-1440.png) · [2048](TC-MFG-RESP-UI-001-2048.png) · [375](TC-MFG-RESP-UI-001-375.png) · [767](TC-MFG-RESP-UI-001-767.png) · [768](TC-MFG-RESP-UI-001-768.png) · [769](TC-MFG-RESP-UI-001-769.png) · [edit-375](TC-MFG-RESP-UI-001-edit-375.png)

Підтвердження cleanup `locations=[14980, 14979]; errors=0`.
