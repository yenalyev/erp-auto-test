package com.erp.tests.framework;

import com.erp.annotations.TestCaseId;
import com.erp.listeners.ProcessSuiteListener;
import com.erp.utils.helpers.TcmScopeContext;
import org.testng.TestNG;
import org.testng.annotations.Test;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ProcessSuiteListenerTest {
    public static class Fixture {
        static final List<String> called = new ArrayList<>();
        @Test @TestCaseId({"TC-A","TC-ALIAS"}) public void selected() { called.add("A"); }
        @Test @TestCaseId("TC-B") public void unrelated() { called.add("B"); }
        @Test public void unlinked() { called.add("unlinked"); }
    }

    private XmlSuite source() {
        XmlSuite suite = new XmlSuite();
        suite.setName("Synthetic");
        XmlTest test = new XmlTest(suite);
        test.setName("Fixture");
        test.setXmlClasses(new ArrayList<>(List.of(new XmlClass(Fixture.class))));
        return suite;
    }

    @Test public void restrictsToMatchingMethodsAndRejectsIncompleteSelection() {
        XmlSuite target = new XmlSuite();
        target.setName("Selected");
        assertThatThrownBy(() -> ProcessSuiteListener.restrict(target, source(), Set.of("MISSING","TC-A")))
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> ProcessSuiteListener.restrict(target, source(), Set.of()))
                .isInstanceOf(IllegalStateException.class);
        Set<String> ids = Set.of("TC-ALIAS");
        ProcessSuiteListener.restrict(target, source(), ids);
        TcmScopeContext.set(null, null, 1L, ids);
        try {
            Fixture.called.clear();
            TestNG engine = new TestNG(false);
            engine.setUseDefaultListeners(false);
            engine.setXmlSuites(List.of(target));
            engine.run();
            assertThat(Fixture.called).containsExactly("A");
        } finally {
            TcmScopeContext.clear();
        }
    }
}
