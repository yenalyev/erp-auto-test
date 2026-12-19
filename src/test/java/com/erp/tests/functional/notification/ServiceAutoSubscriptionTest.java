package com.erp.tests.functional.notification;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ServiceAutoSubscriptionFixture;
import com.erp.fixtures.UserFixture;
import com.erp.fixtures.EquipmentServiceRequestFixture;
import com.erp.fixtures.EquipmentServiceNotificationProbe;
import com.erp.models.response.UserNotificationConfigResponse;
import com.erp.models.response.NotificationUserSubscriptionResponse;
import com.erp.models.response.SimpleEntityResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.assertj.core.api.SoftAssertions;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Notifications")
@Feature("Автоматична підписка на Запити на службу")
public class ServiceAutoSubscriptionTest extends BaseFunctionalTest {
    private ServiceAutoSubscriptionFixture f;
    private EquipmentServiceRequestFixture requests;
    private static final UserRole SUBJECT = UserRole.DYNAMIC_LOCATION_OWNER;
    private static final UserRole CONTROL = UserRole.DYNAMIC_GLOBAL_ACTOR;

    @Override protected boolean shouldInitializeDatabase() { return false; }

    @BeforeMethod(alwaysRun = true)
    public void arrange() {
        requests = null;
        f = new ServiceAutoSubscriptionFixture(testContext, apiExecutor);
        f.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnedArtifacts() {
        try { if (requests != null) requests.cleanup(); }
        finally { if (f != null) f.cleanup(); }
    }

    @Test @TestCaseId("TC-NOTIF-SERVICE-AUTO-001")
    @Description("Останнє уточнення користувача 19.12.2026: тригер автопідписки Менеджер служби. POST профілю → тільки Менеджер служби LOCATION на A до першого входу → browser login → WEB_PUSH → GET персональних і адміністративних підписок. Шість подій Запити на службу автоматично ввімкнені тільки для A; контрольний менеджер B незмінний. Керівник локації, ручні permission grants і POST підписок не додаються.")
    public void serviceManagerIsSubscribedOnFirstLogin() {
        var control = f.createAndCaptureFirstLogin(getPlaywrightSessionProvider(), CONTROL,
                Map.of(f.serviceB.getId(), List.of(ServiceAutoSubscriptionFixture.SERVICE_MANAGER_ROLE)));
        f.recipientReady(CONTROL);
        var controlBefore = f.awaitServiceSubscriptions(CONTROL, Set.of(f.serviceB.getId()));
        var actor = f.createAndCaptureFirstLogin(getPlaywrightSessionProvider(), SUBJECT,
                Map.of(f.serviceA.getId(), List.of(ServiceAutoSubscriptionFixture.SERVICE_MANAGER_ROLE)));
        assertThat(f.access.grants(actor.userId(), false)).hasSize(1);
        var grants = f.access.grants(control.userId(), false);
        f.recipientReady(SUBJECT);
        var actual = f.awaitServiceSubscriptions(SUBJECT, Set.of(f.serviceA.getId()));
        var softly = new SoftAssertions();
        subscriptions(softly, actual, Set.of(f.serviceA.getId()), SUBJECT);
        subscriptions(softly, controlBefore, Set.of(f.serviceB.getId()), CONTROL);
        softly.assertThat(f.configuration(SUBJECT)).isEqualTo(actual);
        softly.assertThat(f.configuration(CONTROL)).isEqualTo(controlBefore);
        softly.assertThat(f.access.grants(control.userId(), false)).isEqualTo(grants);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-NOTIF-SERVICE-AUTO-004")
    @Description("Новий користувач із рівно двома штатними LOCATION grants Менеджер служби на A/B до першого входу. Перший login → повторний реальний login у новій browser context → повторний GET. Для кожної з шести подій рівно одна вебпідписка з A/B, без parent/фізичної локації та без дублів; grants незмінні.")
    public void repeatedLoginKeepsTwoServiceSubscriptionsUnique() {
        var actor = f.createAndCaptureFirstLogin(getPlaywrightSessionProvider(), SUBJECT,
                Map.of(f.serviceA.getId(), List.of(ServiceAutoSubscriptionFixture.SERVICE_MANAGER_ROLE),
                       f.serviceB.getId(), List.of(ServiceAutoSubscriptionFixture.SERVICE_MANAGER_ROLE)));
        var grants = f.access.grants(actor.userId(), false);
        assertThat(grants).hasSize(2);
        f.recipientReady(SUBJECT);
        var before = f.awaitServiceSubscriptions(SUBJECT, Set.of(f.serviceA.getId(), f.serviceB.getId()));
        f.loginAgain(SUBJECT);
        var after = f.configuration(SUBJECT);
        var softly = new SoftAssertions();
        subscriptions(softly, before, Set.of(f.serviceA.getId(), f.serviceB.getId()), SUBJECT);
        subscriptions(softly, after, Set.of(f.serviceA.getId(), f.serviceB.getId()), SUBJECT);
        softly.assertThat(f.access.grants(actor.userId(), false)).isEqualTo(grants);
        softly.assertThat(after.getRecipients()).containsExactlyInAnyOrderElementsOf(before.getRecipients());
        softly.assertAll();
    }

    @Test @TestCaseId("TC-NOTIF-SERVICE-AUTO-005")
    @Description("Регресія сумісних конкурентних дій: новий профіль без ролей → перший login і WEB_PUSH → barrier → одночасні реальні POST grants Менеджер служби на A та B. ADMIN auth прогріта; збережено клієнтські HTTP інтервали та відповіді. Обидва grants збережені, кожна з шести підписок містить A/B один раз, контроль без ролей незмінний. Перекриття транзакцій БД не доводиться.")
    public void concurrentServiceGrantsPreserveBothScopes() {
        var control = f.loginCapableProfile(getPlaywrightSessionProvider(), CONTROL);
        f.recipientReady(CONTROL);
        var unchanged = f.configuration(CONTROL);
        var actor = f.loginCapableProfile(getPlaywrightSessionProvider(), SUBJECT);
        f.recipientReady(SUBJECT);
        assertThat(f.serviceSubscriptions(f.configuration(SUBJECT))).isEmpty();
        f.concurrentServiceHeadGrants(actor.userId());
        var actual = f.awaitServiceSubscriptions(SUBJECT, Set.of(f.serviceA.getId(), f.serviceB.getId()));
        var softly = new SoftAssertions();
        subscriptions(softly, actual, Set.of(f.serviceA.getId(), f.serviceB.getId()), SUBJECT);
        softly.assertThat(f.configuration(CONTROL)).isEqualTo(unchanged);
        softly.assertThat(f.access.grants(control.userId(), false)).isEmpty();
        softly.assertAll();
    }

    @Test @TestCaseId("TC-NOTIF-SERVICE-AUTO-006")
    @Description("Нові користувачі служби мають штатні ролі Керівник локації + Менеджер служби на власній A/B: перша надає розгляд запиту, друга запускає автопідписку. Без ручних permission grants і POST підписок. ADMIN створює реальний запит на A з власним майном фізичної локації. Протягом 15с destructive browser endpoint читається зі збереженням усіх повідомлень: A отримує рівно один request_id, B — нуль. GET NEW, майно/контроль незмінні. Доставка не замінює assert підписки TC-001.")
    public void newRequestReachesOnlyItsServiceHeadWithoutManualSubscription() {
        f.createBeforeFirstLogin(getPlaywrightSessionProvider(), SUBJECT,
                Map.of(f.serviceA.getId(), List.of(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME, ServiceAutoSubscriptionFixture.SERVICE_MANAGER_ROLE)));
        f.createBeforeFirstLogin(getPlaywrightSessionProvider(), CONTROL,
                Map.of(f.serviceB.getId(), List.of(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME, ServiceAutoSubscriptionFixture.SERVICE_MANAGER_ROLE)));
        f.recipientReady(SUBJECT); f.recipientReady(CONTROL);
        requests = new EquipmentServiceRequestFixture(testContext, apiExecutor);
        requests.prepare();
        var ids = requests.createEquipment("auto-sub-delivery", 1, false);
        var control = requests.equipment.snapshots(requests.createEquipment("auto-sub-control", 1, true));
        var before = requests.equipment.snapshots(ids);
        var response = requests.create(f.serviceA.getId(), ids, UserRole.ADMIN);
        EquipmentServiceRequestFixture.ok(response);
        long id = response.jsonPath().getLong("[0].id");
        var observed = new EquipmentServiceNotificationProbe(apiExecutor, SUBJECT, CONTROL).observe("new request after first login", 15);
        var softly = new SoftAssertions();
        EquipmentServiceNotificationProbe.delivery(softly, observed, SUBJECT, id, "", true);
        EquipmentServiceNotificationProbe.delivery(softly, observed, CONTROL, id, "", false);
        softly.assertThat(requests.read(id).get("status")).isEqualTo("NEW");
        requests.equipment.assertUnchanged(before); requests.equipment.assertUnchanged(control);
        softly.assertAll();
    }

    private void subscriptions(SoftAssertions softly, UserNotificationConfigResponse config, Set<Long> expectedScopes, UserRole slot) {
        var rows = f.serviceSubscriptions(config);
        softly.assertThat(rows).as("Automatic Запити на службу subscriptions for %s", expectedScopes)
                .extracting(NotificationUserSubscriptionResponse::getTemplateCode)
                .containsExactlyInAnyOrderElementsOf(ServiceAutoSubscriptionFixture.SERVICE_CODES);
        for (var row : rows) softly.assertThat(row.getStorages()).as("Exact scope of %s", row.getTemplateCode())
                .extracting(SimpleEntityResponse::getId).containsExactlyInAnyOrderElementsOf(expectedScopes);
        softly.assertThat(config.getRecipients().stream().filter(r -> "WEB_PUSH".equals(r.type())).toList()).hasSize(1);
        var admin = f.administrativeSubscriptions(slot);
        softly.assertThat(admin).as("Independent persisted WEB_PUSH subscriptions for %s", expectedScopes)
                .extracting(com.erp.models.response.NotificationSubscriptionResponse::getTemplateCode)
                .containsExactlyInAnyOrderElementsOf(ServiceAutoSubscriptionFixture.SERVICE_CODES);
        for (var row : admin) softly.assertThat(row.getStorages()).as("Persisted exact scope of %s", row.getTemplateCode())
                .extracting(SimpleEntityResponse::getId).containsExactlyInAnyOrderElementsOf(expectedScopes);
        var first = f.firstLoginSubscriptions(slot);
        softly.assertThat(first).as("Persisted during the first login, before API binding or repeated login")
                .extracting(com.erp.models.response.NotificationSubscriptionResponse::getTemplateCode)
                .containsExactlyInAnyOrderElementsOf(ServiceAutoSubscriptionFixture.SERVICE_CODES);
        for (var row : first) softly.assertThat(row.getStorages()).as("First-login exact scope of %s", row.getTemplateCode())
                .extracting(SimpleEntityResponse::getId).containsExactlyInAnyOrderElementsOf(expectedScopes);
    }

    @Test @TestCaseId("TC-NOTIF-SERVICE-AUTO-002")
    @Description("UI payload: POST /users {username,firstName,lastName,rank,businessUnit,notes,enabled}; новий профіль без жодних access grants → перший browser login. Не виконується POST підписки. Повторний GET /notifications/my і контроль іншого нового користувача: підписки на Запити на службу відсутні, чужий стан незмінний.")
    public void newUserWithoutServiceRoleIsNotSubscribed() {
        var control = f.loginCapableProfile(getPlaywrightSessionProvider(), CONTROL);
        f.recipientReady(CONTROL);
        var before = f.configuration(CONTROL);
        var subject = f.createBeforeFirstLogin(getPlaywrightSessionProvider(), SUBJECT, Map.of());
        assertThat(f.access.grants(subject.userId(), false)).isEmpty();
        f.recipientReady(SUBJECT);
        assertThat(f.serviceSubscriptions(f.configuration(SUBJECT))).isEmpty();
        assertThat(f.serviceSubscriptions(f.configuration(SUBJECT))).isEmpty();
        assertThat(f.configuration(CONTROL)).isEqualTo(before);
        assertThat(f.access.grants(control.userId(), false)).isEmpty();
    }

    @Test @TestCaseId("TC-NOTIF-SERVICE-AUTO-003")
    @Description("POST профілю → штатний Керівник локації лише на власній фізичній локації без SERVICE → перший browser login → повторні GET. Права на служби A/B відсутні; автоматична підписка на Запити на службу не виникає. Профіль і grant контролю без змін.")
    public void physicalLocationHeadIsNotSubscribedToServiceRequests() {
        var actor = f.createBeforeFirstLogin(getPlaywrightSessionProvider(), SUBJECT,
                Map.of(f.physical.getId(), List.of(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME)));
        var grants = f.access.grants(actor.userId(), false);
        assertThat(grants).hasSize(1);
        f.recipientReady(SUBJECT);
        assertThat(f.serviceSubscriptions(f.configuration(SUBJECT))).isEmpty();
        assertThat(f.serviceSubscriptions(f.configuration(SUBJECT))).isEmpty();
        assertThat(f.access.grants(actor.userId(), false)).isEqualTo(grants);
    }

    @Test @TestCaseId("TC-NOTIF-SERVICE-AUTO-007")
    @Description("Останнє уточнення: тригер — Менеджер служби. Новий користувач має тільки штатний Керівник локації на SERVICE A, без Менеджер служби. Перший login та повторні GET: підписки Запити на службу не створюються; grant незмінний. Це контролює відмінність ролей без зміни попередньої історії прогонів.")
    public void serviceLocationHeadWithoutManagerDoesNotTriggerSubscription() {
        var actor = f.createBeforeFirstLogin(getPlaywrightSessionProvider(), SUBJECT,
                Map.of(f.serviceA.getId(), List.of(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME)));
        var grants = f.access.grants(actor.userId(), false);
        assertThat(grants).hasSize(1);
        f.recipientReady(SUBJECT);
        assertThat(f.serviceSubscriptions(f.configuration(SUBJECT))).isEmpty();
        assertThat(f.administrativeSubscriptions(SUBJECT)).isEmpty();
        assertThat(f.access.grants(actor.userId(), false)).isEqualTo(grants);
    }
}
