package com.erp.tests.framework;

import com.erp.annotations.TestCaseId;
import org.testng.annotations.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Only adapter-fixture.xml loads these methods. No ERP or TCMS dependency. */
public class ExecutionAdapterFixture {
    @DataProvider(name="inputs") public Object[][] inputs(){return new Object[][]{{1},{2}};}
    @Test(dataProvider="inputs") @TestCaseId({"API-22","IGNORED-ALIAS"})
    public void api(int input){ assertThat(input).isPositive(); }
    @Test @TestCaseId("UI-22") public void ui(){ assertThat(System.getenv("TCM_API_TOKEN")).isNull(); }
    @Test @TestCaseId("OTHER") public void other(){ throw new AssertionError("Unselected method"); }
    @Test @TestCaseId("DUPLICATE") public void first(){}
    @Test @TestCaseId("DUPLICATE") public void second(){}
}
