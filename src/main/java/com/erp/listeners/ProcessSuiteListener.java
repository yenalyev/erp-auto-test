package com.erp.listeners;

import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.TcmApiClient;
import com.erp.utils.helpers.TcmScopeContext;
import com.erp.utils.helpers.TestCaseIdExtractor;
import org.testng.IAlterSuiteListener;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlInclude;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;
import org.testng.xml.internal.Parser;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/** Only registered by the dedicated process entry point. Resolve before running any fixtures. */
public class ProcessSuiteListener implements IAlterSuiteListener, IInvokedMethodListener {
    @Override
    public void alter(List<XmlSuite> suites) {
        String name = System.getProperty("tcm.process.suite", "");
        Long project = ConfigProvider.getTcmProjectId();
        long plan = ConfigProvider.getTcmTestPlanId();
        String remote = ConfigProvider.getTcmRemoteRunId();
        if (suites.size() != 1 || !name.matches("[a-zA-Z0-9_-]+") || project == null || project <= 0
                || plan <= 0 || remote == null || !ConfigProvider.isTcmReportingEnabled()
                || ConfigProvider.getTcmFeatureId() != null || ConfigProvider.getTcmAcId() != null) {
            throw new IllegalStateException("Invalid TCM process launch");
        }
        var dto = TcmApiClient.fetchProcessSuite(plan, project, remote);
        if (!"PROCESS".equals(dto.getScopeType()) || !Long.valueOf(plan).equals(dto.getTestPlanId())) {
            throw new IllegalStateException("Unexpected TCM process scope");
        }
        Set<String> ids = dto.getAutomationTestIds().stream().map(String::trim).filter(s -> !s.isEmpty())
                .map(s -> s.toUpperCase(Locale.ROOT)).collect(Collectors.toSet());
        if (ids.isEmpty() || ids.size() != dto.getAutomationCount()) throw new IllegalStateException("Invalid automation IDs");
        try {
            List<XmlSuite> source = new Parser("src/test/resources/suites/" + name + ".xml").parseToList();
            if (source.size() != 1) throw new IllegalStateException("A single suite is required");
            restrict(suites.getFirst(), source.getFirst(), ids);
            TcmScopeContext.set(null, null, plan, ids);
        } catch (IOException ex) {
            throw new IllegalStateException("Cannot read process source suite", ex);
        }
    }

    public static void restrict(XmlSuite target, XmlSuite source, Set<String> ids) {
        restrict(target,source,ids,null);
    }

    static void restrict(XmlSuite target, XmlSuite source, Set<String> ids, java.util.Map<String,Integer> matches) {
        restrict(target,source,ids,matches,false);
    }

    static void restrict(XmlSuite target, XmlSuite source, Set<String> ids, java.util.Map<String,Integer> matches,
                         boolean partialWorker) {
        Set<String> missing = new HashSet<>(ids);
        List<XmlTest> tests = new ArrayList<>();
        for (XmlTest test : source.getTests()) {
            List<XmlClass> classes = new ArrayList<>();
            for (XmlClass type : test.getXmlClasses()) {
                Set<String> methods = new LinkedHashSet<>();
                for (Method method : type.getSupportClass().getMethods()) {
                    String name = method.getName();
                    if (!type.getIncludedMethods().isEmpty() && type.getIncludedMethods().stream()
                            .noneMatch(include -> name.matches(include.getName()))) continue;
                    if (type.getExcludedMethods().stream().anyMatch(name::matches)) continue;
                    var annotation = method.getAnnotation(org.testng.annotations.Test.class);
                    if (annotation == null || !annotation.enabled()) continue;
                    for (String key : TestCaseIdExtractor.getTestCaseIds(method).stream()
                            .map(id->id.toUpperCase(Locale.ROOT)).distinct().toList()) {
                        if (ids.contains(key)) {
                            if (matches != null) matches.merge(key,1,Integer::sum);
                            methods.add(name);
                            missing.remove(key);
                        }
                    }
                }
                if (!methods.isEmpty()) {
                    type.setIncludedMethods(new ArrayList<>(methods.stream().map(XmlInclude::new).toList()));
                    classes.add(type);
                }
            }
            if (!classes.isEmpty()) {
                test.setXmlClasses(classes);
                test.setSuite(target);
                tests.add(test);
            }
        }
        if (matches != null && matches.values().stream().anyMatch(count -> count > 1))
            throw new IllegalStateException("AMBIGUOUS_ID");
        if (!partialWorker && (tests.isEmpty() || !missing.isEmpty())) {
            throw new IllegalStateException("Automation IDs unavailable in suite: " + missing);
        }
        target.setParameters(source.getParameters());
        target.setTests(tests);
    }

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult result) {
        if (!method.isTestMethod()) return;
        var allowed = TcmScopeContext.getAllowedTestCaseIds();
        if (TestCaseIdExtractor.getTestCaseIds(result).stream()
                .noneMatch(id -> allowed.contains(id.toUpperCase(Locale.ROOT)))) {
            throw new SkipException("Method outside the fixed TCM selection");
        }
    }
}
