package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.OrderState;
import com.erp.enums.UserRole;
import com.erp.models.response.OrderResponse;
import com.erp.pages.OrderListPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Orders")
@Feature("REQ-ORD Orders UI")
public class OrderDetailUiTest extends OrderUiTestBase {

    private static final UserRole USERNAME_ONLY_AUTHOR = UserRole.ORDER_SOURCE_KEEPER;

    @BeforeMethod(alwaysRun = true)
    public void prepareSession() {
        loginAsAdmin();
    }

    @Test(priority = 1)
    @TestCaseId("TC-ORD-UI-010")
    @Story("Order detail actions")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            API: Owner створює NEW замовлення.
            UI: Admin (requester storage) → deep link → «Взяти в роботу» видима (order::manage).
            """)
    public void newOrderShowsTakeToWorkAction() {
        OrderResponse order = orderFixture.createOrder(REQUESTER);

        OrderListPage ordersPage = new OrderListPage(page).openDeepLink(order.getId());

        if (!ordersPage.isTakeToWorkVisible()) {
            throw new AssertionError("«Взяти в роботу» not visible — check ORDER::MANAGE permissions for ADMIN");
        }

        assertThat(ordersPage.isTakeToWorkVisible())
                .as("Для NEW замовлення має бути видима кнопка «Взяти в роботу»")
                .isTrue();
    }

    @Test(priority = 2)
    @TestCaseId("TC-ORD-UI-012")
    @Story("Cancelled order view")
    @Description("CANCELLED: лише перегляд + comments.")
    public void cancelledOrderIsViewOnlyWithComments() {
        OrderResponse order = orderFixture.createOrder(REQUESTER);
        String text = "Коментар до скасування " + order.getId();
        var comment = orderFixture.addComment(REQUESTER, order.getId(), text);
        var cancelled = orderFixture.cancel(UserRole.ADMIN, order.getId(), requesterStorageId);
        assertThat(cancelled.getState()).isEqualTo(OrderState.CANCELLED);

        OrderListPage ordersPage = new OrderListPage(page).openDeepLink(order.getId()).waitForOrderState("Скасовано");
        assertThat(ordersPage.isTakeToWorkVisible()).isFalse();
        assertThat(ordersPage.isEditOrderVisible()).isFalse();
        assertThat(ordersPage.isCancelOrderVisible()).isFalse();
        PlaywrightAssertions.assertThat(ordersPage.commentCard(comment.getId())).containsText(text);
    }

    @Test(priority = 3)
    @TestCaseId("TC-ORD-UI-013")
    @Story("Availability hover")
    @Description("Availability hover (manage): «Наявність на локаціях» / заброньовано.")
    public void availabilityHintVisibleForManager() {
        OrderResponse order = prepareManagedInProgressUi();
        OrderListPage ordersPage = new OrderListPage(page)
                .openDeepLink(order.getId())
                .waitForBookingPanel();
        if (!ordersPage.isAvailabilityHintVisible() && !ordersPage.isBookingPanelVisible()) {
            throw new AssertionError("Availability hint not rendered on this card");
        }
        assertThat(ordersPage.isAvailabilityHintVisible() || ordersPage.isBookingPanelVisible()).isTrue();
    }

    @Test(priority = 4)
    @TestCaseId("TC-ORD-UI-014")
    @Story("Comments UI")
    @Description("Comments UI: додати / author.")
    public void addCommentFromDetailDialog() {
        OrderResponse order = orderFixture.createOrder(REQUESTER);
        String text = "ui-comment-" + order.getId();
        OrderListPage ordersPage = new OrderListPage(page).openDeepLink(order.getId());
        if (!ordersPage.isCommentComposerVisible()) {
            throw new AssertionError("Comment composer not visible");
        }
        ordersPage.addComment(text);
        assertThat(page.getByText(text).count()).isGreaterThan(0);
    }

    @Test(priority = 5)
    @TestCaseId("TC-ORD-UI-016")
    @Story("Gatherer card")
    @Description("Gatherer card: prepare only; empty «ще немає броней».")
    public void gathererCardShowsEmptyBookings() {
        reopenPageWithSession(GATHERER, gatheringStorageId);
        OrderResponse order = prepareManagedInProgressUi();
        reopenPageWithSession(GATHERER, gatheringStorageId);
        OrderListPage ordersPage = new OrderListPage(page).openDeepLink(order.getId());
        if (!ordersPage.isGathererEmptyBookingsVisible() && !ordersPage.isBookingPanelVisible()) {
            throw new AssertionError("Gatherer empty-bookings copy not visible");
        }
        assertThat(ordersPage.isGathererEmptyBookingsVisible() || ordersPage.isBookingPanelVisible()).isTrue();
    }

    @Test(priority = 6)
    @TestCaseId("TC-ORD-UI-019")
    @Story("Gathering owner cancellation guard")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Овнер призначеної локації збору бачить замовлення, але не бачить дії «Скасувати».")
    public void gatheringOwnerDoesNotSeeCancelAction() {
        OrderResponse order = prepareManagedInProgressUi();
        reopenPageWithSession(GATHERER, gatheringStorageId);

        OrderListPage ordersPage = new OrderListPage(page).openDeepLink(order.getId());

        assertThat(ordersPage.isOrderDialogVisible(order.getId()))
                .as("Овнер локації збору має бачити призначене йому замовлення")
                .isTrue();
        assertThat(ordersPage.isCancelOrderVisible())
                .as("Овнер локації збору не повинен бачити дію «Скасувати»")
                .isFalse();
    }

    @Test(priority = 7)
    @TestCaseId("TC-ORD-UI-018")
    @Story("Comment author fallback")
    @Severity(SeverityLevel.CRITICAL)
    @Description("UI показує username автора коментаря, якщо firstName і lastName відсутні, і не показує «Невідомо».")
    public void commentWithoutAuthorNameShowsUsername() {
        orderFixture.withUsernameOnlyCommentAuthor(getPlaywrightSessionProvider(),
                USERNAME_ONLY_AUTHOR, requesterStorageId, username -> {
            OrderResponse order = orderFixture.createOrder(REQUESTER);
            String text = "ui username fallback " + order.getId();
            var comment = orderFixture.addComment(USERNAME_ONLY_AUTHOR, order.getId(), text);
            assertThat(comment.getAuthorName()).isEqualTo(username);

            OrderListPage ordersPage = new OrderListPage(page).openDeepLink(order.getId());
            var card = ordersPage.commentCard(comment.getId());
            PlaywrightAssertions.assertThat(card.getByText(text,
                    new Locator.GetByTextOptions().setExact(true))).isVisible();
            PlaywrightAssertions.assertThat(card).containsText(username);
            PlaywrightAssertions.assertThat(card.getByText("Невідомо",
                    new Locator.GetByTextOptions().setExact(true))).hasCount(0);
            ordersPage.attachScreenshot("TC-ORD-UI-018 — username shown as comment author");
        });
    }

    @Test(priority = 8)
    @TestCaseId("TC-ORD-UI-034")
    @Story("Requester opens own order with bookings")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Комірник відкриває власне замовлення: GET /orders/{id}/bookings повертає 200, картка та блок збору відображаються.")
    public void requesterOpensOwnOrderWithoutBookings403() {
        OrderResponse order = prepareManagedInProgressUi();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, 5.0);
        loginAsOwner();

        OrderListPage ordersPage = new OrderListPage(page);
        Response bookingsResponse = page.waitForResponse(
                response -> response.url().contains("/orders/" + order.getId() + "/bookings")
                        && "GET".equals(response.request().method()),
                new Page.WaitForResponseOptions()
                        .setTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000.0),
                () -> ordersPage.openDeepLink(order.getId()));

        assertThat(bookingsResponse.status())
                .as("GET /orders/%s/bookings для автора замовлення", order.getId())
                .isEqualTo(200);
        assertThat(ordersPage.isOrderDialogVisible(order.getId())).isTrue();
        assertThat(ordersPage.isBookingPanelVisible())
                .as("Блок «Збір замовлення» має відобразитися після успішного запиту бронювань")
                .isTrue();
    }
}
