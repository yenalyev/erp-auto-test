# Кодова локалізація

Це прочитані ревізії Forgejo, а не підтвердження deployment SHA. Продуктовий код не змінювався.

## tk@48977b6f5e98b08b08b4cf519620d2b909bd621e

`src/main/java/org/pm/tk/dao/FlyPointDashboardRepository.java:250`

```text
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
293:                         FROM grp g
294:                                  JOIN bal b ON b.day = g.day AND b.resource_id = g.resource_id
295:                                  JOIN filtered f ON f.day = g.day AND f.resource_id = g.resource_id
296:                         ORDER BY %2$s, %3$s
297:                         """.formatted(order.group(""), order.group("g."), order.row("f.")))
298:                 .param("flyPointId", flyPointId)
```

## tk@48977b6f5e98b08b08b4cf519620d2b909bd621e

`src/main/resources/db/migration/V238__storage_item_a_correction.sql:85`

```text
85: -- NULL, якщо немає ні знімка, ні поправки.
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

## tk-ui@335bff491f56eab2289d298c5027e88ec0e4d332

`src/pages/fly-point/detail/OperationHistoryTab.tsx:126`

```text
126:   {
127:     id: 'dateTime',
128:     header: 'Дата',
129:     meta: { className: 'w-32' },
130:     cell: ({ row }) => (
131:       <span className="whitespace-nowrap">{format(parseISO(row.original.date), 'dd.MM.yyyy')}</span>
132:     ),
133:   },
134:   {
135:     id: 'resource',
136:     header: 'Ресурс',
137:     cell: ({ row }) => (
138:       <span className="font-medium break-words whitespace-normal">
139:         {row.original.resource.name}
140:       </span>
141:     ),
142:   },
143:   {
144:     id: 'balanceStart',
145:     header: 'Залишок на початок',
146:     enableSorting: false,
147:     meta: { className: 'w-40 text-right' },
148:     cell: ({ row }) => balanceCell(row.original.balanceStart, row.original.unit),
```

## tk-ui@335bff491f56eab2289d298c5027e88ec0e4d332

`src/components/ui/data-table.tsx:213`

```text
213:                   className={colClassName}
214:                   style={hasExplicitSize ? { width: header.getSize() } : undefined}
215:                 >
216:                   {header.isPlaceholder ? null : header.column.getCanSort() ? (
217:                     <Button
218:                       variant="ghost"
219:                       className="-ml-3 h-8 gap-1 px-3 font-medium w-full justify-between"
220:                       onClick={header.column.getToggleSortingHandler()}
221:                     >
222:                       {flexRender(header.column.columnDef.header, header.getContext())}
223:                       {sorted === 'asc' ? (
224:                         <ChevronUpIcon className="size-3.5 opacity-80" />
225:                       ) : sorted === 'desc' ? (
226:                         <ChevronDownIcon className="size-3.5 opacity-80" />
227:                       ) : (
228:                         <ChevronsUpDownIcon className="size-3.5 opacity-40" />
229:                       )}
230:                     </Button>
231:                   ) : (
232:                     flexRender(header.column.columnDef.header, header.getContext())
233:                   )}
234:                 </TableHead>
```
