package com.erp.tests.framework;

import com.erp.annotations.TestCaseId;
import org.testng.annotations.*;

public class DiscoveryFixture {
    @DataProvider public Object[][] values() {return new Object[][]{{1},{2}};}
    @Test(groups="keep",dataProvider="values") @TestCaseId({"api-a","UI-B","API-A"})
    public void pay(int value) {}
    @Test(groups="keep",dependsOnMethods="pay") public void receipt() {}
    @Test(groups="excluded") @TestCaseId("EXTRA") public void omitted() {}
    @Test(groups="keep",enabled=false) @TestCaseId("OFF") public void disabled() {}
}
