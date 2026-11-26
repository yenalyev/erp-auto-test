package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.CrewMovesFixture;
import com.erp.fixtures.CrewMovesSourceFixture;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.assertj.core.api.SoftAssertions;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Crews")
@Feature("Crew movement history")
public class CrewMovesSourceE2eTest extends StorageApiTestBase {
    private CrewMovesFixture data;
    private CrewMovesSourceFixture source;

    @BeforeMethod(alwaysRun = true)
    public void prepareSource() throws SQLException {
        if (!Boolean.getBoolean("crew.moves.source.e2e.enabled"))
            throw new SkipException("Global DEV sync opt-in: crew.moves.source.e2e.enabled=true");
        assertThat(System.getProperty("env")).isEqualTo("dev");
        if (getDbHelper() == null) throw new SkipException("Requires use.database=true");
        data = new CrewMovesFixture(getDbHelper().getConnection(), storageFixture);
        data.prepare(ConfigProvider.getPrimaryTestLocationId());
        source = new CrewMovesSourceFixture(getDbHelper().getConnection(), data);
        source.preparePlanning();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupSource() throws SQLException {
        try { if (source != null) source.close(); }
        finally {
            source = null;
            if (data != null) { try { data.close(); } finally { data = null; } }
        }
    }

    @Test @TestCaseId("TC-CMOV-SRC-001")
    @Description("Owned planning replica: change today's imp.vw_cs_watch_schedule position A→B, POST syncTeams, verify real storage parent/history, replay sync without duplicate. External planning UI/ETL transport is outside this seam.")
    public void planningPositionChangeCreatesOneHistoryPeriod() throws SQLException {
        var siblingBefore = history(data.crewB.getName());
        source.changePlanningToPointB();
        sync();
        assertThat(storageFixture.getById(UserRole.ADMIN, data.crewA.getId()).getParent().getId()).isEqualTo(data.pointB.getId());
        var after = history(data.crewA.getName());
        assertThat(after).hasSize(4);
        assertThat(((Number) after.getFirst().get("positionId")).longValue()).isEqualTo(data.pointB.getId());
        sync();
        assertThat(history(data.crewA.getName())).isEqualTo(after);
        assertThat(history(data.crewB.getName())).isEqualTo(siblingBefore);
    }

    @Test @TestCaseId("TC-CMOV-SRC-002")
    @Description("Відомий дефект за кодом: NEW Fight flight at B while planning and crew remain at A must create a B movement. Current SyncTeamProcess creates write-off but never reparents the crew from flight position. Source seam: owned crew.team_flight_log after import; no external Fight data changed.")
    public void flightFromNewPointCreatesHistoryWithoutPlanningChange() throws SQLException {
        var siblingBefore = history(data.crewB.getName());
        source.prepareFlightAtPointB();
        sync();
        assertThat(source.flightStatus()).as("owned flight must actually be processed before checking movement").isEqualTo("CREATED");
        var after = history(data.crewA.getName());
        assertThat(after).hasSize(4);
        assertThat(((Number) after.getFirst().get("positionId")).longValue()).isEqualTo(data.pointB.getId());
        sync();
        assertThat(history(data.crewA.getName())).isEqualTo(after);
        assertThat(history(data.crewB.getName())).isEqualTo(siblingBefore);
    }

    @Test @TestCaseId("TC-CMOV-SRC-003")
    @Description("Owned post-import Fight flight from the unchanged point A is processed but produces no new movement or unread count. Replaying sync is idempotent; sibling history is unchanged.")
    public void flightFromSamePointDoesNotCreateMovement() throws SQLException {
        var before = history(data.crewA.getName());
        var sibling = history(data.crewB.getName());
        long beforeCount = count();
        source.prepareFlightAt(data.pointA.getName());
        sync();
        assertThat(source.flightStatus()).isEqualTo("CREATED");
        assertThat(history(data.crewA.getName())).isEqualTo(before);
        assertThat(count()).isEqualTo(beforeCount);
        sync();
        assertThat(history(data.crewA.getName())).isEqualTo(before);
        assertThat(history(data.crewB.getName())).isEqualTo(sibling);
        assertThat(count()).isEqualTo(beforeCount);
    }

    @DataProvider public Object[][] sourceOrders() { return new Object[][] {{false}, {true}}; }

    @Test(dataProvider = "sourceOrders") @TestCaseId("TC-CMOV-SRC-004")
    @Description("Owned imported source seams in both orders: planning then Fight, or Fight then planning, report the same A→B movement. Exactly one new B period/count increment is allowed across both sources and replay. Відомий дефект: Fight-only movement is currently missing.")
    public void planningAndFlightDeduplicateSameMovement(boolean flightFirst) throws SQLException {
        var sibling = history(data.crewB.getName());
        long beforeCount = count();
        if (flightFirst) source.prepareFlightAtPointB(); else source.changePlanningToPointB();
        sync();
        if (flightFirst) assertThat(source.flightStatus()).isEqualTo("CREATED");
        var first = history(data.crewA.getName());
        assertThat(first).hasSize(4);
        assertThat(count()).isEqualTo(beforeCount + 1);
        if (flightFirst) source.changePlanningToPointB(); else source.prepareFlightAtPointB();
        sync();
        assertThat(source.flightStatus()).isEqualTo("CREATED");
        assertThat(history(data.crewA.getName())).isEqualTo(first);
        assertThat(count()).isEqualTo(beforeCount + 1);
        sync();
        assertThat(history(data.crewA.getName())).isEqualTo(first);
        assertThat(history(data.crewB.getName())).isEqualTo(sibling);
        assertThat(count()).isEqualTo(beforeCount + 1);
    }

    @Test @TestCaseId("TC-CMOV-SRC-005")
    @Description("Відомий дефект: after PUT {date: today}, a real planning sync to B on the same day must create an unread event and increment count. Actual source sync, no storage_a mutation in the action; sibling unchanged.")
    public void planningMoveAfterIgnoreCreatesNewUnreadEvent() throws SQLException {
        var sibling = history(data.crewB.getName());
        var today = data.databaseToday();
        assertThat(apiExecutor.execute(ApiEndpointDefinition.CREW_PUT_MANAGED_UNTIL, UserRole.ADMIN,
                Map.of("date", today.toString()), data.crewA.getId()).statusCode()).isEqualTo(200);
        assertThat(count()).isEqualTo(1);
        source.changePlanningToPointB();
        sync();
        var after = history(data.crewA.getName());
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(after).hasSize(4);
        softly.assertThat(after.stream().filter(r -> today.toString().equals(r.get("fromDate"))).toList())
                .singleElement().satisfies(r -> {
                    softly.assertThat(((Number) r.get("positionId")).longValue()).isEqualTo(data.pointB.getId());
                    softly.assertThat(r.get("processed")).isEqualTo(false);
                });
        softly.assertThat(count()).isEqualTo(2);
        softly.assertThat(history(data.crewB.getName())).isEqualTo(sibling);
        softly.assertAll();
    }

    private long count() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_UNPROCESSED_MOVES_COUNT,
                UserRole.ADMIN, Map.of("parentStorageId", data.root.getId()));
        assertThat(response.statusCode()).isEqualTo(200);
        return Long.parseLong(response.asString());
    }

    private void sync() {
        assertThat(apiExecutor.execute(ApiEndpointDefinition.FAITA_DEV_SYNC_TEAMS_POST, UserRole.ADMIN).statusCode())
                .as("global DEV sync endpoint").isEqualTo(200);
    }
    private List<Map<String, Object>> history(String crewName) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_MOVES, UserRole.ADMIN,
                Map.of("parentStorageId", data.root.getId(), "crewName", crewName, "size", 100));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content");
    }
}
