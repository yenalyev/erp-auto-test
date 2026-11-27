package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.notification.NotificationDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.request.NotificationRecipientRequest;
import com.erp.models.request.NotificationSubscriptionRequest;
import com.erp.models.request.RemoveNotificationSubscriptionRequest;
import com.erp.models.response.NotificationLogResponse;
import com.erp.models.response.NotificationRecipientResponse;
import com.erp.models.response.NotificationSubscriptionResponse;
import com.erp.models.response.NotificationTemplateResponse;
import com.erp.models.response.PagedNotificationResponse;
import com.erp.models.response.PagedNotificationSubscriptionResponse;
import com.erp.models.response.PushNotificationResponse;
import com.erp.models.response.UserNotificationConfigResponse;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.ApiResponseHelper;
import com.erp.utils.helpers.PollUtils;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
public class NotificationFixture extends BaseFixture {

    private final List<Integer> trackedRecipientIds = new ArrayList<>();
    private final UserFixture recipientUsers;

    public NotificationFixture(TestContext testContext, ApiExecutor apiExecutor) {
        super(testContext, apiExecutor);
        recipientUsers = new UserFixture(testContext, apiExecutor);
    }

    public void prepareContext() {
        Long owner1 = ConfigProvider.getPrimaryTestLocationId();
        Long owner2 = ConfigProvider.getSecondaryTestLocationId();
        testContext.set(ContextKey.PRIMARY_TEST_LOCATION_ID, owner1);
        testContext.set(ContextKey.SECONDARY_TEST_LOCATION_ID, owner2);
    }

    @Step("API: створити notification recipient")
    public NotificationRecipientResponse createRecipient(UserRole role, NotificationRecipientRequest request) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.NOTIFICATION_RECIPIENT_CREATE, role, request);
        validateSuccess(response, "Create notification recipient");
        NotificationRecipientResponse created = response.as(NotificationRecipientResponse.class);
        trackRecipient(created.getId());
        testContext.set(ContextKey.NOTIFICATION_RECIPIENT_ID, created.getId());
        return created;
    }

    @Step("API: створити ACTIVE recipient (factory)")
    public NotificationRecipientResponse createActiveRecipient(UserRole role) {
        return createRecipient(role, newActiveRecipientRequest(NotificationDataFactory.randomPhone()));
    }

    public NotificationRecipientRequest newActiveRecipientRequest(String addressInfo) {
        String userId = recipientUsers.createTestUser("autotest-notification-recipient").getId();
        testContext.set(ContextKey.NOTIFICATION_RECIPIENT_USER_ID, userId);
        return NotificationDataFactory.recipient(userId, NotificationDataFactory.uniqueCaption(),
                addressInfo, NotificationDataFactory.STATE_ACTIVE);
    }

    @Step("API: GET recipient {id}")
    public NotificationRecipientResponse getRecipientById(UserRole role, Integer id) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.NOTIFICATION_RECIPIENT_GET_BY_ID, role, String.valueOf(id));
        validateSuccess(response, "GET notification recipient " + id);
        return response.as(NotificationRecipientResponse.class);
    }

    @Step("API: GET all recipients")
    public List<NotificationRecipientResponse> getAllRecipients(UserRole role) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.NOTIFICATION_RECIPIENT_GET_ALL, role);
        validateSuccess(response, "GET notification recipients");
        List<NotificationRecipientResponse> list = ApiResponseHelper.parseList(
                response, NotificationRecipientResponse.class, "GET recipients");
        return list != null ? list : List.of();
    }

    @Step("API: update recipient {id}")
    public NotificationRecipientResponse updateRecipient(
            UserRole role, Integer id, NotificationRecipientRequest request) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.NOTIFICATION_RECIPIENT_UPDATE, role, request, id);
        validateSuccess(response, "Update notification recipient " + id);
        return response.as(NotificationRecipientResponse.class);
    }

    @Step("API: disable recipient {id}")
    public void disableRecipient(UserRole role, Integer id) {
        NotificationRecipientResponse current = getRecipientById(role, id);
        NotificationRecipientRequest disable = NotificationRecipientRequest.builder()
                .id(id)
                .type(current.getType() != null ? current.getType() : NotificationDataFactory.TYPE_WHATSAPP)
                .userId(current.getUserId())
                .caption(current.getCaption())
                .addressInfo(current.getAddressInfo())
                .state(NotificationDataFactory.STATE_DISABLED)
                .build();
        updateRecipient(role, id, disable);
    }

    @Step("API: GET templates")
    public List<NotificationTemplateResponse> getTemplates(UserRole role) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.NOTIFICATION_TEMPLATE_GET_ALL, role);
        validateSuccess(response, "GET notification templates");
        List<NotificationTemplateResponse> list = ApiResponseHelper.parseList(
                response, NotificationTemplateResponse.class, "GET templates");
        return list != null ? list : List.of();
    }

    @Step("API: save subscription")
    public Response saveSubscriptionRaw(UserRole role, NotificationSubscriptionRequest request) {
        return apiExecutor.execute(ApiEndpointDefinition.NOTIFICATION_SUBSCRIPTION_SAVE, role, request);
    }

    @Step("API: save subscription")
    public void saveSubscription(UserRole role, NotificationSubscriptionRequest request) {
        Response response = saveSubscriptionRaw(role, request);
        validateSuccess(response, "Save notification subscription");
    }

    @Step("API: delete subscription")
    public Response deleteSubscriptionRaw(UserRole role, RemoveNotificationSubscriptionRequest request) {
        return apiExecutor.execute(ApiEndpointDefinition.NOTIFICATION_SUBSCRIPTION_DELETE, role, request);
    }

    @Step("API: delete subscription")
    public void deleteSubscription(UserRole role, Integer recipientId, String templateCode) {
        Response response = deleteSubscriptionRaw(
                role, NotificationDataFactory.removeSubscription(recipientId, templateCode));
        validateSuccess(response, "Delete notification subscription");
    }

    @Step("API: list subscriptions")
    public List<NotificationSubscriptionResponse> listSubscriptions(UserRole role) {
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.NOTIFICATION_SUBSCRIPTION_GET_PAGE,
                role,
                java.util.Map.of("page", 0, "size", 200));
        validateSuccess(response, "GET notification subscriptions");
        PagedNotificationSubscriptionResponse page = response.as(PagedNotificationSubscriptionResponse.class);
        return page.getContent() != null ? page.getContent() : List.of();
    }

    @Step("API: find subscription for recipient {recipientId} / {templateCode}")
    public NotificationSubscriptionResponse findSubscription(
            UserRole role, Integer recipientId, String templateCode) {
        return listSubscriptions(role).stream()
                .filter(s -> Objects.equals(s.getRecipientId(), recipientId)
                        && Objects.equals(s.getTemplateCode(), templateCode))
                .findFirst()
                .orElse(null);
    }

    @Step("API: GET notifications journal")
    public List<NotificationLogResponse> listNotifications(UserRole role) {
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.NOTIFICATION_GET_PAGE,
                role,
                java.util.Map.of("page", 0, "size", 50, "sort", "createdAt,desc"));
        validateSuccess(response, "GET notifications journal");
        PagedNotificationResponse page = response.as(PagedNotificationResponse.class);
        return page.getContent() != null ? page.getContent() : List.of();
    }

    @Step("API: знайти stock_red у журналі для складу id={storageId}")
    public NotificationLogResponse findStockRedForStorage(UserRole role, Long storageId) {
        return listNotifications(role).stream()
                .filter(n -> NotificationDataFactory.TEMPLATE_STOCK_RED.equals(n.getTemplateCode()))
                .filter(n -> n.getStorage() != null && Objects.equals(storageId, n.getStorage().getId()))
                .findFirst()
                .orElse(null);
    }

    @Step("Await: stock_red у журналі для складу id={storageId}")
    public NotificationLogResponse awaitStockRedForStorage(UserRole role, Long storageId, long timeoutMs) {
        return com.erp.utils.helpers.PollUtils.waitUntil(
                () -> findStockRedForStorage(role, storageId),
                Objects::nonNull,
                timeoutMs,
                "stock_red notification for storageId=" + storageId);
    }

    @Step("API: знайти WEB_PUSH recipient caption={caption}")
    public NotificationRecipientResponse findWebPushByCaption(UserRole role, String caption) {
        if (caption == null) {
            return null;
        }
        return getAllRecipients(role).stream()
                .filter(r -> NotificationDataFactory.TYPE_WEB_PUSH.equals(r.getType()))
                .filter(r -> caption.equalsIgnoreCase(r.getCaption()))
                .findFirst()
                .orElse(null);
    }

    @Step("API: підписати {role} на relocation_incoming для складу {storageId}")
    public void subscribeToRelocationIncoming(UserRole role, Long storageId) {
        subscribeMy(role, NotificationDataFactory.TEMPLATE_RELOCATION_INCOMING,
                storageId != null ? List.of(storageId) : List.of());
    }

    @Step("API: підписати {role} на персональне сповіщення {templateCode}")
    public void subscribeMy(UserRole role, String templateCode, List<Long> storageIds) {
        // ERP provisions the WEB_PUSH recipient asynchronously after login.
        Integer recipientId = PollUtils.waitUntil(
                () -> webPushRecipientId(getMyConfiguration(role)), Objects::nonNull,
                20_000, "WEB_PUSH recipient for " + role);
        NotificationSubscriptionRequest request = NotificationDataFactory.subscription(
                recipientId, templateCode, storageIds != null ? storageIds : List.of());
        validateSuccess(subscribeMyRaw(role, request), "Subscribe " + role + " to " + templateCode);
    }

    public Response subscribeMyRaw(UserRole role, NotificationSubscriptionRequest request) {
        return apiExecutor.execute(ApiEndpointDefinition.NOTIFICATION_MY_SUBSCRIBE, role, request);
    }

    @Step("API: зняти підписку {role} з relocation_incoming")
    public void unsubscribeFromRelocationIncoming(UserRole role) {
        unsubscribeMy(role, NotificationDataFactory.TEMPLATE_RELOCATION_INCOMING);
    }

    @Step("API: зняти підписку {role} з персонального сповіщення {templateCode}")
    public void unsubscribeMy(UserRole role, String templateCode) {
        Response configuration = apiExecutor.execute(ApiEndpointDefinition.NOTIFICATION_MY_GET, role);
        if (configuration.statusCode() < 200 || configuration.statusCode() >= 300) {
            log.warn("Read configuration before unsubscribing {} from {} returned {}",
                    role, templateCode, configuration.statusCode());
            return;
        }
        Integer recipientId = webPushRecipientId(configuration.as(UserNotificationConfigResponse.class));
        if (recipientId == null) {
            return;
        }
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.NOTIFICATION_MY_UNSUBSCRIBE,
                role,
                NotificationDataFactory.removeSubscription(recipientId, templateCode));
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            return;
        }
        log.warn("Unsubscribe {} from {} returned {}", role, templateCode, response.statusCode());
    }

    @Step("API: GET /notifications/my as {role}")
    public UserNotificationConfigResponse getMyConfiguration(UserRole role) {
        Response response = apiExecutor.execute(ApiEndpointDefinition.NOTIFICATION_MY_GET, role);
        validateSuccess(response, "GET my notification configuration");
        return response.as(UserNotificationConfigResponse.class);
    }

    private static Integer webPushRecipientId(UserNotificationConfigResponse configuration) {
        return configuration.getRecipients().stream()
                .filter(recipient -> NotificationDataFactory.TYPE_WEB_PUSH.equals(recipient.type()))
                .map(UserNotificationConfigResponse.Recipient::recipientId)
                .filter(Objects::nonNull)
                .findFirst().orElse(null);
    }

    public List<String> availableMyTemplateCodes(UserRole role) {
        return getMyConfiguration(role).getTemplates().values().stream()
                .flatMap(List::stream)
                .map(com.erp.models.response.NotificationAvailableTemplateResponse::getCode)
                .filter(Objects::nonNull)
                .distinct()
                .toList();
    }

    public boolean isMySubscribed(UserRole role, String templateCode) {
        return getMyConfiguration(role).getSubscriptions().stream()
                .anyMatch(subscription -> Objects.equals(templateCode, subscription.getTemplateCode()));
    }

    @Step("API: GET browser-notifications as {role}")
    public List<PushNotificationResponse> listBrowserNotifications(UserRole role) {
        Response response = apiExecutor.execute(ApiEndpointDefinition.NOTIFICATION_BROWSER_GET, role);
        validateSuccess(response, "GET browser notifications");
        List<PushNotificationResponse> list = ApiResponseHelper.parseList(
                response, PushNotificationResponse.class, "GET browser notifications");
        return list != null ? list : List.of();
    }

    @Step("API: знайти browser-notification {templateCode} для {entityParam}={entityId}")
    public PushNotificationResponse findBrowserNotification(
            UserRole role, String templateCode, String entityParam, Long entityId) {
        String expectedId = entityId == null ? null : String.valueOf(entityId);
        Optional<PushNotificationResponse> matching = listBrowserNotifications(role).stream()
                .filter(notification -> notification.getParams() != null)
                .filter(notification -> templateCode.equals(notification.getParams().get("template_code")))
                .filter(notification -> expectedId == null
                        || expectedId.equals(notification.getParams().get(entityParam)))
                .findFirst();
        return matching.orElse(null);
    }

    @Step("Await: browser-notification {templateCode} для {entityParam}={entityId}")
    public PushNotificationResponse awaitBrowserNotification(
            UserRole role, String templateCode, String entityParam, Long entityId, long timeoutMs) {
        return com.erp.utils.helpers.PollUtils.waitUntil(
                () -> findBrowserNotification(role, templateCode, entityParam, entityId),
                Objects::nonNull,
                timeoutMs,
                templateCode + " browser notification for " + entityParam + "=" + entityId);
    }

    @Step("API: знайти browser-notification relocation_id={relocationId}")
    public PushNotificationResponse findBrowserNotificationForRelocation(UserRole role, Long relocationId) {
        if (relocationId == null) {
            return null;
        }
        String expected = String.valueOf(relocationId);
        return listBrowserNotifications(role).stream()
                .filter(n -> n.getParams() != null && expected.equals(n.getParams().get("relocation_id")))
                .findFirst()
                .orElse(null);
    }

    @Step("Await: browser-notification relocation_id={relocationId}")
    public PushNotificationResponse awaitBrowserNotification(UserRole role, Long relocationId, long timeoutMs) {
        return com.erp.utils.helpers.PollUtils.waitUntil(
                () -> findBrowserNotificationForRelocation(role, relocationId),
                Objects::nonNull,
                timeoutMs,
                "browser notification for relocationId=" + relocationId);
    }

    @Step("API: знайти relocation_incoming у журналі для складу id={storageId}")
    public NotificationLogResponse findRelocationIncomingForStorage(UserRole role, Long storageId) {
        return listNotifications(role).stream()
                .filter(n -> NotificationDataFactory.TEMPLATE_RELOCATION_INCOMING.equals(n.getTemplateCode()))
                .filter(n -> n.getStorage() != null && Objects.equals(storageId, n.getStorage().getId()))
                .findFirst()
                .orElse(null);
    }

    @Step("Await: relocation_incoming у журналі для складу id={storageId}")
    public NotificationLogResponse awaitRelocationIncomingForStorage(
            UserRole role, Long storageId, long timeoutMs) {
        return com.erp.utils.helpers.PollUtils.waitUntil(
                () -> findRelocationIncomingForStorage(role, storageId),
                Objects::nonNull,
                timeoutMs,
                "relocation_incoming notification for storageId=" + storageId);
    }

    @Step("FIXTURE: синтетичний push payload для relocation {relocationId}")
    public PushNotificationResponse syntheticRelocationIncoming(
            Long relocationId, Long senderId, Long recipientId, String senderName, String recipientName) {
        java.util.Map<String, String> params = new java.util.LinkedHashMap<>();
        params.put("template_code", NotificationDataFactory.TEMPLATE_RELOCATION_INCOMING);
        params.put("sender_id", String.valueOf(senderId));
        params.put("recipient_id", String.valueOf(recipientId));
        params.put("storage_name", recipientName);
        params.put("relocation_id", String.valueOf(relocationId));
        return PushNotificationResponse.builder()
                .id(relocationId != null ? relocationId.intValue() : 0)
                .title("ℹ️ Переміщення до " + recipientName)
                .description("Відправник: " + senderName)
                .params(params)
                .createdAt(java.time.Instant.now().toString())
                .build();
    }

    public void trackRecipient(Integer id) {
        if (id != null && !trackedRecipientIds.contains(id)) {
            trackedRecipientIds.add(id);
        }
    }

    @Step("Cleanup: disable tracked notification recipients and their test users")
    public void disableTrackedRecipients(UserRole role) {
        for (Integer id : new ArrayList<>(trackedRecipientIds)) {
            try {
                disableRecipient(role, id);
            } catch (Exception e) {
                log.warn("Failed to disable notification recipient {}: {}", id, e.getMessage());
            }
        }
        trackedRecipientIds.clear();
        recipientUsers.deactivateTrackedUsers();
    }

    public List<Integer> getTrackedRecipientIds() {
        return List.copyOf(trackedRecipientIds);
    }
}
