package org.pm.tk.controller.supplierinvoice.validator;

import org.pm.tk.controller.validator.AbstractValidator;
import org.pm.tk.dto.supplierinvoice.ReceiptInvoiceRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineItemRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoicePositionsRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceMatchRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceReasonRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceRequest;
import org.pm.tk.entity.LocationFeature;
import org.pm.tk.entity.Relocation;
import org.pm.tk.entity.Storage;
import org.pm.tk.entity.StorageKind;
import org.pm.tk.entity.StorageRelation;
import org.pm.tk.entity.supplierinvoice.SupplierInvoice;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLine;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;
import org.pm.tk.exception.ConflictException;
import org.pm.tk.exception.ForbiddenException;
import org.pm.tk.exception.NotFoundException;
import org.pm.tk.exception.ValidationException;
import org.pm.tk.security.SupplierInvoiceAuthorization;
import org.pm.tk.service.EquipmentService;
import org.pm.tk.service.RelocationService;
import org.pm.tk.service.ResourceService;
import org.pm.tk.service.StorageService;
import org.pm.tk.service.supplierinvoice.SupplierInvoiceReviewService;
import org.pm.tk.service.supplierinvoice.SupplierInvoiceService;
import org.pm.tk.service.supplierinvoice.SupplierInvoiceSuggestions;
import org.pm.tk.utils.DateTimeUtil;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class SupplierInvoiceValidator extends AbstractValidator {

    private static final String SUPPLIER_FIELD = "supplierId";
    private static final String NUMBER_FIELD = "number";
    private static final String DATE_FIELD = "documentDate";
    private static final String SERVICES_FIELD = "serviceIds";
    private static final String COMMENT_FIELD = "comment";
    private static final String LINES_FIELD = "lines";
    private static final String FILES_FIELD = "files";
    private static final String STATUS_FIELD = "status";
    private static final String SOURCE_FIELD = "sourceRelocationId";
    private static final int NUMBER_MAX_LENGTH = 255;
    private static final int COMMENT_MAX_LENGTH = 1000;
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("99999999999.99999");

    private final SupplierInvoiceService invoiceService;
    private final StorageService storageService;
    private final ResourceService resourceService;
    private final EquipmentService equipmentService;
    private final RelocationService relocationService;
    private final SupplierInvoiceAuthorization authorization;
    private final SupplierInvoiceReviewService reviewService;

    public SupplierInvoiceValidator(MessageSource messageSource, SupplierInvoiceService invoiceService,
                                    StorageService storageService, ResourceService resourceService,
                                    EquipmentService equipmentService, RelocationService relocationService,
                                    SupplierInvoiceAuthorization authorization,
                                    SupplierInvoiceReviewService reviewService) {
        super(messageSource);
        this.invoiceService = invoiceService;
        this.storageService = storageService;
        this.resourceService = resourceService;
        this.equipmentService = equipmentService;
        this.relocationService = relocationService;
        this.authorization = authorization;
        this.reviewService = reviewService;
    }

    public void validateCreate(SupplierInvoiceRequest request, List<MultipartFile> files) {
        Map<String, List<String>> errors = new HashMap<>();
        validateHeader(request, null, Set.of(), errors);
        validateLines(request.lines(), errors);
        validateSource(request, errors);
        if (request.enter()) {
            validateEnterable(request.lines() == null ? 0 : request.lines().size(), countNonEmpty(files),
                    request.sourceRelocationId() != null, errors);
        }
        checkErrors(errors);
    }

    public void validateUpdate(Long id, SupplierInvoiceRequest request) {
        SupplierInvoice invoice = invoiceService.get(id);
        requireEditable(invoice);
        if (!Objects.equals(invoice.getVersion(), request.version())) {
            throw ConflictException.byCode("common.concurrentModification");
        }
        Map<String, List<String>> errors = new HashMap<>();
        Set<Long> assigned = invoice.getServices().stream().map(Storage::getId).collect(Collectors.toSet());
        if (invoice.getStatus() == SupplierInvoiceStatus.ENTERED
                && !invoiceService.matchedByLine(List.of(id)).isEmpty()) {
            throw validation("supplierInvoice.edit.hasMatches");
        }
        validateHeader(request, id, assigned, errors);
        validateLines(request.lines(), errors);
        validateKnownLines(invoice, request.lines(), errors);
        checkErrors(errors);
    }

    public void validateDelete(Long id) {
        if (invoiceService.get(id).getStatus() != SupplierInvoiceStatus.DRAFT) {
            throw validation("supplierInvoice.delete.notDraft");
        }
    }

    public void validateEnter(Long id) {
        SupplierInvoice invoice = invoiceService.get(id);
        if (invoice.getStatus() != SupplierInvoiceStatus.DRAFT) {
            throw validation("supplierInvoice.enter.notDraft");
        }
        Map<String, List<String>> errors = new HashMap<>();
        validateEnterable(invoice.getLines().size(), invoice.getFiles().size(),
                invoice.getSourceRelocationId() != null, errors);
        checkErrors(errors);
    }

    public void validateCancel(Long id) {
        SupplierInvoice invoice = invoiceService.get(id);
        if (invoice.getStatus() == SupplierInvoiceStatus.CLOSED) {
            throw validation("supplierInvoice.cancel.closed");
        }
        if (invoice.getStatus() == SupplierInvoiceStatus.CANCELLED) {
            throw validation("supplierInvoice.cancel.notAllowed", statusName(invoice.getStatus()));
        }
    }

    public void validateCandidates(Long id, Long lineId) {
        if (lineOf(invoiceService.get(id), lineId).getKind() == SupplierInvoiceLineKind.UNKNOWN) {
            throw validation("supplierInvoice.match.unidentified");
        }
    }

    public void validateMatch(Long id, Long lineId, SupplierInvoiceMatchRequest request) {
        SupplierInvoice invoice = invoiceService.get(id);
        SupplierInvoiceLine line = lineOf(invoice, lineId);
        if (request.enter() && invoice.getStatus() == SupplierInvoiceStatus.DRAFT) {
            requireManaged(id);
            validateEnter(id);
        } else {
            requireMatchable(invoice);
        }
        if (line.getKind() == SupplierInvoiceLineKind.UNKNOWN) {
            throw validation("supplierInvoice.match.unidentified");
        }
        if (request.matches() == null || request.matches().isEmpty()) {
            throw validation("supplierInvoice.match.empty");
        }
        Set<String> seen = new HashSet<>();
        for (SupplierInvoiceMatchRequest.Entry entry : request.matches()) {
            if (entry.relocationId() == null) {
                throw validation("supplierInvoice.match.empty");
            }
            if (line.getKind() == SupplierInvoiceLineKind.EQUIPMENT) {
                if (entry.equipmentId() == null || entry.batchId() != null) {
                    throw validation("supplierInvoice.match.unitRequired");
                }
                if (entry.amount() != null && entry.amount().compareTo(BigDecimal.ONE) != 0) {
                    throw validation("supplierInvoice.match.unitAmount");
                }
            } else {
                if (entry.amount() == null || entry.amount().signum() <= 0) {
                    throw validation("supplierInvoice.match.amount.positive");
                }
                if (entry.batchId() == null || entry.equipmentId() != null) {
                    throw validation("supplierInvoice.match.batchRequired");
                }
            }
            if (!seen.add(entry.relocationId() + ":" + entry.batchId() + ":" + entry.equipmentId())) {
                throw validation("supplierInvoice.match.duplicateEntry", String.valueOf(entry.relocationId()));
            }
        }
    }

    public void validateIdentify(Long id, Long lineId, SupplierInvoiceLineItemRequest request) {
        SupplierInvoice invoice = invoiceService.get(id);
        SupplierInvoiceLine line = lineOf(invoice, lineId);
        if (invoice.getStatus() != SupplierInvoiceStatus.DRAFT && invoice.getStatus() != SupplierInvoiceStatus.ENTERED) {
            throw validation("supplierInvoice.status.notEditable", statusName(invoice.getStatus()));
        }
        if (request == null || request.kind() == null) {
            throw validation("supplierInvoice.line.kind.required");
        }
        switch (request.kind()) {
            case RESOURCE -> {
                if (request.resourceId() == null || resourceService.getById(request.resourceId()).isEmpty()) {
                    throw validation("supplierInvoice.line.resource.required");
                }
            }
            case EQUIPMENT -> {
                if (request.equipmentModelId() == null
                        || equipmentService.findModelById(request.equipmentModelId()).isEmpty()) {
                    throw validation("supplierInvoice.line.model.required");
                }
                if (line.getAmount().stripTrailingZeros().scale() > 0) {
                    throw validation("supplierInvoice.line.amount.whole");
                }
            }
            case UNKNOWN -> {
                if (line.getKind() == SupplierInvoiceLineKind.UNKNOWN) {
                    throw validation("supplierInvoice.identify.sameItem");
                }
            }
        }
        boolean same = request.kind() == line.getKind()
                && Objects.equals(request.resourceId(), line.getResource() == null ? null : line.getResource().getId())
                && Objects.equals(request.equipmentModelId(),
                line.getEquipmentModel() == null ? null : line.getEquipmentModel().getId());
        if (same) {
            throw validation("supplierInvoice.identify.sameItem");
        }
        requireUnlinkable(id, Set.of(lineId));
    }

    public void validatePositions(Long id, SupplierInvoicePositionsRequest request) {
        SupplierInvoice invoice = invoiceService.get(id);
        if (invoice.getStatus() != SupplierInvoiceStatus.ENTERED || invoice.getReopenedAt() == null) {
            throw validation("supplierInvoice.positions.notReopened");
        }
        if (!Objects.equals(invoice.getVersion(), request.version())) {
            throw ConflictException.byCode("common.concurrentModification");
        }
        List<SupplierInvoiceLineRequest> lines = request.lines() == null ? List.of() : request.lines();
        if (lines.isEmpty()) {
            throw validation("supplierInvoice.enter.noLines");
        }
        Map<Long, SupplierInvoiceLine> existing = invoice.getLines().stream()
                .collect(Collectors.toMap(SupplierInvoiceLine::getId, line -> line));
        Map<String, List<String>> errors = new HashMap<>();
        validateKnownLines(invoice, lines, errors);
        checkErrors(errors);
        validateLines(lines.stream()
                .map(line -> line.id() == null ? line : SupplierInvoiceLineRequest.of(existing.get(line.id())))
                .toList(), errors);
        checkErrors(errors);
        Set<Long> kept = lines.stream().map(SupplierInvoiceLineRequest::id).filter(Objects::nonNull)
                .collect(Collectors.toSet());
        requireUnlinkable(id, existing.keySet().stream().filter(lineId -> !kept.contains(lineId))
                .collect(Collectors.toSet()));
    }

    private void requireManaged(Long invoiceId) {
        if (!authorization.canManage(invoiceId)) {
            throw ForbiddenException.byCode("supplierInvoice.enter.forbidden");
        }
    }

    private void requireUnlinkable(Long invoiceId, Set<Long> lineIds) {
        boolean blocked = !lineIds.isEmpty() && invoiceService.matchesOf(invoiceId).stream()
                .filter(match -> lineIds.contains(match.getLine().getId()))
                .map(match -> match.getRelocation().getRecipient().getId())
                .distinct()
                .anyMatch(recipientId -> !authorization.reconciles(recipientId));
        if (blocked) {
            throw ForbiddenException.byCode("supplierInvoice.unlink.forbidden");
        }
    }

    public void validateReceiptInvoice(ReceiptInvoiceRequest request, Long supplierId, Long recipientId,
                                       List<ReceiptInvoiceRequest.ItemRef> refs) {
        if (request == null) {
            return;
        }
        if (recipientId == null || !authorization.reconciles(recipientId)) {
            throw validation("supplierInvoice.receipt.noAccess");
        }
        if (request.invoiceId() != null) {
            SupplierInvoice invoice = invoiceService.find(request.invoiceId())
                    .orElseThrow(() -> NotFoundException.byCode("supplierInvoice.receipt.invoiceNotFound"));
            if (!Objects.equals(invoice.getSupplier().getId(), supplierId)) {
                throw validation("supplierInvoice.source.supplierMismatch");
            }
            requireOpenForReceipt(invoice);
            Set<Long> lineIds = invoice.getLines().stream().map(SupplierInvoiceLine::getId).collect(Collectors.toSet());
            if (refs.stream().anyMatch(ref -> ref.lineId() != null && !lineIds.contains(ref.lineId()))) {
                throw validation("supplierInvoice.line.notFound");
            }
            return;
        }
        Optional<SupplierInvoice> existing = invoiceService.findDuplicate(supplierId, request.number(),
                request.documentDate(), null);
        if (existing.isPresent()) {
            requireOpenForReceipt(existing.get());
            return;
        }
        Map<String, List<String>> errors = new HashMap<>();
        List<SupplierInvoice> sameNumber = invoiceService.findWithNumber(supplierId, request.number(), null);
        if (!sameNumber.isEmpty()) {
            updateErrorMap(NUMBER_FIELD, "supplierInvoice.duplicateNumber",
                    new Object[]{sameNumber.getFirst().getNumber()}, errors);
        }
        SupplierInvoiceRequest header = new SupplierInvoiceRequest(supplierId, request.number(),
                request.documentDate(), null, request.serviceIds(), request.lineList(), null, true, null);
        validateHeaderFields(header, Set.of(), errors);
        validateLines(request.lineList(), errors);
        if (request.lineList().isEmpty()) {
            updateErrorMap(LINES_FIELD, "supplierInvoice.enter.noLines", errors);
        }
        if (refs.stream().anyMatch(ref -> ref.lineIndex() != null
                && (ref.lineIndex() < 0 || ref.lineIndex() >= request.lineList().size()))) {
            updateErrorMap(LINES_FIELD, "supplierInvoice.line.notFound", errors);
        }
        checkErrors(errors);
    }

    private void requireOpenForReceipt(SupplierInvoice invoice) {
        if (invoice.getStatus() != SupplierInvoiceStatus.DRAFT
                && invoice.getStatus() != SupplierInvoiceStatus.ENTERED) {
            throw validation("supplierInvoice.receipt.invoiceNotOpen", statusName(invoice.getStatus()));
        }
        if (invoice.getStatus() == SupplierInvoiceStatus.DRAFT) {
            requireManaged(invoice.getId());
            if (invoice.getLines().isEmpty()) {
                throw validation("supplierInvoice.receipt.draftEmpty");
            }
        }
    }

    public void validateUnlink(Long id, Long matchId) {
        requireMatchable(invoiceService.get(id));
    }

    private void requireMatchable(SupplierInvoice invoice) {
        if (invoice.getStatus() == SupplierInvoiceStatus.CLOSED) {
            throw validation("supplierInvoice.match.frozen");
        }
        if (invoice.getStatus() != SupplierInvoiceStatus.ENTERED) {
            throw validation("supplierInvoice.match.notEntered");
        }
    }

    private SupplierInvoiceLine lineOf(SupplierInvoice invoice, Long lineId) {
        return invoice.getLines().stream()
                .filter(line -> line.getId().equals(lineId))
                .findFirst()
                .orElseThrow(() -> NotFoundException.byCode("supplierInvoice.line.notFound"));
    }

    public void validateClose(Long id) {
        SupplierInvoice invoice = invoiceService.get(id);
        if (invoice.getStatus() != SupplierInvoiceStatus.ENTERED) {
            throw validation("supplierInvoice.close.notEntered");
        }
        if (!reviewService.isReady(invoice)) {
            throw validation("supplierInvoice.close.notReady");
        }
        if (!authorization.readsEveryLinkedReceipt(id)) {
            throw validation("supplierInvoice.close.receiptAccess");
        }
    }

    public void validateReopen(Long id, SupplierInvoiceReasonRequest request) {
        SupplierInvoice invoice = invoiceService.get(id);
        if (invoice.getStatus() != SupplierInvoiceStatus.CLOSED) {
            throw validation("supplierInvoice.reopen.notClosed");
        }
        if (request == null || request.reason() == null || request.reason().isBlank()) {
            throw validation("supplierInvoice.reopen.reasonRequired");
        }
        if (request.reason().length() > COMMENT_MAX_LENGTH) {
            throw validation("supplierInvoice.reopen.reasonTooLong", COMMENT_MAX_LENGTH);
        }
        if (!authorization.readsEveryLinkedReceipt(id)) {
            throw validation("supplierInvoice.close.receiptAccess");
        }
    }

    public void validateAddFiles(Long id, List<MultipartFile> files) {
        requireEditable(invoiceService.get(id));
        if (countNonEmpty(files) == 0) {
            throw validation("supplierInvoice.files.required");
        }
    }

    public void validateDeleteFile(Long id, Long fileId) {
        SupplierInvoice invoice = invoiceService.get(id);
        requireEditable(invoice);
        if (invoice.getFiles().stream().noneMatch(file -> file.getId().equals(fileId))) {
            throw new NotFoundException("Supplier invoice file not found: " + fileId);
        }
        if (invoice.getStatus() == SupplierInvoiceStatus.ENTERED && invoice.getFiles().size() <= 1) {
            throw validation("supplierInvoice.files.lastOfEntered");
        }
    }

    private void validateHeader(SupplierInvoiceRequest request, Long id, Set<Long> assignedServices,
                                Map<String, List<String>> errors) {
        validateHeaderFields(request, assignedServices, errors);
        validateDuplicate(request, id, errors);
    }

    private void validateHeaderFields(SupplierInvoiceRequest request, Set<Long> assignedServices,
                                      Map<String, List<String>> errors) {
        if (request.supplierId() == null) {
            updateErrorMap(SUPPLIER_FIELD, "supplierInvoice.supplier.required", errors);
        } else {
            Storage supplier = storageService.getById(request.supplierId()).orElse(null);
            if (supplier == null || supplier.getRelation() != StorageRelation.EXTERNAL
                    || supplier.getKind() != StorageKind.LOCATION) {
                updateErrorMap(SUPPLIER_FIELD, "supplierInvoice.supplier.notExternal", errors);
            }
        }
        boolean noNumber = request.number() == null || request.number().isBlank();
        boolean noServices = request.serviceIds() == null || request.serviceIds().isEmpty();
        if (noNumber) {
            updateErrorMap(NUMBER_FIELD, "supplierInvoice.header.required", errors);
        } else if (request.number().trim().length() > NUMBER_MAX_LENGTH) {
            updateErrorMap(NUMBER_FIELD, "supplierInvoice.number.tooLong", new Object[]{NUMBER_MAX_LENGTH}, errors);
        }
        if (noServices) {
            updateErrorMap(SERVICES_FIELD, "supplierInvoice.header.required", errors);
        } else {
            for (Long serviceId : request.serviceIds()) {
                if (assignedServices.contains(serviceId)) {
                    continue;
                }
                Storage service = storageService.getById(serviceId).orElse(null);
                if (service == null || !Boolean.TRUE.equals(service.getActive())
                        || service.getRelation() != StorageRelation.INTERNAL
                        || !service.has(LocationFeature.SERVICE)) {
                    updateErrorMap(SERVICES_FIELD, "supplierInvoice.service.invalid",
                            new Object[]{service == null ? serviceId : service.getName()}, errors);
                }
            }
        }
        if (request.documentDate() == null) {
            updateErrorMap(DATE_FIELD, "supplierInvoice.date.required", errors);
        } else if (request.documentDate().isAfter(DateTimeUtil.todayInRequestZone())) {
            updateErrorMap(DATE_FIELD, "supplierInvoice.date.future", errors);
        }
        if (request.comment() != null && request.comment().length() > COMMENT_MAX_LENGTH) {
            updateErrorMap(COMMENT_FIELD, "supplierInvoice.comment.tooLong", new Object[]{COMMENT_MAX_LENGTH}, errors);
        }
    }

    private void validateDuplicate(SupplierInvoiceRequest request, Long id, Map<String, List<String>> errors) {
        boolean noNumber = request.number() == null || request.number().isBlank();
        if (!noNumber && request.supplierId() != null && request.sourceRelocationId() != null && id == null) {
            List<SupplierInvoice> sameNumber = invoiceService.findWithNumber(request.supplierId(), request.number(), null);
            if (!sameNumber.isEmpty()) {
                updateErrorMap(NUMBER_FIELD, "supplierInvoice.duplicateNumber",
                        new Object[]{sameNumber.getFirst().getNumber()}, errors);
            }
        } else if (!noNumber && request.supplierId() != null && request.documentDate() != null) {
            invoiceService.findDuplicate(request.supplierId(), request.number(), request.documentDate(), id)
                    .ifPresent(duplicate -> updateErrorMap(NUMBER_FIELD, "supplierInvoice.duplicate",
                            new Object[]{duplicate.getNumber()}, errors));
        }
    }

    public void validateLines(List<SupplierInvoiceLineRequest> lines, Map<String, List<String>> errors) {
        if (lines == null) {
            return;
        }
        Set<String> numbers = new HashSet<>();
        for (int i = 0; i < lines.size(); i++) {
            SupplierInvoiceLineRequest line = lines.get(i);
            String field = LINES_FIELD + "[" + i + "]";
            if (line.kind() == null) {
                updateErrorMap(field + ".kind", "supplierInvoice.line.kind.required", errors);
            } else if (line.kind() == SupplierInvoiceLineKind.RESOURCE) {
                if (line.resourceId() == null || resourceService.getById(line.resourceId()).isEmpty()) {
                    updateErrorMap(field + ".resourceId", "supplierInvoice.line.resource.required", errors);
                }
            } else if (line.kind() == SupplierInvoiceLineKind.EQUIPMENT) {
                if (line.equipmentModelId() == null || equipmentService.findModelById(line.equipmentModelId()).isEmpty()) {
                    updateErrorMap(field + ".equipmentModelId", "supplierInvoice.line.model.required", errors);
                }
                if (line.amount() != null && line.amount().stripTrailingZeros().scale() > 0) {
                    updateErrorMap(field + ".amount", "supplierInvoice.line.amount.whole", errors);
                }
            } else if (line.accResourceId() == null || line.accResourceId().isBlank()) {
                updateErrorMap(field + ".accResourceId", "supplierInvoice.line.documentName.required", errors);
            }
            if (line.accResourceId() != null && line.accResourceId().trim().length() > NUMBER_MAX_LENGTH) {
                updateErrorMap(field + ".accResourceId", "supplierInvoice.line.accounting.tooLong",
                        new Object[]{NUMBER_MAX_LENGTH}, errors);
            }
            List<SupplierInvoiceLineRequest.Unit> units = line.unitList().stream()
                    .filter(unit -> SupplierInvoiceSuggestions.key(unit.serialNumber()) != null
                            || SupplierInvoiceSuggestions.key(unit.inventoryNumber()) != null)
                    .toList();
            if (!units.isEmpty() && line.kind() == SupplierInvoiceLineKind.RESOURCE) {
                updateErrorMap(field + ".units", "supplierInvoice.line.units.resource", errors);
            }
            if (line.amount() != null && units.size() > line.amount().intValue()) {
                updateErrorMap(field + ".units", "supplierInvoice.line.units.tooMany", errors);
            }
            for (SupplierInvoiceLineRequest.Unit unit : units) {
                Map<String, String> unitNumbers = new LinkedHashMap<>();
                for (String number : new String[]{unit.serialNumber(), unit.inventoryNumber()}) {
                    String key = SupplierInvoiceSuggestions.key(number);
                    if (key != null) {
                        unitNumbers.putIfAbsent(key, number.trim());
                    }
                }
                unitNumbers.forEach((key, number) -> {
                    if (!numbers.add(key)) {
                        updateErrorMap(field + ".units", "supplierInvoice.line.units.repeated",
                                new Object[]{number}, errors);
                    }
                });
            }
            if (line.amount() == null || line.amount().signum() <= 0) {
                updateErrorMap(field + ".amount", "supplierInvoice.line.amount.positive", errors);
            } else if (line.amount().compareTo(MAX_AMOUNT) > 0) {
                updateErrorMap(field + ".amount", "supplierInvoice.line.amount.tooLarge", errors);
            }
            if (line.unitPrice() != null && line.unitPrice().signum() < 0) {
                updateErrorMap(field + ".unitPrice", "supplierInvoice.line.price.negative", errors);
            }
        }
    }

    private void validateKnownLines(SupplierInvoice invoice, List<SupplierInvoiceLineRequest> lines,
                                    Map<String, List<String>> errors) {
        Set<Long> existing = invoice.getLines().stream().map(SupplierInvoiceLine::getId).collect(Collectors.toSet());
        List<SupplierInvoiceLineRequest> requested = lines == null ? List.of() : lines;
        for (int i = 0; i < requested.size(); i++) {
            Long lineId = requested.get(i).id();
            if (lineId != null && !existing.contains(lineId)) {
                updateErrorMap(LINES_FIELD + "[" + i + "]", "supplierInvoice.line.unknown", new Object[]{lineId}, errors);
            }
        }
    }

    private void validateSource(SupplierInvoiceRequest request, Map<String, List<String>> errors) {
        if (request.sourceRelocationId() == null) {
            return;
        }
        Relocation receipt = relocationService.findById(request.sourceRelocationId()).orElse(null);
        if (receipt == null || receipt.getSender().getRelation() != StorageRelation.EXTERNAL
                || !authorization.readsReceiptsAt(receipt.getRecipient().getId())
                && !authorization.reconciles(receipt.getRecipient().getId())) {
            updateErrorMap(SOURCE_FIELD, "supplierInvoice.source.notReceipt", errors);
        } else if (!Objects.equals(receipt.getSender().getId(), request.supplierId())) {
            updateErrorMap(SUPPLIER_FIELD, "supplierInvoice.source.supplierMismatch", errors);
        }
    }

    private void validateEnterable(int lines, long files, boolean fromReceipt, Map<String, List<String>> errors) {
        if (lines == 0) {
            updateErrorMap(LINES_FIELD, "supplierInvoice.enter.noLines", errors);
        }
        if (files == 0 && !fromReceipt) {
            updateErrorMap(FILES_FIELD, "supplierInvoice.enter.noFiles", errors);
        }
    }

    private void requireEditable(SupplierInvoice invoice) {
        SupplierInvoiceStatus status = invoice.getStatus();
        if (status != SupplierInvoiceStatus.DRAFT && status != SupplierInvoiceStatus.ENTERED) {
            Map<String, List<String>> errors = new HashMap<>();
            updateErrorMap(STATUS_FIELD, "supplierInvoice.status.notEditable", new Object[]{statusName(status)}, errors);
            checkErrors(errors);
        }
    }

    private String statusName(SupplierInvoiceStatus status) {
        return message("supplierInvoice.status." + status.name());
    }

    private static long countNonEmpty(List<MultipartFile> files) {
        return files == null ? 0 : files.stream().filter(file -> file != null && !file.isEmpty()).count();
    }

    private ValidationException validation(String code, Object... args) {
        return ValidationException.byCode(code, args);
    }

    private String message(String code, Object... args) {
        return messageSource.getMessage(code, args.length == 0 ? null : args, LocaleContextHolder.getLocale());
    }
}
