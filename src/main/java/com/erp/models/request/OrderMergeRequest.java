package com.erp.models.request;

import java.util.List;

/** Exact deployed ordersApi.merge body. */
public record OrderMergeRequest(Long storageId, List<Long> orderIds) { }
