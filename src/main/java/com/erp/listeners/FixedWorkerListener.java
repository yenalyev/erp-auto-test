package com.erp.listeners;

import com.erp.utils.helpers.TestCaseIdExtractor;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.*;
import org.testng.xml.XmlSuite;
import org.testng.xml.internal.Parser;

import java.io.File;
import java.util.*;

/** Only the aggregate must cover every requested ID. A worker may have no matching methods. */
public final class FixedWorkerListener implements IAlterSuiteListener, IInvokedMethodListener {
    private Set<String> allowed=Set.of();

    @Override public void alter(List<XmlSuite> suites) {
        try {
            allowed=Set.of(new ObjectMapper().readValue(new File(System.getProperty("runner.fixed.ids")),String[].class));
            var source=new Parser(System.getProperty("runner.fixed.source")).parseToList();
            if (allowed.isEmpty() || suites.size()!=1 || source.size()!=1) throw new IllegalStateException();
            ProcessSuiteListener.restrict(suites.getFirst(),source.getFirst(),allowed,new HashMap<>(),true);
        } catch (Exception e) {
            throw new IllegalStateException("Invalid worker selection",e);
        }
    }

    @Override public void beforeInvocation(IInvokedMethod method,ITestResult result) {
        if (method.isTestMethod() && TestCaseIdExtractor.getTestCaseIds(result).stream()
                .noneMatch(id->allowed.contains(id.toUpperCase(Locale.ROOT))))
            throw new SkipException("Outside the fixed selection");
    }
}
