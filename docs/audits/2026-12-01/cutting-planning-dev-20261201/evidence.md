# Докази прогону

## Планування і UI

- [TC-TM-CUT-UI-001 — фільтр карт розкрою](evidence/cutting-filter.png).
- [TC-TM-CUT-UI-001 — один вхід і два виходи](evidence/cutting-form.png).
- [Excel плану розкрою](evidence/cutting-plan.xlsx).
- [TC-TM-CUT-UI-002 — карта і швидкість у підсумку операції](evidence/operation-wizard.png).
- [План розкрою після розрахунку](evidence/solved-plan.md).

## Ізоляція та очищення

- Multi-output cleanup — `marker=tm-mo-78684f1b, failures=[]`.
- Multi-output cleanup — `marker=tm-mo-9628ef62, failures=[]`.
- Multi-output cleanup — `marker=tm-mo-a61abc6d, failures=[]`.
- Multi-output cleanup — `marker=tm-mo-a65349a1, failures=[]`.
- Multi-output cleanup — `marker=tm-mo-c988f1cc, failures=[]`.
- Multi-output cleanup — `marker=tm-mo-cfbead80, failures=[]`.
- Multi-output cleanup — `marker=tm-mo-f55398bb, failures=[]`.
- Очищення планування — `location=14668 plan=null operations=[169] equipment=3273 shift=null employee=null failures=[]`.
- Очищення планування — `location=14678 plan=10 operations=[170, 171] equipment=3274 shift=356 employee=399 failures=[]`.
- Перекриття запусків solver — `A=96316977539700..96317569804100 HTTP 400, B=96316977519900..96317466743000 HTTP 200`.

## Повторна відповідь після видалення виготовлення

```text
HTTP 500
Something went wrong
```
