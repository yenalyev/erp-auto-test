package com.erp.listeners;

import com.erp.utils.helpers.TestCaseIdExtractor;
import org.testng.*;
import org.testng.xml.XmlSuite;
import org.testng.xml.internal.Parser;
import java.nio.file.Path;
import java.util.*;

public final class ExecutionFileListener implements IAlterSuiteListener, IInvokedMethodListener, IMethodInterceptor, ITestListener, IExecutionListener {
    private ExecutionFiles files;
    private final Map<String,String> outcomes = new LinkedHashMap<>();
    private boolean ready;
    private Set<String> selected = Set.of();

    @Override public void alter(List<XmlSuite> suites) {
        String root=System.getenv("EXECUTION_WORKSPACE");
        if (root==null || root.isBlank() || suites.size()!=1) throw new IllegalStateException("Invalid workspace");
        var matches=new HashMap<String,Integer>();
        String problem="INVALID_INPUT";
        try {
            files=ExecutionFiles.open(Path.of(root),System.getProperty("suite",""),System.getProperty("env",""));
            selected=files.selection();
            problem="INVALID_SUITE";
            var source=new Parser("src/test/resources/suites/"+files.suite()+".xml").parseToList();
            if (source.size()!=1) throw new IllegalStateException("Expected a single source suite");
            problem="MISSING_ID";
            ProcessSuiteListener.restrict(suites.getFirst(),source.getFirst(),selected,matches);
            files.summary("READY",matches.size(),0,"");
            progress(null);
            ready=true;
        } catch (Exception ex) {
            selected=Set.of();
            if (matches.values().stream().anyMatch(n->n>1)) problem="AMBIGUOUS_ID";
            int resolved=(int)matches.values().stream().filter(n->n==1).count();
            if (files!=null) try { files.summary("REJECTED",resolved,0,problem); }
            catch (Exception secondary) { ex.addSuppressed(secondary); }
            throw new IllegalStateException("Selection rejected: "+problem,ex);
        }
    }

    private List<String> ids(java.lang.reflect.Method method) {
        return TestCaseIdExtractor.getTestCaseIds(method).stream()
                .map(id->id.toUpperCase(Locale.ROOT)).filter(selected::contains).distinct().toList();
    }

    @Override public List<IMethodInstance> intercept(List<IMethodInstance> methods, ITestContext context) {
        return methods.stream().filter(m->!ids(m.getMethod().getConstructorOrMethod().getMethod()).isEmpty()).toList();
    }

    private void progress(String current) throws java.io.IOException {
        var value=ExecutionFiles.JSON.createObjectNode().put("version",1).put("runId",files.runId())
                .put("total",selected.size()).put("completed",outcomes.size())
                .put("passed",Collections.frequency(outcomes.values(),"PASS"))
                .put("failed",Collections.frequency(outcomes.values(),"FAIL"))
                .put("skipped",Collections.frequency(outcomes.values(),"SKIPPED"))
                .put("currentTestCaseId",current);
        files.publish("progress.json",value);
    }

    @Override public synchronized void onTestStart(ITestResult result) {
        try { progress(ids(result.getMethod().getConstructorOrMethod().getMethod()).stream().findFirst().orElse(null)); }
        catch (java.io.IOException ex) { throw new java.io.UncheckedIOException(ex); }
    }
    @Override public void onTestSuccess(ITestResult r) { recordResult(r,"PASS"); }
    @Override public void onTestFailure(ITestResult r) { recordResult(r,"FAIL"); }
    @Override public void onTestSkipped(ITestResult r) { recordResult(r,"SKIPPED"); }
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult r) { recordResult(r,"FAIL"); }

    private synchronized void recordResult(ITestResult r,String status) {
        if (!ready) return;
        try {
            for (String id : ids(r.getMethod().getConstructorOrMethod().getMethod())) {
                var row=ExecutionFiles.JSON.createObjectNode().put("version",1).put("runId",files.runId())
                        .put("testCaseId",id).put("status",status)
                        .put("durationMs",Math.max(0L,r.getEndMillis()-r.getStartMillis()))
                        .put("executedAt",java.time.LocalDateTime.now().toString());
                if (r.getThrowable()!=null) row.put("errorMessage",r.getThrowable().getMessage());
                java.nio.file.Files.writeString(files.root().resolve("results.jsonl"),row.toString()+"\n",
                        java.nio.file.StandardOpenOption.CREATE,java.nio.file.StandardOpenOption.APPEND);
                outcomes.merge(id,status,(a,b)->a.equals("FAIL") || b.equals("FAIL") ? "FAIL"
                        : a.equals("PASS") || b.equals("PASS") ? "PASS" : "SKIPPED");
            }
            progress(null);
        } catch (java.io.IOException ex) { throw new java.io.UncheckedIOException(ex); }
    }

    @Override public synchronized void onExecutionFinish() {
        if (!ready) return;
        try {
            boolean complete=outcomes.size()==selected.size();
            files.summary(complete?"COMPLETE":"PARTIAL",selected.size(),outcomes.size(),complete?"":"INCOMPLETE");
        } catch (java.io.IOException ex) { throw new java.io.UncheckedIOException(ex); }
    }

    @Override public void beforeInvocation(IInvokedMethod method, ITestResult result) {
        if (method.isTestMethod() && ids(method.getTestMethod().getConstructorOrMethod().getMethod()).isEmpty())
            throw new SkipException("Method outside the fixed selection");
    }
}
