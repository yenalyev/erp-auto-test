# Read-only source excerpts

Forgejo backend develop SHA: `25a41c0cfa534a7bdb401910d7c49c8ff8c92573`. Working checkout was not modified.

## src/main/java/org/pm/tk/service/stock/StockLedger.java:80

```text
80:         movement.replacedHistory().forEach(operation ->
81:                 historyRepository.deleteOperationHistoryBy(source.id(), operation.name(), source.type()));
82:         if (!movement.removedHistory().isEmpty()) {
83:             historyRepository.deleteAllById(movement.removedHistory());
84:         }
85:         movement.reducedHistory().forEach(reduction -> reduce(source, reduction));
86: 
87:         Run run = new Run(movement, lock(movement.steps()));
88:         for (Step step : movement.steps()) {
89:             if (step.storage().getRelation() == StorageRelation.EXTERNAL) {
90:                 continue;
91:             }
92:             switch (step) {
93:                 case Step.Take take -> {
94:                     List<TakenAmountFromBatch> taken = run.take(take);
95:                     run.posting.took(take, taken);
96:                     run.note(take, take.note(), take.amount(), taken.stream()
97:                             .map(batch -> new BatchAmount(batch.getBatch(), batch.getAmount())).toList());
98:                 }
99:                 case Step.Put put -> {
100:                     run.put(put);
101:                     run.note(put, put.note(), put.lines().stream().map(PutLine::amount)
102:                                     .reduce(BigDecimal.ZERO, BigDecimal::add),
103:                             put.lines().stream().map(line -> new BatchAmount(line.batch(), line.amount())).toList());
104:                 }
105:                 case Step.Count count -> run.posting.counted(count, run.count(count));
106:             }
107:         }
108:         run.touched.keySet().forEach(item -> {
109:             item.setWeight(weightOf(item, run.alertsOf(item.getStorage())));
110:             events.publishEvent(new StorageItemChanged(item));
111:         });
112: 
113:         List<ResourceOperationHistory> history = new ArrayList<>(movement.history());
114:         history.addAll(run.stepHistory);
115:         history.forEach(row -> stamp(row, source, run.items));
116:         historyRepository.saveAll(history);
117:         return run.posting;
118:     }
119: 
120:     /** Storage item id → how much of it may leave the system, in one lookup for all items. */
121:     public Map<Long, BigDecimal> reconciledAmounts(Collection<StorageItem> storageItems) {
```

## src/main/java/org/pm/tk/service/stock/StockLedger.java:165

```text
165: 
166:     private static void stamp(ResourceOperationHistory row, Source source, Map<Key, StorageItem> items) {
167:         if (row.getOperationId() == null) {
168:             row.setOperationId(source.id());
169:         }
170:         if (row.getOperationSource() == null) {
171:             row.setOperationSource(source.type());
172:         }
173:         if (!Objects.equals(row.getOperationId(), source.id()) || row.getOperationSource() != source.type()) {
174:             throw new IllegalArgumentException("History row of " + row.getOperationSource() + " "
175:                     + row.getOperationId() + " posted by " + source);
176:         }
177:         StorageItem item = items.get(new Key(row.getStorage().getId(), row.getResource().getId()));
178:         if (item != null) {
179:             row.setBalanceAfter(item.getAmount());
180:         }
181:     }
182: 
```

## src/main/java/org/pm/tk/dao/FlyPointDashboardRepository.java:248

```text
248:                             LIMIT :size OFFSET :offset),
249:                         bal AS (
250:                             SELECT g.day,
251:                                    g.resource_id,
252:                                    stock_balance_at(:flyPointId, g.resource_id, g.day) AS balance_start,
253:                                    CASE WHEN g.day >= :today
254:                                             THEN COALESCE((SELECT i.amount FROM storage_item i
255:                                                            WHERE i.storage_id = :flyPointId
256:                                                              AND i.resource_id = g.resource_id), 0)
257:                                         ELSE stock_balance_at(:flyPointId, g.resource_id, g.day + 1)
258:                                        END AS balance_end
259:                             FROM grp g)
260:                         SELECT g.day,
261:                                g.resource_id,
262:                                g.resource_name,
263:                                g.unit,
264:                                g.total_in,
265:                                g.total_out,
266:                                g.total_count,
267:                                b.balance_start,
268:                                b.balance_end,
269:                                f.id,
270:                                f.date_time,
271:                                f.operation,
272:                                f.operation_source,
273:                                f.operation_id,
274:                                f.other_id,
275:                                f.other_name,
276:                                f.amount,
277:                                COALESCE(b.balance_start + (SELECT COALESCE(SUM(stock_operation_sign(h.operation) * h.amount), 0)
278:                                                            FROM resource_operation_history h
279:                                                            WHERE stock_owner_id(h.storage_id) = :flyPointId
280:                                                              AND h.resource_id = f.resource_id
281:                                                              AND (h.date_time AT TIME ZONE :zone)::date = f.day
282:                                                              AND (h.date_time, h.id) <= (f.date_time, f.id)),
283:                                         f.balance_after,
284:                                         (SELECT p.balance_after
285:                                          FROM resource_operation_history p
286:                                          WHERE p.storage_id = f.storage_id
287:                                            AND p.resource_id = f.resource_id
288:                                            AND p.balance_after IS NOT NULL
289:                                            AND (p.date_time, p.id) < (f.date_time, f.id)
290:                                          ORDER BY p.date_time DESC, p.id DESC
291:                                          LIMIT 1)) AS balance_after,
292:                                f.comment
```

## src/main/java/org/pm/tk/service/StockSnapshotCorrectionService.java:59

```text
59:                 .query((rs, _) -> new Pending(rs.getLong("id"),
60:                         rs.getObject("occurred_at", OffsetDateTime.class),
61:                         rs.getObject("posted_at", OffsetDateTime.class)))
62:                 .list();
63:         for (Pending row : pending) {
64:             LocalDate day = row.occurredAt().atZoneSameInstant(zone).toLocalDate();
65:             LocalDate lastCaptured = snapshotCron.next(row.postedAt().atZoneSameInstant(zone).toLocalDateTime())
66:                     .toLocalDate();
67:             LocalDate from = day.plusDays(1);
68:             if (from.isAfter(lastCaptured)) {
69:                 jdbc.sql("DELETE FROM storage_item_a_correction WHERE id = :id").param("id", row.id()).update();
70:             } else {
71:                 jdbc.sql("""
72:                                 UPDATE storage_item_a_correction
73:                                 SET business_day = :day, from_date = :from, to_date = :to
74:                                 WHERE id = :id
75:                                 """)
76:                         .param("day", Date.valueOf(day))
77:                         .param("from", Date.valueOf(from))
78:                         .param("to", Date.valueOf(lastCaptured))
79:                         .param("id", row.id())
80:                         .update();
81:             }
```

## src/main/resources/db/migration/V238__storage_item_a_correction.sql:86

```text
86: CREATE OR REPLACE FUNCTION stock_balance_at(p_storage bigint, p_resource bigint, p_day date) RETURNS numeric
87:     LANGUAGE sql STABLE AS
88: $$
89: SELECT CASE WHEN s.amount IS NULL AND k.n = 0 THEN NULL ELSE COALESCE(s.amount, 0) + k.delta END
90: FROM (SELECT (SELECT a.amount
91:               FROM storage_item_a a
92:               WHERE a.storage_id = p_storage
93:                 AND a.resource_id = p_resource
94:                 AND p_day BETWEEN a.from_date AND a.to_date
95:               ORDER BY a.to_date DESC
96:               LIMIT 1) AS amount) s,
97:      (SELECT COUNT(*) AS n, COALESCE(SUM(c.delta), 0) AS delta
98:       FROM storage_item_a_correction c
99:       WHERE c.storage_id = p_storage
100:         AND c.resource_id = p_resource
101:         AND c.from_date IS NOT NULL
102:         AND p_day BETWEEN c.from_date AND c.to_date) k
103: $$;
```
