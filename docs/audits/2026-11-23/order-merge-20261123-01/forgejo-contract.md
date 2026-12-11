# Контракт реалізації з Forgejo develop
Це докази реалізації; погоджені очікування не переписуються під ці обмеження.

## tk/src/main/java/org/pm/tk/controller/OrderController.java:127
```

    @PostMapping
    @PreAuthorize("hasPermission(#request.storageId, 'order', 'create')")
    @AuditAction(action = AuditActionType.CREATE, entity = AuditEntity.ORDER)
    public OrderResponse create(@RequestBody OrderRequest request) {
        orderValidator.validateCreate(request);
        return orderFacade.create(request);
    }

    @PostMapping("/merge")
    @PreAuthorize("hasPermission(#request.storageId, 'order', 'manage')")
    @AuditAction(action = AuditActionType.CREATE, entity = AuditEntity.ORDER)
    public OrderResponse merge(@RequestBody MergeOrdersRequest request) {
        orderValidator.validateMerge(request);
        return orderFacade.merge(request);
    }

```

## tk/src/main/java/org/pm/tk/controller/validator/OrderValidator.java:216
```
    public void validateMerge(MergeOrdersRequest request) {
        Map<String, List<String>> errors = new HashMap<>();
        Set<Long> ids = request.getOrderIds() == null ? Set.of() : request.getOrderIds().stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        if (ids.size() < 2) {
            updateErrorMap(ORDER_IDS_FIELD, MERGE_TOO_FEW_CODE, errors);
            checkErrors(errors);
        }
        List<Order> orders = orderService.getAllById(ids);
        if (orders.size() != ids.size()) {
            Set<Long> found = orders.stream().map(Order::getId).collect(Collectors.toSet());
            ids.stream().filter(id -> !found.contains(id)).sorted().forEach(id ->
                    updateErrorMap(ORDER_IDS_FIELD, ID_INVALID_CODE, new Object[]{String.valueOf(id)}, errors));
            checkErrors(errors);
        }
        if (orders.stream().anyMatch(order -> order.getState() != OrderState.NEW)) {
            updateErrorMap(ORDER_IDS_FIELD, MERGE_NOT_NEW_CODE, errors);
        }
        if (orders.stream().anyMatch(order -> !order.getStorage().getId().equals(request.getStorageId()))) {
            updateErrorMap(ORDER_IDS_FIELD, MERGE_DIFFERENT_REQUESTERS_CODE, errors);
        }
        if (orders.stream().map(order -> order.getDestinationStorage() == null
                ? null : order.getDestinationStorage().getId()).distinct().count() > 1) {
            updateErrorMap(ORDER_IDS_FIELD, MERGE_DIFFERENT_DESTINATIONS_CODE, errors);
        }
        checkErrors(errors);
    }

```

## tk/src/main/java/org/pm/tk/facade/OrderFacade.java:322
```
    public OrderResponse merge(MergeOrdersRequest request) {
        List<Order> sources = orderService.getAllByIdForUpdate(request.getOrderIds().stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toSet()));
        List<Long> movedCommentIds = sources.stream()
                .flatMap(source -> source.getComments().stream())
                .map(OrderComment::getId)
                .toList();
        String who = currentUserName();

        Order merged = Order.builder()
                .storage(sources.getFirst().getStorage())
                .destinationStorage(sources.getFirst().getDestinationStorage())
                .needBy(sources.stream().map(Order::getNeedBy).filter(Objects::nonNull)
                        .min(Comparator.naturalOrder()).orElse(null))
                .state(OrderState.NEW)
                .build();
        Map<Long, OrderLine> lines = new LinkedHashMap<>();
        sources.stream().flatMap(source -> source.getLines().stream()).forEach(line -> lines.merge(
                line.getResource().getId(),
                OrderLine.builder().order(merged).resource(line.getResource()).quantity(line.getQuantity()).build(),
                (summed, next) -> summed.toBuilder().quantity(summed.getQuantity().add(next.getQuantity())).build()));
        merged.getLines().addAll(lines.values());
        merged.setOriginalOrder(OrderRequest.builder()
                .storageId(merged.getStorage().getId())
                .destinationFlyPointId(merged.getDestinationStorage() == null
                        ? null : merged.getDestinationStorage().getId())
                .needBy(merged.getNeedBy())
                .lines(merged.getLines().stream()
                        .map(line -> new OrderLineRequest(line.getResource().getId(), line.getQuantity()))
                        .toList())
                .build());
        orderService.addSystemComment(merged, messages.get("order.merge.created", sources.stream()
                .map(source -> "#" + source.getId())
                .collect(Collectors.joining(", ")), who));
        Order saved = orderService.save(merged);

        commentReadService.carryOver(sources, saved.getId());
        sources.forEach(source -> {
            orderService.addSystemComment(source,
                    messages.get("order.merge.mergedInto", String.valueOf(saved.getId()), who));
            orderService.setState(source, OrderState.MERGED);
        });
        orderService.moveComments(movedCommentIds, saved.getId());
        return getById(saved.getId());
    }

```

## tk-ui/src/pages/orders/OrderListPage.tsx:130
```
  const [notTakenOnly, setNotTakenOnly] = useState(false);
  const [selectedOrders, setSelectedOrders] = useState<Map<number, OrderResponse>>(new Map());
  const [mergeConfirmOpen, setMergeConfirmOpen] = useState(false);

  const canMerge = (order: OrderResponse) =>
    order.state === OrderState.NEW &&
    hasScopedPermission(permissions, ENTITIES.ORDER, String(order.storage.id), OPTIONS.MANAGE);

  const toggleSelected = (order: OrderResponse, checked: boolean) => {
    setSelectedOrders((current) => {
      const next = new Map(current);
```
