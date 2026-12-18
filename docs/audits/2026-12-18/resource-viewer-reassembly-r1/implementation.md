# Implementation evidence — fetched Forgejo develop

## src/main/java/org/pm/tk/facade/resourceviewer/ResourceViewerFacade.java

Revision: `41461522cb11667fa744c573a758236cb00ed688`.

149:
150:                     Cell amountCell = row.createCell(6);
151:                     if (ingredient.getTotallyUsage() != null) {
152:                         amountCell.setCellValue(wholeItems(ingredient).doubleValue());
153:                     }
154:
155:                     row.createCell(7).setCellValue(ingredient.getUnit());
156:                     row.createCell(8).setCellValue(resource.getInvoiceNumber() != null ? resource.getInvoiceNumber() : "");
157:
158:                     String statusLabel = resource.getState() == RelocationState.CREATED ? "В дорозі" : "Видано";
159:                     row.createCell(9).setCellValue(statusLabel);
160:
161:                     // Without this the grouped export is simply shorter than an ungrouped one of the
162:                     // same filter, with nothing saying which components were folded in and where.
163:                     row.createCell(10).setCellValue(joinGrouped(ingredient.getGroupedFrom()));

320:         return wholeItems(usage);
321:     }
322:
323:     private BigDecimal wholeItems(BigDecimal items) {
324:         return items.setScale(items.compareTo(BigDecimal.ONE) < 0 ? 5 : 0, RoundingMode.HALF_UP);
325:     }
326:
327:     private String plain(BigDecimal amount) {
328:         return amount.setScale(5, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
329:     }
330:
331:     /**
332:      * Picked invoices name the relocations themselves, so the senders, the receivers and the period are
333:      * dropped, the configured sender scope included: a picked invoice is shown wherever it was sent from.
334:      */

## src/pages/resource-viewer/ResourceRelocationViewPage.tsx

Revision: `b90c0cc03f435b5cc2f157b9a776ca33ce32eb76`.

204:  * item keeps five decimals, so it is neither lost nor shown as a whole item. Rounding up instead would add
205:  * one item to each share of one batch.
206:  */
207: const wholeItems = (amount: number, parts?: DisassembledPartResponse[]) => {
208:   if (!parts?.length) {
209:     return amount;
210:   }
211:   return amount >= 1 ? Math.round(amount) : Math.round(amount * 1e5) / 1e5;
212: };
213:
214: /**
215:  * The used parts of an item taken apart, one line each under the item. When the goods hold more of a part
216:  * than came out of the item, the whole is named, so the rest is not taken for missing. A part taken apart
217:  * too (a layer out of a cake) is counted by its own parts, which go one step further in. The summary keeps
218:  * such items unrounded, as it does the item above them.

219:  */
220: function PartLines({
221:   parts,
222:   depth = 1,

## src/main/java/org/pm/tk/service/resourceviewer/BatchWalk.java

Revision: `41461522cb11667fa744c573a758236cb00ed688`.

356:     /**
357:      * The regular batches a disassembled component batch stands for. Each item batch it came out of is
358:      * looked up in its production record, and the component's input line there gives the batches, split
359:      * by their amounts. Only the first level of the item's recipe is searched. Where the record is missing
360:      * or has no line for the component, that part gets a {@code null} batch: an unknown batch, scaled with
361:      * the known part at the relocated level and resolved by the tech map below it. Several disassemblies
362:      * filed under one shared batch are blended by how much each yielded. A legacy batch (named per resource
363:      * before the registry) can also hold production of the same name; that part stays on the batch itself,
364:      * weighted by the amount produced, and is exploded by its own recipe. A component batch reached again
365:      * while it is being resolved (a cycle) counts as its own produced part when it has one, and otherwise
366:      * falls back like an unknown batch. What a cycle gives depends on where the resolving started, so such a
367:      * result is not kept for other batches: each batch in a cycle is resolved starting from itself.
368:      * <p>Every share is final: either not disassembled at all, or the produced part of this batch, so the
369:      * explosion goes straight to the recipe or the tech map for it.
370:      */

371:     private DisassembledBatch resolveDisassembled(BatchKey key, Walk walk) {
372:         DisassembledBatch done = resolved.get(key);
373:         if (done != null) {
374:             return done;
375:         }
376:         int frame = walk.stack.size();
377:         int outerCycleFrom = walk.cycleFrom;
378:         walk.cycleFrom = Integer.MAX_VALUE;
379:         walk.stack.add(key);
380:         Map<UUID, BigDecimal> byBatch = new HashMap<>();
381:         Set<Long> itemIds = new HashSet<>();
382:         Map<BatchKey, DisassembledBatch> itemSides = new HashMap<>();

## src/main/java/org/pm/tk/service/resourceviewer/ItemExplosion.java

Revision: `41461522cb11667fa744c573a758236cb00ed688`.

149:         linkTakenApart(null, item.resourceId(), disassembled);
150:         takeParts(item.resourceId(), batch.batchId(), batch.amount(), disassembled, movedParts);
151:         List<BatchQty> regular = new ArrayList<>();
152:         for (BatchShare share : disassembled.shares()) {
153:             regular.add(new BatchQty(share.batchId(), batch.amount().multiply(share.share())));
154:         }
155:         return regular;
156:     }
157:
158:     /**
159:      * Adds each input of a resource at its share of the given usage and goes down into it. The path holds the
160:      * resources on the way down from the relocated item, one per level, so a resource made of itself stops there.
161:      */
162:     private void expandInputs(Long resourceId, List<ConsumedBatch> inputs, BigDecimal usage, Set<Long> path,
163:                               Instant referenceDate, RunTrail trail) {

184:             expandMade(resourceId, batchId, usage, path, referenceDate, trail);
185:             return;
186:         }
187:         // Taken out of an item: the same component, made the way its batches inside the item were. The
188:         // shares are final (see BatchWalk#resolveDisassembled), so they skip the disassembly check.
189:         consumption.tookApart(disassembled.itemIds());
190:         linkTakenApart(parentResourceId, resourceId, disassembled);
191:         takeParts(resourceId, batchId, usage, disassembled, consumption.parts());
192:         for (BatchShare share : disassembled.shares()) {
193:             expandMade(resourceId, share.batchId(), usage.multiply(share.share()), path, referenceDate, trail);
194:         }
195:     }
196:
197:     /**
198:      * Explodes a batch by its production record: authoritative, it follows the batches the producing process

199:      * actually consumed. A batch with none (raw/purchased or legacy) falls back to the tech map.
200:      */
201:     private void expandMade(Long resourceId, UUID batchId, BigDecimal usage, Set<Long> path, Instant referenceDate,
202:                             RunTrail trail) {
203:         ProducedRecipe actual = trace.recipeOf(resourceId, batchId);
