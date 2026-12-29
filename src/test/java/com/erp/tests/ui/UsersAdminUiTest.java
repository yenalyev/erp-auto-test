package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.user.UserDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.request.UserRequest;
import com.erp.models.response.UserModelResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ProductionPage;
import com.erp.pages.UsersAdminPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.PollUtils;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.Cookie;
import com.microsoft.playwright.options.RequestOptions;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Happy-path UI flows for admin user management (/users).
 */
@Slf4j
@Epic("Administration")
@Feature("User management")
@Story("Happy path")
public class UsersAdminUiTest extends BaseUITest {

    private static final String UI_USER_PREFIX = "ui-usr-";

    private UserFixture userFixture;
    private AccessFixture accessFixture;
    private UserModelResponse arrangedUser;
    private final List<String> tableUserIds = new ArrayList<>();

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        userFixture = new UserFixture(testContext, apiExecutor);
        accessFixture = new AccessFixture(testContext, apiExecutor);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupUsers() {
        if (userFixture == null) return;
        userFixture.deactivateTrackedUsers();
        arrangedUser = null;
        try {
            if (TestArtifactCleanup.shouldSkipApiCleanup()) return;
            SoftAssertions.assertSoftly(soft -> {
                for (String id : tableUserIds) {
                    soft.assertThat(userFixture.getUser(UserRole.ADMIN, id).isEnabled())
                            .as("Cleanup deactivated test profile %s", id).isFalse();
                }
            });
        } finally {
            tableUserIds.clear();
        }
    }

    @Test
    @TestCaseId("TC-UI-USR-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("ADMIN: landing /users — заголовок, таб Користувачі, колонки таблиці, кнопка «Новий користувач»")
    public void usersListLanding() {
        prepareAdminSession();
        UsersAdminPage usersPage = new UsersAdminPage(page).open();

        assertThat(usersPage.isListPageLoaded()).isTrue();
        assertThat(usersPage.isUsersTabVisible()).isTrue();
        assertThat(usersPage.areUserTableHeadersVisible()).isTrue();
        assertThat(usersPage.isNewUserButtonVisible()).isTrue();
        usersPage.attachScreenshot("TC-UI-USR-001 — users list landing");
    }

    @Test(groups = "users-table")
    @TestCaseId("TC-UI-USR-TABLE-001")
    @Description("A long uninterrupted login and a long name with rank wrap inside their cells at desktop widths.")
    public void longLoginAndNameWrap() {
        String login = tableMarker() + "longlogin".repeat(5);
        String firstName = "Олександра-Вікторія";
        String lastName = "Великомихайлівська";
        String rank = "Головний сержант підрозділу";
        String fullName = firstName + " " + lastName;
        String nameAndRank = fullName + " · " + rank;
        UserRequest request = UserDataFactory.testProfile(login).firstName(firstName).lastName(lastName).rank(rank).build();
        UserModelResponse profile = createTableUser(request);
        if (!rank.equals(profile.getRank())) {
            userFixture.updateUser(UserRole.ADMIN, profile.getId(), request);
        }
        String storedRank = userFixture.getUser(UserRole.ADMIN, profile.getId()).getRank();
        UsersAdminPage users = openUsersTable(2048, login);
        Locator link = users.profileLink(login);
        Locator nameCell = users.userListRow(profile.getId()).locator("td")
                .filter(new Locator.FilterOptions().setHasText(fullName));

        SoftAssertions.assertSoftly(soft -> {
            soft.assertThat(storedRank).as("Звання, перечитане з API профілю").isEqualTo(rank);
            assertThat(link).isVisible();
            for (int width : new int[]{2048, 1280}) {
                page.setViewportSize(width, 900);
                users.attachScreenshot("TC-UI-USR-TABLE-001 — wrap at " + width + " px");
                soft.check(() -> assertWrapped(users.textLayout(link), "Логін", width));
                soft.check(() -> assertWrapped(users.textLayout(nameCell), "Ім'я · звання", width));
                soft.check(() -> assertThat(nameCell).hasText(nameAndRank));
            }
            Allure.step("Відкрити профіль за перенесеним логіном", () -> {
                link.click();
                users.waitForUserDetailLoaded(login);
            });
        });
    }

    @Test(groups = "users-table")
    @TestCaseId("TC-UI-USR-TABLE-002")
    @Description("Each desktop sort changes the real order of filtered records in both directions. Compare distinct timestamps and retain the row with no activity.")
    public void sortsFilteredUsersByAllFiveColumns() {
        String marker = tableMarker();
        String password = "Autotest1!" + UUID.randomUUID();
        UserModelResponse c = createActiveTableUser(marker + "c", "Анна", "Яремчук", password);
        String earlierActivity = recordPageView(c, password);
        UserModelResponse a = createActiveTableUser(marker + "a", "Богдан", "Шевчук", password);
        String laterActivity = recordPageView(a, password);
        UserModelResponse b = createTableUser(UserDataFactory.testProfile(marker + "b")
                .firstName("Анна").lastName("Бойко").build());
        userFixture.updateUser(UserRole.ADMIN, b.getId(), UserDataFactory.deactivated(b));
        assertThat(Instant.parse(earlierActivity)).isBefore(Instant.parse(laterActivity));
        assertThat(userFixture.getUser(UserRole.ADMIN, b.getId()).getLastActivityAt()).isNull();

        UsersAdminPage users = openUsersTable(2048, marker);
        users.attachScreenshot("TC-UI-USR-TABLE-002 — five desktop sort controls");
        List<String> ids = List.of(a.getId(), b.getId(), c.getId());
        page.waitForCondition(() -> users.visibleUserListIds().size() == ids.size());
        assertThat(users.visibleUserListIds()).containsExactlyInAnyOrderElementsOf(ids);

        SoftAssertions.assertSoftly(soft -> {
            soft.check(() -> checkColumnSort(users, marker, "Логін", List.of("username"), ids, ids.reversed(), false));
            soft.check(() -> checkColumnSort(users, marker, "Ім'я · звання", List.of("firstName", "lastName"),
                    List.of(b.getId(), c.getId(), a.getId()), List.of(a.getId(), c.getId(), b.getId()), false));
            soft.check(() -> checkColumnSort(users, marker, "Статус", List.of("enabled"),
                    List.of(b.getId(), a.getId(), c.getId()), List.of(a.getId(), c.getId(), b.getId()), false));
            soft.check(() -> checkColumnSort(users, marker, "Створено", List.of("createdTimestamp"),
                    List.of(c.getId(), a.getId(), b.getId()), List.of(b.getId(), a.getId(), c.getId()), false));
            soft.check(() -> checkColumnSort(users, marker, "Остання активність", List.of("lastActivityAt"),
                    List.of(c.getId(), a.getId()), List.of(a.getId(), c.getId()), true));
        });
        assertThat(users.visibleUserListIds()).containsExactlyInAnyOrderElementsOf(ids);
    }

    @Test(groups = "users-table")
    @TestCaseId("TC-UI-USR-TABLE-003")
    @Description("The full table uses the wide viewport, merges related fields at intermediate widths and switches to sortable cards on mobile.")
    public void adaptsUsersTableAcrossViewports() {
        String marker = tableMarker();
        UserModelResponse a = createTableUser(UserDataFactory.testProfile(marker + "a")
                .firstName("Олена").lastName("Тест").build());
        UserModelResponse b = createTableUser(UserDataFactory.testProfile(marker + "b")
                .firstName("Іван").lastName("Тест").build());
        UsersAdminPage users = openUsersTable(2048, marker);
        Locator table = users.userListTable();
        Locator row = users.userListRow(a.getId());
        assertThat(row).isVisible();
        users.attachScreenshot("TC-UI-USR-TABLE-003 — full at 2048 px");
        assertThat(users.userTableHeaders()).hasText(new String[]{"Логін", "Ім'я · звання", "Підрозділ",
                "Примітки", "Доступ", "Область", "Статус", "Створено", "Остання активність"});
        double fullWidth = assertLayoutFits(users, table, 2048);

        page.setViewportSize(1536, 900);
        Locator dates = page.getByTestId("users-sort-dates");
        assertThat(dates).isVisible();
        users.attachScreenshot("TC-UI-USR-TABLE-003 — compact at 1536 px");
        assertThat(users.userTableHeaders()).hasCount(8);
        assertThat(row).containsText("Олена Тест");
        double compactWidth = assertLayoutFits(users, table, 1536);
        assertThat(fullWidth).as("Full table should grow with the available desktop width")
                .isGreaterThan(compactWidth);
        dates.click();
        assertThat(page.getByTestId("users-sort-dates-createdTimestamp-asc")).isVisible();
        assertThat(page.getByTestId("users-sort-dates-lastActivityAt-desc")).isVisible();
        page.keyboard().press("Escape");

        page.setViewportSize(1280, 900);
        Locator loginAndStatus = page.getByTestId("users-sort-login");
        assertThat(loginAndStatus).isVisible();
        users.attachScreenshot("TC-UI-USR-TABLE-003 — narrow at 1280 px");
        assertThat(users.userTableHeaders()).hasCount(5);
        assertThat(row.locator("td").first()).containsText("Активний");
        assertLayoutFits(users, table, 1280);
        loginAndStatus.click();
        assertThat(page.getByTestId("users-sort-login-username-asc")).isVisible();
        assertThat(page.getByTestId("users-sort-login-enabled-desc")).isVisible();
        page.keyboard().press("Escape");

        for (int width : new int[]{768, 375}) {
            page.setViewportSize(width, 900);
            assertThat(table).hasCount(0);
            assertThat(row).containsText("Олена Тест");
            assertThat(row).containsText("Остання активність");
            users.attachScreenshot("TC-UI-USR-TABLE-003 — cards at " + width + " px");
            assertLayoutFits(users, row, width);
        }
        Locator sort = page.getByTestId("users-cards-sort");
        sort.click();
        Locator descending = page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions().setName("Логін ↓").setExact(true));
        var sorted = users.waitForUserSort(marker, descending::click);
        assertThat(sorted.status()).isEqualTo(200);
        assertThat(sortParameters(sorted.url())).containsExactly("username,desc");
        assertUserOrder(users, List.of(b.getId(), a.getId()), false);

        page.setViewportSize(2048, 900);
        assertThat(users.userTableHeaders()).hasCount(9);
        assertUserOrder(users, List.of(b.getId(), a.getId()), false);
    }

    @Test
    @TestCaseId("TC-UI-USR-002")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN: фільтр «Пошук за логіном» показує створеного користувача")
    public void searchFilterByUsername() {
        arrangedUser = arrangeUser(UI_USER_PREFIX + "search-");
        prepareAdminSession();

        UsersAdminPage usersPage = new UsersAdminPage(page).open()
                .searchByUsername(arrangedUser.getUsername());

        assertThat(usersPage.isUsernameVisibleInTable(arrangedUser.getUsername())).isTrue();
        usersPage.attachScreenshot("TC-UI-USR-002 — search filter");
    }

    @Test
    @TestCaseId("TC-UI-USR-003")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN: фільтр «Всі локації...» не ламає сторінку списку")
    public void storageFilterUpdatesTable() {
        prepareAdminSession();
        UsersAdminPage usersPage = new UsersAdminPage(page).open().selectFirstStorageFilter();

        assertThat(usersPage.isListPageLoaded()).isTrue();
        assertThat(usersPage.areUserTableHeadersVisible()).isTrue();
        usersPage.attachScreenshot("TC-UI-USR-003 — storage filter");
    }

    @Test
    @TestCaseId("TC-UI-USR-011")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Очікуваний контракт: фільтр «Роль» на /users підтримує мультивибір "
            + "(об'єднання користувачів вибраних ролей), поєднання з пошуком і очищення.")
    public void roleFilterSupportsMultipleRolesAndClear() {
        String prefix = UI_USER_PREFIX + "role-filter-" + System.currentTimeMillis() + "-";
        UserModelResponse viewer = arrangeUser(prefix + "viewer-");
        UserModelResponse crewReader = arrangeUser(prefix + "crew-");
        UserModelResponse withoutRole = arrangeUser(prefix + "none-");
        long storageId = ConfigProvider.getPrimaryTestLocationId();
        accessFixture.ensureGrants(viewer.getId(),
                List.of(UserFixture.BUSINESS_UNIT_VIEWER_ROLE_NAME), List.of(),
                GrantScopeKind.LOCATION, storageId);
        accessFixture.ensureGrants(crewReader.getId(),
                List.of(UserFixture.CREW_READ_ROLE_NAME), List.of(),
                GrantScopeKind.LOCATION, storageId);

        prepareAdminSession();
        UsersAdminPage usersPage = new UsersAdminPage(page).open().searchByUsername(prefix);
        assertThat(usersPage.isUsernameVisibleInTable(viewer.getUsername())).isTrue();
        assertThat(usersPage.isUsernameVisibleInTable(crewReader.getUsername())).isTrue();
        assertThat(usersPage.isUsernameVisibleInTable(withoutRole.getUsername())).isTrue();
        assertThat(usersPage.isRoleFilterVisible())
                .as("На сторінці «Користувачі» має бути фільтр «Роль»")
                .isTrue();

        usersPage.selectRoleFilter(UserFixture.BUSINESS_UNIT_VIEWER_ROLE_NAME);
        assertThat(usersPage.isUsernameVisibleInTable(viewer.getUsername())).isTrue();
        assertThat(usersPage.isUsernameVisibleInTable(crewReader.getUsername())).isFalse();
        assertThat(usersPage.isUsernameVisibleInTable(withoutRole.getUsername())).isFalse();

        usersPage.selectRoleFilter(UserFixture.CREW_READ_ROLE_NAME);
        assertThat(usersPage.isUsernameVisibleInTable(viewer.getUsername())).isTrue();
        assertThat(usersPage.isUsernameVisibleInTable(crewReader.getUsername())).isTrue();
        assertThat(usersPage.isUsernameVisibleInTable(withoutRole.getUsername())).isFalse();

        usersPage.clearFilters().searchByUsername(prefix);
        assertThat(usersPage.isUsernameVisibleInTable(withoutRole.getUsername())).isTrue();
        usersPage.attachScreenshot("TC-UI-USR-011 — role multiselect and clear");
    }

    @Test
    @TestCaseId("TC-UI-USR-004")
    @Severity(SeverityLevel.CRITICAL)
    @Description("ADMIN: створення користувача — діалог з credentials, redirect на /users, login у таблиці")
    public void createUserHappyPath() {
        prepareAdminSession();
        String username = UI_USER_PREFIX + "create-" + System.currentTimeMillis();

        UsersAdminPage usersPage = new UsersAdminPage(page).open()
                .clickNewUser()
                .fillCreateForm(username, "UI", "Create")
                .submitCreate()
                .assertCredentialsDialogVisible();

        assertThat(usersPage.credentialsDialogShowsUsername(username)).isTrue();

        usersPage.dismissCredentialsDialog()
                .searchByUsername(username);

        assertThat(usersPage.isUsernameVisibleInTable(username)).isTrue();
        usersPage.attachScreenshot("TC-UI-USR-004 — create user");

        userFixture.trackUserByUsername(username);
    }

    @Test
    @TestCaseId("TC-UI-USR-005")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN: перегляд користувача — форма з заповненими полями")
    public void viewUserDetail() {
        arrangedUser = arrangeUser(UI_USER_PREFIX + "view-");
        prepareAdminSession();

        UsersAdminPage usersPage = new UsersAdminPage(page).open()
                .searchByUsername(arrangedUser.getUsername())
                .clickUsernameLink(arrangedUser.getUsername());

        assertThat(usersPage.getFirstNameFieldValue()).contains(arrangedUser.getFirstName());
        usersPage.attachScreenshot("TC-UI-USR-005 — view user");
    }

    @Test
    @TestCaseId("TC-UI-USR-006")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN: редагування імені користувача — збереження та оновлення у таблиці")
    public void editUserFirstName() {
        arrangedUser = arrangeUser(UI_USER_PREFIX + "edit-");
        prepareAdminSession();
        String updatedFirstName = "Edited" + System.currentTimeMillis();

        UsersAdminPage usersPage = new UsersAdminPage(page).open()
                .searchByUsername(arrangedUser.getUsername())
                .clickUsernameLink(arrangedUser.getUsername());

        assertThat(usersPage.isFirstNameFieldEditable()).isTrue();

        usersPage.updateFirstName(updatedFirstName).saveUser()
                .searchByUsername(arrangedUser.getUsername())
                .clickUsernameLink(arrangedUser.getUsername());

        assertThat(usersPage.getFirstNameFieldValue()).contains(updatedFirstName);
        usersPage.attachScreenshot("TC-UI-USR-006 — edit user");
    }

    @Test
    @TestCaseId("TC-UI-USR-010")
    @Severity(SeverityLevel.CRITICAL)
    @Description("ADMIN: збереження профілю не змінює DB-backed access grants користувача")
    public void profileSavePreservesAccessGrants() {
        arrangedUser = arrangeUser(UI_USER_PREFIX + "profile-access-");
        long storageId = ConfigProvider.getPrimaryTestLocationId();
        accessFixture.ensureGrants(arrangedUser.getId(),
                List.of(UserFixture.BUSINESS_UNIT_VIEWER_ROLE_NAME), List.of(),
                GrantScopeKind.LOCATION, storageId);

        prepareAdminSession();
        UsersAdminPage usersPage = new UsersAdminPage(page).open()
                .searchByUsername(arrangedUser.getUsername())
                .clickUsernameLink(arrangedUser.getUsername());
        usersPage.openAccessTab();
        assertThat(usersPage.isAccessGrantVisible(UserFixture.BUSINESS_UNIT_VIEWER_ROLE_NAME)).isTrue();

        usersPage.openProfileTab().updateFirstName("AccessSafe" + System.currentTimeMillis());
        usersPage.saveUser()
                .searchByUsername(arrangedUser.getUsername())
                .clickUsernameLink(arrangedUser.getUsername())
                .openAccessTab();
        assertThat(usersPage.isAccessGrantVisible(UserFixture.BUSINESS_UNIT_VIEWER_ROLE_NAME)).isTrue();
        assertThat(accessFixture.grants(arrangedUser.getId(), false)).hasSize(1);
        usersPage.attachScreenshot("TC-UI-USR-010 — grants preserved after profile save");
    }

    @Test
    @TestCaseId("TC-UI-USR-007")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN: сторінка «Ролі» показує canonical permissions системної ролі")
    public void rolesTabShowsAdministratorPermissions() {
        prepareAdminSession();

        UsersAdminPage usersPage = new UsersAdminPage(page).open()
                .openRolesTab()
                .clickRoleName(UsersAdminPage.ADMINISTRATOR_ROLE);

        assertThat(usersPage.getVisibleRolePermissions())
                .isNotEmpty()
                .anyMatch(p -> p.contains("."));
        usersPage.attachScreenshot("TC-UI-USR-007 — role permissions");
    }

    @Test
    @TestCaseId("TC-UI-USR-008")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN: навігація через sidebar «Користувачі та ролі» → /users")
    public void sidebarNavigationToUsers() {
        prepareAdminSession();
        openProductionWithSidebar();

        new AppSidebarPage(page).openCollapsiblePath("Доступ", UsersAdminPage.LIST_PATH);

        UsersAdminPage usersPage = new UsersAdminPage(page).waitForListLoaded();

        assertThat(usersPage.isOnUsersListPath()).isTrue();
        assertThat(usersPage.isListPageLoaded()).isTrue();
        usersPage.attachScreenshot("TC-UI-USR-008 — sidebar navigation");
    }

    @Test
    @TestCaseId("TC-UI-USR-009")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN: на картці користувача список ролей видимий повністю (без перекриття UI)")
    public void userRolesListNotObscuredByUi() {
        arrangedUser = userFixture.createTestUserWithManyRoles(UI_USER_PREFIX + "roles-");
        List<String> roleNames = accessFixture.grants(arrangedUser.getId(), false).stream()
                .filter(grant -> grant.getRole() != null)
                .map(grant -> grant.getRole().getName())
                .toList();
        assertThat(roleNames)
                .as("Arrange: user must have ≥%d assigned roles", UserFixture.MIN_ROLES_FOR_LIST_OVERFLOW)
                .hasSizeGreaterThanOrEqualTo(UserFixture.MIN_ROLES_FOR_LIST_OVERFLOW);

        prepareAdminSession();

        UsersAdminPage usersPage = new UsersAdminPage(page).open()
                .searchByUsername(arrangedUser.getUsername())
                .clickUsernameLink(arrangedUser.getUsername())
                .openAccessTab();

        assertThat(roleNames).allMatch(usersPage::isAccessGrantVisible);

        usersPage.attachScreenshot("TC-UI-USR-009 — roles list layout");
    }

    private UserModelResponse arrangeUser(String prefix) {
        return userFixture.createTestUser(prefix);
    }

    private static String tableMarker() {
        String prefix = ConfigProvider.isIsolatedLocalWorker() ? "autotest-ui-ut-" : "ui-ut-";
        return prefix + UUID.randomUUID().toString().substring(0, 8) + "-";
    }

    private UserModelResponse createTableUser(UserRequest request) {
        UserModelResponse profile = userFixture.createTestUser(request);
        tableUserIds.add(profile.getId());
        return profile;
    }

    private UserModelResponse createActiveTableUser(String login, String firstName, String lastName, String password) {
        UserRequest request = UserDataFactory.testProfile(login).firstName(firstName).lastName(lastName).build();
        UserModelResponse profile = userFixture.createLoginCapableTestUser(request, getPlaywrightSessionProvider(),
                password);
        tableUserIds.add(profile.getId());
        return profile;
    }

    private String recordPageView(UserModelResponse user, String password) {
        var provider = getPlaywrightSessionProvider();
        var cookies = provider.getSession(user.getUsername(), password);
        try (var context = provider.getBrowser().newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true))) {
            context.addCookies(cookies.entrySet().stream()
                    .map(entry -> new Cookie(entry.getKey(), entry.getValue())
                            .setDomain(sessionCookieDomain()).setPath("/"))
                    .toList());
            var response = context.request().post(ConfigProvider.getBackendUrl() + "/api/v1/analytics/page-view",
                    RequestOptions.create().setData(Map.of("pageUrl", "/", "screenWidth", 2048, "screenHeight", 900)));
            assertThat(response.status()).as("Page-view accepted for %s", user.getUsername()).isEqualTo(202);
        }
        return PollUtils.waitUntil(() -> userFixture.getUser(UserRole.ADMIN, user.getId()),
                profile -> profile.getLastActivityAt() != null, 15_000, "Recorded page-view activity").getLastActivityAt();
    }

    private UsersAdminPage openUsersTable(int width, String search) {
        prepareAdminSession();
        page.setViewportSize(width, 900);
        UsersAdminPage users = new UsersAdminPage(page).open();
        users.waitForUserSort(search, () -> users.searchByUsername(search));
        return users;
    }

    private static void assertWrapped(UsersAdminPage.TextLayout layout, String column, int width) {
        assertThat(layout.lines()).as("%s wraps at %s px", column, width).isGreaterThan(1);
        assertThat(layout.insideCell()).as("%s stays in its cell at %s px", column, width).isTrue();
    }

    private static double assertLayoutFits(UsersAdminPage users, Locator content, int width) {
        var layout = users.listLayout(content);
        Allure.addAttachment("Layout at " + width + " CSS px", layout.toString());
        assertThat(layout.insideViewport()).as("Users list fits the viewport at %s px", width).isTrue();
        assertThat(layout.horizontalOverflow()).as("Users list horizontal overflow at %s px", width).isLessThanOrEqualTo(1);
        return layout.width();
    }

    @Step("Перевірити обидва напрями сортування за колонкою {column}")
    private void checkColumnSort(UsersAdminPage users, String search, String column, List<String> keys,
                                 List<String> ascending, List<String> descending, boolean ignoreMissingActivity) {
        Locator button = users.userSortButton(column);
        assertThat(button).isVisible();
        Set<String> directions = new HashSet<>();
        for (int click = 0; click < 2; click++) {
            var response = users.waitForUserSort(search, button::click);
            assertThat(response.status()).as("%s sort response", column).isEqualTo(200);
            List<String> params = sortParameters(response.url());
            String direction = params.isEmpty() ? "" : params.getFirst().split(",", 2)[1];
            assertThat(direction).isIn("asc", "desc");
            assertThat(params).containsExactlyElementsOf(keys.stream().map(key -> key + "," + direction).toList());
            directions.add(direction);
            List<String> expected = direction.equals("asc") ? ascending : descending;
            assertUserOrder(users, expected, ignoreMissingActivity);
            users.attachScreenshot("TC-UI-USR-TABLE-002 — " + column + " " + direction);
        }
        assertThat(directions).containsExactlyInAnyOrder("asc", "desc");
    }

    private void assertUserOrder(UsersAdminPage users, List<String> expected, boolean ignoreMissingActivity) {
        try {
            page.waitForCondition(() -> orderedIds(users, expected, ignoreMissingActivity).equals(expected),
                    new Page.WaitForConditionOptions().setTimeout(3000));
        } catch (TimeoutError failure) {
            assertThat(orderedIds(users, expected, ignoreMissingActivity))
                    .as("Rendered user order").containsExactlyElementsOf(expected);
        }
    }

    private static List<String> orderedIds(UsersAdminPage users, List<String> expected, boolean ignoreMissingActivity) {
        List<String> ids = users.visibleUserListIds();
        return ignoreMissingActivity ? ids.stream().filter(expected::contains).toList() : ids;
    }

    private static List<String> sortParameters(String url) {
        String query = URI.create(url).getRawQuery();
        return Arrays.stream(query.split("&"))
                .map(parameter -> URLDecoder.decode(parameter, StandardCharsets.UTF_8))
                .filter(parameter -> parameter.startsWith("sort=") || parameter.startsWith("sort[]="))
                .map(parameter -> parameter.substring(parameter.indexOf('=') + 1))
                .toList();
    }

    private void prepareAdminSession() {
        injectAllLocationsView(UserRole.ADMIN);
        Map<String, String> cookies = getPlaywrightSessionProvider()
                .getSession(UserRole.ADMIN.getUsername(), UserRole.ADMIN.getPassword());
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
    }

    private void openProductionWithSidebar() {
        page.navigate(ConfigProvider.getBaseUrl() + "/production");
        new ProductionPage(page).waitForLoaded();
        new AppSidebarPage(page).waitForSidebarLoaded();
    }
}
