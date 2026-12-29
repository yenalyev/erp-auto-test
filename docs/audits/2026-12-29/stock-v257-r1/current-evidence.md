# Контрольні значення на dev за 29.12.2026

[Висновки та методика](current-causes.md)

## Історія та експорт

У кожному рядку вказані дата, ID складу / ID ресурсу, розрахунок за рухами, значення API історії та список кількостей із XLSX за назвами складу й ресурсу. SUMMARY рахує пари, а не кількість рядків.

Для 2523 / 541 на 28.12 назва складу збігається з назвою 3422. У БД за ID 2523 є два нулі (10632, 14780), 54 належить 3422 (16675). Отже, у 2523 справді є дубль, а третій рядок належить іншому складу.

~~~text
CHECK 2026-11-01 10/320 expected=1.00000 history=0.00000 XLSX=[1.0, 0.0]
CHECK 2026-11-01 10/450 expected=3624.00000 history=0.00000 XLSX=[0.0, 3624.0]
CHECK 2026-11-01 10/1659 expected=189.00000 history=184.00000 XLSX=[184.0]
CHECK 2026-11-01 14/3472 expected=1764.76200 history=471.26200 XLSX=[471.262]
CHECK 2026-11-01 163/537 expected=7064.94942 history=0.00000 XLSX=[0.0, 7064.94942]
CHECK 2026-11-01 163/539 expected=12334.48244 history=12319.27244 XLSX=[12319.27244]
CHECK 2026-11-01 163/1216 expected=4566.50799 history=4490.60799 XLSX=[4490.60799]
CHECK 2026-11-01 2260/725 expected=10.00000 history=5.00000 XLSX=[5.0]
CHECK 2026-11-01 2260/837 expected=10.00000 history=5.00000 XLSX=[5.0]
CHECK 2026-11-01 2330/657 expected=181.00000 history=208.00000 XLSX=[208.0]
CHECK 2026-11-01 2330/725 expected=86.00000 history=96.00000 XLSX=[96.0]
CHECK 2026-11-01 2330/837 expected=100.00000 history=115.00000 XLSX=[115.0]
CHECK 2026-11-01 2330/1015 expected=115.00000 history=165.00000 XLSX=[165.0]
SUMMARY 2026-11-01 pairs=13 duplicates=3 historyWrong=13 missingXlsx=0 xlsxWrongOrNotUnique=13
CHECK 2026-12-25 2189/171 expected=33.00000 history=33.00000 XLSX=[33.0]
CHECK 2026-12-25 2189/281 expected=91.00000 history=91.00000 XLSX=[91.0]
CHECK 2026-12-25 2189/327 expected=1493.00000 history=1493.00000 XLSX=[1493.0]
CHECK 2026-12-25 2189/387 expected=199.00000 history=199.00000 XLSX=[199.0]
CHECK 2026-12-25 2189/389 expected=70.00000 history=70.00000 XLSX=[70.0]
CHECK 2026-12-25 2189/450 expected=457.00000 history=457.00000 XLSX=[457.0]
CHECK 2026-12-25 2189/461 expected=16.00000 history=16.00000 XLSX=[16.0]
CHECK 2026-12-25 2189/562 expected=394.00000 history=394.00000 XLSX=[394.0]
CHECK 2026-12-25 2189/564 expected=463.00000 history=463.00000 XLSX=[463.0]
CHECK 2026-12-25 2189/576 expected=545.00000 history=545.00000 XLSX=[545.0]
CHECK 2026-12-25 2189/632 expected=100.00000 history=100.00000 XLSX=[100.0]
CHECK 2026-12-25 2189/651 expected=215.00000 history=215.00000 XLSX=[215.0]
CHECK 2026-12-25 2189/663 expected=150.00000 history=150.00000 XLSX=[150.0]
CHECK 2026-12-25 2189/666 expected=20.00000 history=20.00000 XLSX=[20.0]
CHECK 2026-12-25 2189/770 expected=63.00000 history=63.00000 XLSX=[63.0]
CHECK 2026-12-25 2189/964 expected=76.00000 history=76.00000 XLSX=[76.0]
CHECK 2026-12-25 2189/1004 expected=40.00000 history=40.00000 XLSX=[40.0]
CHECK 2026-12-25 2189/1069 expected=30.00000 history=30.00000 XLSX=[30.0]
CHECK 2026-12-25 2189/1182 expected=20.00000 history=20.00000 XLSX=[20.0]
CHECK 2026-12-25 2189/1577 expected=6.00000 history=6.00000 XLSX=[6.0]
CHECK 2026-12-25 2189/1658 expected=24.00000 history=24.00000 XLSX=[24.0]
CHECK 2026-12-25 2189/1659 expected=48.00000 history=48.00000 XLSX=[48.0]
CHECK 2026-12-25 2189/1744 expected=594.00000 history=594.00000 XLSX=[594.0]
CHECK 2026-12-25 2189/3127 expected=74.00000 history=74.00000 XLSX=[74.0]
CHECK 2026-12-25 2189/3369 expected=772.00000 history=772.00000 XLSX=[772.0]
CHECK 2026-12-25 2189/3530 expected=279.00000 history=279.00000 XLSX=[279.0]
CHECK 2026-12-25 2189/4430 expected=10.00000 history=10.00000 XLSX=[10.0]
CHECK 2026-12-25 2189/4432 expected=10.00000 history=10.00000 XLSX=[10.0]
CHECK 2026-12-25 3225/246 expected=52.00000 history=52.00000 XLSX=[52.0]
CHECK 2026-12-25 3225/247 expected=10.00000 history=10.00000 XLSX=[10.0]
CHECK 2026-12-25 3225/248 expected=60.00000 history=60.00000 XLSX=[60.0]
CHECK 2026-12-25 3225/564 expected=100.00000 history=100.00000 XLSX=[100.0]
CHECK 2026-12-25 3225/725 expected=49.00000 history=49.00000 XLSX=[49.0]
CHECK 2026-12-25 3225/837 expected=78.00000 history=78.00000 XLSX=[78.0]
CHECK 2026-12-25 3225/1744 expected=52.00000 history=52.00000 XLSX=[52.0]
CHECK 2026-12-25 3225/3554 expected=0.62500 history=0.62500 XLSX=[0.625]
CHECK 2026-12-25 3438/450 expected=51.00000 history=51.00000 XLSX=[51.0]
CHECK 2026-12-25 3438/564 expected=94.00000 history=94.00000 XLSX=[94.0]
CHECK 2026-12-25 3438/657 expected=68.00000 history=68.00000 XLSX=[68.0]
CHECK 2026-12-25 3438/1015 expected=328.00000 history=328.00000 XLSX=[328.0]
CHECK 2026-12-25 3438/1260 expected=36.00000 history=36.00000 XLSX=[36.0]
CHECK 2026-12-25 3438/3134 expected=9.00000 history=9.00000 XLSX=[9.0]
CHECK 2026-12-25 3438/3369 expected=424.00000 history=424.00000 XLSX=[424.0]
SUMMARY 2026-12-25 pairs=43 duplicates=0 historyWrong=0 missingXlsx=0 xlsxWrongOrNotUnique=0
CHECK 2026-12-28 10/215 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 10/320 expected=1.00000 history=0.00000 XLSX=[1.0, 0.0]
CHECK 2026-12-28 10/387 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 10/450 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 10/1033 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 10/1259 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 10/1260 expected=468.00000 history=0.00000 XLSX=[468.0, 0.0]
CHECK 2026-12-28 10/2746 expected=2.00000 history=0.00000 XLSX=[0.0, 2.0]
CHECK 2026-12-28 10/2841 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 10/3178 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 15/554 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 15/3241 expected=9.00000 history=0.00000 XLSX=[9.0, 0.0]
CHECK 2026-12-28 15/3283 expected=5.00000 history=5.00000 XLSX=[0.0, 5.0]
CHECK 2026-12-28 23/1059 expected=54.00000 history=54.00000 XLSX=[0.0, 54.0]
CHECK 2026-12-28 23/1868 expected=31.00000 history=31.00000 XLSX=[31.0, 0.0]
CHECK 2026-12-28 23/3073 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 23/3268 expected=10.00000 history=0.00000 XLSX=[10.0, 0.0]
CHECK 2026-12-28 147/1260 expected=1212.00000 history=1212.00000 XLSX=[1212.0, 0.0]
CHECK 2026-12-28 147/1577 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 147/2028 expected=84.00000 history=0.00000 XLSX=[0.0, 84.0]
CHECK 2026-12-28 163/537 expected=6087.74067 history=0.00000 XLSX=[0.0, 6087.74067]
CHECK 2026-12-28 477/3007 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 2150/125 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 2150/406 expected=2.00000 history=0.00000 XLSX=[2.0, 0.0]
CHECK 2026-12-28 2150/578 expected=3.00000 history=0.00000 XLSX=[0.0, 3.0]
CHECK 2026-12-28 2150/661 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 2150/695 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 2150/759 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 2150/998 expected=0.00000 history=0.00000 XLSX=[0.0, 0.0]
CHECK 2026-12-28 2150/2776 expected=7.00000 history=0.00000 XLSX=[0.0, 7.0]
CHECK 2026-12-28 2150/2824 expected=11.00000 history=0.00000 XLSX=[11.0, 0.0]
CHECK 2026-12-28 2150/2954 expected=22.00000 history=0.00000 XLSX=[0.0, 22.0]
CHECK 2026-12-28 2150/2962 expected=20.00000 history=20.00000 XLSX=[0.0, 20.0]
CHECK 2026-12-28 2150/2992 expected=20.00000 history=0.00000 XLSX=[20.0, 0.0]
CHECK 2026-12-28 2150/3122 expected=7.00000 history=0.00000 XLSX=[7.0, 0.0]
CHECK 2026-12-28 2150/3130 expected=10.00000 history=10.00000 XLSX=[10.0, 0.0]
CHECK 2026-12-28 2150/3131 expected=10.00000 history=10.00000 XLSX=[10.0, 0.0]
CHECK 2026-12-28 2150/3132 expected=10.00000 history=10.00000 XLSX=[0.0, 10.0]
CHECK 2026-12-28 2150/3230 expected=48.00000 history=0.00000 XLSX=[0.0, 48.0]
CHECK 2026-12-28 2506/450 expected=19.00000 history=19.00000 XLSX=[19.0, 0.0]
CHECK 2026-12-28 2523/541 expected=0.00000 history=0.00000 XLSX=[54.0, 0.0, 0.0]
CHECK 2026-12-28 3006/562 expected=61.00000 history=61.00000 XLSX=[61.0, 0.0]
SUMMARY 2026-12-28 pairs=42 duplicates=42 historyWrong=15 missingXlsx=0 xlsxWrongOrNotUnique=42
~~~

## Запізнілі надходження після V283

Перший рядок містить кількість надходжень, пар, документів, знайдених поправок, поправок із правильними межами та крайні дати інтервалів. Далі для кожної дати вказані кількість пар, розбіжностей за рухами та перекриттів.

~~~text
45 43 4 45 45 2026-12-23 2026-12-25
2026-12-22 43 0 0
2026-12-23 43 0 0
2026-12-24 43 0 0
2026-12-25 43 0 0
2026-12-26 43 0 0
2026-12-27 43 0 0
2026-12-28 43 0 0
~~~

## Несерійне виробництво

ID складу, ID ресурсу, дата, розрахунок за рухами, залишок за функцією БД, кількість чинних знімків.

~~~text
14 522 2026-12-19 155.34300 155.34300 1
14 3233 2026-12-19 6316.00000 6316.00000 1
14 3458 2026-12-19 -70.02100 -70.02100 1
14 3472 2026-12-19 881.76030 881.76030 1
14 4270 2026-12-19 0.00000 0.00000 1
14 4316 2026-12-19 20.00000 20.00000 1
51 331 2026-12-09 330.00000 330.00000 1
51 331 2026-12-10 330.00000 330.00000 1
51 1036 2026-12-09 16.00000 16.00000 1
51 1036 2026-12-10 15.00000 15.00000 1
51 2549 2026-12-09 79.00000 79.00000 1
51 2549 2026-12-10 79.00000 79.00000 1
163 539 2026-12-17 25003.51976 25003.51976 1
163 539 2026-12-18 24913.33976 24913.33976 1
163 1157 2026-12-17 2900.22375 2900.22375 1
163 1288 2026-12-17 3024.52620 3024.52620 1
163 1288 2026-12-18 3016.07620 3016.07620 1
163 2811 2026-12-17 64.00000 64.00000 1
163 2811 2026-12-18 64.00000 64.00000 1
163 2845 2026-12-17 272.10500 272.10500 1
163 2845 2026-12-18 272.10500 272.10500 1
~~~

## Ізольована PostgreSQL 17

Спочатку показано результат повторного створення позиції. Далі для кожного сценарію вказані початкове значення, очікуване, отримане, кількість записів у черзі та підсумок.

~~~text
 active_snapshots | entries | history
------------------+---------+---------
                2 | {0,48}  |       0
(1 row)

           label            | original | expected |  actual   | queued | outcome
----------------------------+----------+----------+-----------+--------+----------
 late_receipt               |       10 |       15 |  15.00000 |      1 | OK
 late_dispatch              |       20 |       15 |  15.00000 |      1 | OK
 edit_transfer_same_amount  |       20 |       20 |  20.00000 |      2 | OK
 delete_old_production      |      100 |   115.21 | 115.21000 |      1 | OK
 reduce_old_usage           |      100 |   151.72 | 151.72000 |      3 | OK
 replace_production         |      100 |      100 | 100.00000 |      2 | OK
 delete_old_defect          |      100 |      110 |  90.00000 |      1 | MISMATCH
 increase_old_defect        |      100 |       95 | 105.00000 |      2 | MISMATCH
 delete_old_defect_writeoff |      100 |      100 | 110.00000 |      1 | MISMATCH
 edit_transfer_reduce       |      100 |      103 | 103.00000 |      2 | OK
 external                   |        0 |        0 |         0 |      0 | OK
(11 rows)

~~~
