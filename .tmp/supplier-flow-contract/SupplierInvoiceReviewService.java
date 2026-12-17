package org.pm.tk.service.supplierinvoice;

import lombok.RequiredArgsConstructor;
import org.pm.tk.dao.supplierinvoice.SupplierInvoiceMatchRepository;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceAttention;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceResponse;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceSuggestionBasis;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceSuggestionRequest;
import org.pm.tk.entity.Equipment;
import org.pm.tk.entity.EquipmentKind;
import org.pm.tk.entity.equipment.EquipmentKitPendingPart;
import org.pm.tk.entity.supplierinvoice.SupplierInvoice;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLine;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceMatch;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;
import org.pm.tk.service.EquipmentKitPendingPartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class SupplierInvoiceReviewService {

    private final SupplierInvoiceService invoiceService;
    private final SupplierInvoiceMatchRepository matchRepository;
    private final EquipmentKitPendingPartService pendingParts;
    private final SupplierInvoiceSuggestions suggestions;

    public SupplierInvoiceResponse.Review review(SupplierInvoice invoice, List<SupplierInvoiceMatch> matches) {
        Map<Long, BigDecimal> matched = matchedByLine(matches);
        List<Long> unknown = new ArrayList<>();
        List<SupplierInvoiceLine> uncovered = new ArrayList<>();
        for (SupplierInvoiceLine line : invoice.getLines()) {
            if (line.getKind() == SupplierInvoiceLineKind.UNKNOWN) {
                unknown.add(line.getId());
            } else if (outstanding(line, matched).signum() > 0) {
                uncovered.add(line);
            }
        }
        Set<String> withReceipts = uncovered.isEmpty() ? Set.of() : suggestions.find(requestOf(invoice, uncovered,
                        matched)).stream()
                .filter(hit -> hit.basis() != SupplierInvoiceSuggestionBasis.CONFLICT)
                .map(SupplierInvoiceSuggestions.Hit::lineKey)
                .collect(Collectors.toSet());
        List<Long> awaitingMatch = uncovered.stream().map(SupplierInvoiceLine::getId)
                .filter(id -> withReceipts.contains(String.valueOf(id))).toList();
        List<Long> awaitingGoods = uncovered.stream().map(SupplierInvoiceLine::getId)
                .filter(id -> !withReceipts.contains(String.valueOf(id))).toList();
        List<SupplierInvoiceResponse.KitIssue> kits = incompleteKits(matches);

        boolean ready = !invoice.getLines().isEmpty() && unknown.isEmpty() && uncovered.isEmpty() && kits.isEmpty();
        List<SupplierInvoiceResponse.Attention> attention = new ArrayList<>();
        if (invoice.getStatus() == SupplierInvoiceStatus.ENTERED) {
            add(attention, SupplierInvoiceAttention.NEEDS_IDENTIFICATION, unknown);
            add(attention, SupplierInvoiceAttention.AWAITING_MATCH, awaitingMatch);
            if (!kits.isEmpty()) {
                attention.add(new SupplierInvoiceResponse.Attention(SupplierInvoiceAttention.KIT_INCOMPLETE, List.of()));
            }
            add(attention, SupplierInvoiceAttention.AWAITING_GOODS, awaitingGoods);
            if (ready) {
                attention.add(new SupplierInvoiceResponse.Attention(SupplierInvoiceAttention.READY, List.of()));
            }
        }
        return new SupplierInvoiceResponse.Review(ready, attention, kits);
    }

    public boolean isReady(SupplierInvoice invoice) {
        Map<Long, BigDecimal> matched = invoiceService.matchedByLine(List.of(invoice.getId()));
        return !invoice.getLines().isEmpty()
                && invoice.getLines().stream().allMatch(line -> line.getKind() != SupplierInvoiceLineKind.UNKNOWN
                && outstanding(line, matched).signum() == 0)
                && matchRepository.withIncompleteKits(List.of(invoice.getId())).isEmpty();
    }

    public Map<Long, SupplierInvoiceAttention> mainAttention(Collection<SupplierInvoice> invoices,
                                                             Map<Long, BigDecimal> matched, Set<Long> eligible) {
        List<SupplierInvoice> entered = invoices.stream()
                .filter(invoice -> invoice.getStatus() == SupplierInvoiceStatus.ENTERED)
                .toList();
        if (entered.isEmpty()) {
            return Map.of();
        }
        Set<Long> incomplete = matchRepository.withIncompleteKits(entered.stream().map(SupplierInvoice::getId)
                .toList());
        Set<Long> matchable = withReceiptsForOpenLines(entered.stream()
                .filter(invoice -> eligible.contains(invoice.getId()))
                .filter(invoice -> invoice.getLines().stream()
                        .noneMatch(line -> line.getKind() == SupplierInvoiceLineKind.UNKNOWN))
                .toList(), matched);
        Map<Long, SupplierInvoiceAttention> result = new LinkedHashMap<>();
        for (SupplierInvoice invoice : entered) {
            boolean unknown = invoice.getLines().stream().anyMatch(line -> line.getKind() == SupplierInvoiceLineKind.UNKNOWN);
            boolean open = invoice.getLines().isEmpty()
                    || invoice.getLines().stream().anyMatch(line -> outstanding(line, matched).signum() > 0);
            SupplierInvoiceAttention attention;
            if (unknown) {
                attention = SupplierInvoiceAttention.NEEDS_IDENTIFICATION;
            } else if (open && matchable.contains(invoice.getId())) {
                attention = SupplierInvoiceAttention.AWAITING_MATCH;
            } else if (incomplete.contains(invoice.getId())) {
                attention = SupplierInvoiceAttention.KIT_INCOMPLETE;
            } else if (open) {
                attention = SupplierInvoiceAttention.AWAITING_GOODS;
            } else {
                attention = SupplierInvoiceAttention.READY;
            }
            result.put(invoice.getId(), attention);
        }
        return result;
    }

    private Set<Long> withReceiptsForOpenLines(List<SupplierInvoice> invoices, Map<Long, BigDecimal> matched) {
        Set<Long> result = new HashSet<>();
        invoices.stream()
                .collect(Collectors.groupingBy(invoice -> invoice.getSupplier().getId()))
                .forEach((supplierId, ofSupplier) -> {
                    Map<String, Long> invoiceByLine = new HashMap<>();
                    List<SupplierInvoiceLine> open = new ArrayList<>();
                    for (SupplierInvoice invoice : ofSupplier) {
                        for (SupplierInvoiceLine line : invoice.getLines()) {
                            if (outstanding(line, matched).signum() > 0) {
                                open.add(line);
                                invoiceByLine.put(String.valueOf(line.getId()), invoice.getId());
                            }
                        }
                    }
                    suggestions.find(requestOf(supplierId, open, matched)).stream()
                            .filter(hit -> hit.basis() != SupplierInvoiceSuggestionBasis.CONFLICT)
                            .map(hit -> invoiceByLine.get(hit.lineKey()))
                            .forEach(result::add);
                });
        return result;
    }

    private List<SupplierInvoiceResponse.KitIssue> incompleteKits(List<SupplierInvoiceMatch> matches) {
        Map<Long, SupplierInvoiceMatch> kitMatches = matches.stream()
                .filter(match -> match.getEquipment() != null && match.getEquipment().getKind() == EquipmentKind.KIT)
                .collect(Collectors.toMap(match -> match.getEquipment().getId(), match -> match, (a, b) -> a,
                        LinkedHashMap::new));
        if (kitMatches.isEmpty()) {
            return List.of();
        }
        Map<Long, List<String>> missing = pendingParts.findOpenByKitIds(kitMatches.keySet()).stream()
                .collect(Collectors.groupingBy(part -> part.getKit().getId(), LinkedHashMap::new,
                        Collectors.mapping(EquipmentKitPendingPart::getRole, Collectors.toList())));
        return missing.entrySet().stream()
                .map(entry -> {
                    SupplierInvoiceMatch match = kitMatches.get(entry.getKey());
                    Equipment kit = match.getEquipment();
                    return new SupplierInvoiceResponse.KitIssue(match.getRelocation().getId(), kit.getId(),
                            kit.getInventoryNumber(), kit.getSerialNumber(), entry.getValue());
                })
                .toList();
    }

    public static SupplierInvoiceSuggestionRequest requestOf(SupplierInvoice invoice,
                                                            Collection<SupplierInvoiceLine> lines,
                                                            Map<Long, BigDecimal> matched) {
        return requestOf(invoice.getSupplier().getId(), lines, matched);
    }

    private static SupplierInvoiceSuggestionRequest requestOf(Long supplierId, Collection<SupplierInvoiceLine> lines,
                                                             Map<Long, BigDecimal> matched) {
        return new SupplierInvoiceSuggestionRequest(supplierId, lines.stream()
                .map(line -> new SupplierInvoiceSuggestionRequest.Line(String.valueOf(line.getId()), line.getId(),
                        line.getKind(),
                        line.getResource() == null ? null : line.getResource().getId(),
                        line.getEquipmentModel() == null ? null : line.getEquipmentModel().getId(),
                        line.getAccResourceId(), outstanding(line, matched),
                        line.getUnits().stream()
                                .map(unit -> new SupplierInvoiceLineRequest.Unit(unit.getSerialNumber(),
                                        unit.getInventoryNumber()))
                                .toList()))
                .toList());
    }

    public static Map<Long, BigDecimal> matchedByLine(List<SupplierInvoiceMatch> matches) {
        return matches.stream().collect(Collectors.groupingBy(match -> match.getLine().getId(),
                Collectors.reducing(BigDecimal.ZERO, SupplierInvoiceMatch::getAmount, BigDecimal::add)));
    }

    public static BigDecimal outstanding(SupplierInvoiceLine line, Map<Long, BigDecimal> matched) {
        return line.getAmount().subtract(matched.getOrDefault(line.getId(), BigDecimal.ZERO)).max(BigDecimal.ZERO);
    }

    private static void add(List<SupplierInvoiceResponse.Attention> attention, SupplierInvoiceAttention kind,
                            List<Long> lineIds) {
        if (!lineIds.isEmpty()) {
            attention.add(new SupplierInvoiceResponse.Attention(kind, lineIds));
        }
    }
}
