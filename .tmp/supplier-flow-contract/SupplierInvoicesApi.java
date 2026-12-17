package org.pm.tk.testing.api;

import org.pm.tk.dto.supplierinvoice.SupplierInvoiceCandidateResponse;
import org.pm.tk.dto.response.InvoiceParseResponse;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceDuplicateResponse;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineItemRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoicePositionsRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceSuggestionRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceSuggestionResponse;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceEventResponse;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineMatchesResponse;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceListItemResponse;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceMatchRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceReasonRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceResponse;
import org.pm.tk.testing.TestUsers.TestUser;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.web.util.UriBuilder;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.function.UnaryOperator;

@TestComponent
public class SupplierInvoicesApi {

    public static final String SCAN_NAME = "накладна.pdf";

    private static final String PATH = "/api/v1/supplier-invoices";
    private static final String ONE = PATH + "/{id}";

    private final Api api;

    public SupplierInvoicesApi(Api api) {
        this.api = api;
    }

    public SupplierInvoicesApi as(TestUser user) {
        return new SupplierInvoicesApi(api.as(user));
    }

    public PageOf<SupplierInvoiceListItemResponse> list(UnaryOperator<UriBuilder> filter) {
        return tryList(filter).okPage(SupplierInvoiceListItemResponse.class);
    }

    public Response tryList(UnaryOperator<UriBuilder> filter) {
        return api.get(uri -> filter.apply(uri.path(PATH)).build());
    }

    public SupplierInvoiceResponse create(SupplierInvoiceRequest request) {
        return tryCreate(request, request.enter() ? 1 : 0).ok(SupplierInvoiceResponse.class);
    }

    public Response tryCreate(SupplierInvoiceRequest request) {
        return tryCreate(request, request.enter() ? 1 : 0);
    }

    public Response tryCreate(SupplierInvoiceRequest request, int scans) {
        MultipartBodyBuilder body = new MultipartBodyBuilder();
        body.part("request", request).contentType(MediaType.APPLICATION_JSON);
        for (int i = 0; i < scans; i++) {
            scan(body);
        }
        return api.post(PATH, body.build());
    }

    public SupplierInvoiceResponse get(Long id) {
        return tryGet(id).ok(SupplierInvoiceResponse.class);
    }

    public Response tryGet(Long id) {
        return api.get(ONE, id);
    }

    public SupplierInvoiceResponse update(Long id, SupplierInvoiceRequest request) {
        return tryUpdate(id, request).ok(SupplierInvoiceResponse.class);
    }

    public Response tryUpdate(Long id, SupplierInvoiceRequest request) {
        return api.put(ONE, request, id);
    }

    public Response tryDelete(Long id) {
        return api.delete(ONE, id);
    }

    public SupplierInvoiceResponse enter(Long id) {
        return tryEnter(id).ok(SupplierInvoiceResponse.class);
    }

    public Response tryEnter(Long id) {
        return api.post(ONE + "/enter", null, id);
    }

    public SupplierInvoiceResponse close(Long id) {
        return tryClose(id).ok(SupplierInvoiceResponse.class);
    }

    public Response tryClose(Long id) {
        return api.post(ONE + "/close", null, id);
    }

    public SupplierInvoiceResponse reopen(Long id, String reason) {
        return tryReopen(id, reason).ok(SupplierInvoiceResponse.class);
    }

    public Response tryReopen(Long id, String reason) {
        return api.post(ONE + "/reopen", new SupplierInvoiceReasonRequest(reason), id);
    }

    public SupplierInvoiceResponse cancel(Long id) {
        return tryCancel(id).ok(SupplierInvoiceResponse.class);
    }

    public Response tryCancel(Long id) {
        return api.post(ONE + "/cancel", null, id);
    }

    public SupplierInvoiceResponse addScan(Long id) {
        MultipartBodyBuilder body = new MultipartBodyBuilder();
        scan(body);
        return api.post(ONE + "/files", body.build(), id).ok(SupplierInvoiceResponse.class);
    }

    public Response tryDeleteFile(Long id, Long fileId) {
        return api.delete(ONE + "/files/{fileId}", id, fileId);
    }

    public Response file(Long id, Long fileId) {
        return api.get(ONE + "/files/{fileId}", id, fileId);
    }

    public List<SupplierInvoiceCandidateResponse> candidates(Long id, Long lineId) {
        return api.get(ONE + "/lines/{lineId}/candidates", id, lineId).okList(SupplierInvoiceCandidateResponse.class);
    }

    public Response tryCandidates(Long id, Long lineId) {
        return api.get(ONE + "/lines/{lineId}/candidates", id, lineId);
    }

    public SupplierInvoiceLineMatchesResponse match(Long id, Long lineId, SupplierInvoiceMatchRequest.Entry... entries) {
        return tryMatch(id, lineId, entries).ok(SupplierInvoiceLineMatchesResponse.class);
    }

    public Response tryMatch(Long id, Long lineId, SupplierInvoiceMatchRequest.Entry... entries) {
        return api.put(ONE + "/lines/{lineId}/matches", new SupplierInvoiceMatchRequest(List.of(entries), null, false), id,
                lineId);
    }

    public Response tryMatch(Long id, Long lineId, SupplierInvoiceMatchRequest request) {
        return api.put(ONE + "/lines/{lineId}/matches", request, id, lineId);
    }

    public SupplierInvoiceLineMatchesResponse unlink(Long id, Long matchId) {
        return tryUnlink(id, matchId).ok(SupplierInvoiceLineMatchesResponse.class);
    }

    public Response tryUnlink(Long id, Long matchId) {
        return api.delete(ONE + "/matches/{matchId}", id, matchId);
    }

    public List<SupplierInvoiceEventResponse> history(Long id) {
        return tryHistory(id).okList(SupplierInvoiceEventResponse.class);
    }

    public Response tryHistory(Long id) {
        return api.get(ONE + "/history", id);
    }

    public SupplierInvoiceDuplicateResponse duplicate(Long supplierId, String number, LocalDate date) {
        return api.get(PATH + "/duplicate?supplierId={supplierId}&number={number}&date={date}",
                supplierId, number, date).ok(SupplierInvoiceDuplicateResponse.class);
    }

    public SupplierInvoiceDuplicateResponse duplicateAnyDate(Long supplierId, String number) {
        return api.get(PATH + "/duplicate?supplierId={supplierId}&number={number}", supplierId, number)
                .ok(SupplierInvoiceDuplicateResponse.class);
    }

    public SupplierInvoiceSuggestionResponse suggestions(SupplierInvoiceSuggestionRequest request) {
        return api.post(PATH + "/suggestions", request).ok(SupplierInvoiceSuggestionResponse.class);
    }

    public SupplierInvoiceResponse identify(Long id, Long lineId, SupplierInvoiceLineItemRequest request) {
        return tryIdentify(id, lineId, request).ok(SupplierInvoiceResponse.class);
    }

    public Response tryIdentify(Long id, Long lineId, SupplierInvoiceLineItemRequest request) {
        return api.put(ONE + "/lines/{lineId}/item", request, id, lineId);
    }

    public SupplierInvoiceResponse positions(Long id, SupplierInvoicePositionsRequest request) {
        return tryPositions(id, request).ok(SupplierInvoiceResponse.class);
    }

    public Response tryPositions(Long id, SupplierInvoicePositionsRequest request) {
        return api.put(ONE + "/positions", request, id);
    }

    public InvoiceParseResponse parse(FilePart file) {
        MultipartBodyBuilder body = new MultipartBodyBuilder();
        file.addTo(body, "file");
        return api.post(PATH + "/parse", body.build()).ok(InvoiceParseResponse.class);
    }

    private static void scan(MultipartBodyBuilder body) {
        body.part("files", "%PDF-1.4\n%supplier-invoice".getBytes(StandardCharsets.UTF_8))
                .header("Content-Disposition", "form-data; name=\"files\"; filename=\"" + SCAN_NAME + "\"")
                .contentType(MediaType.APPLICATION_PDF);
    }
}
