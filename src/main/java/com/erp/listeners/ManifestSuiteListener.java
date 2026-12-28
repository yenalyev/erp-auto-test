package com.erp.listeners;

import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.TcmApiClient;
import com.erp.utils.helpers.TcmScopeContext;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.xml.XmlSuite;
import org.testng.xml.internal.Parser;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** The dedicated XML starts empty. Never fall back to the unfiltered source suite. */
public final class ManifestSuiteListener extends ProcessSuiteListener {
    @Override public void alter(List<XmlSuite> suites) {
        String suite=System.getProperty("suite","");
        UUID id=UUID.fromString(System.getProperty("tcm.manifest.id",""));
        Long project=ConfigProvider.getTcmProjectId();
        long plan=ConfigProvider.getTcmTestPlanId();
        String remote=ConfigProvider.getTcmRemoteRunId();
        if (!ConfigProvider.isTcmReportingEnabled() || project==null || project<=0 || plan<=0
                || remote==null || remote.isBlank() || !suite.matches("[a-zA-Z0-9_-]+") || suites.size()!=1)
            throw new IllegalStateException("Invalid manifest launch");
        Long feature=ConfigProvider.getTcmFeatureId(), ac=ConfigProvider.getTcmAcId();
        String payload=TcmApiClient.fetchManifest(id,project,remote);
        try {
            var ids=verifiedIds(payload,System.getProperty("tcm.manifest.checksum"),id,project,plan,
                    suite,System.getProperty("env"),feature,ac);
            var source=new Parser("src/test/resources/suites/"+suite+".xml").parseToList();
            if (source.size()!=1) throw new IllegalStateException("A single suite is required");
            restrict(suites.getFirst(),source.getFirst(),ids);
            TcmScopeContext.set(feature,ac,plan,ids);
        } catch (Exception e) { throw new IllegalStateException("Cannot resolve fixed test selection",e); }
    }

    public static Set<String> verifiedIds(String payload,String checksum,UUID id,long project,long plan,String suite,
                                           String env,Long feature,Long ac) throws Exception {
        String actual=HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(payload.getBytes(StandardCharsets.UTF_8)));
        if (!actual.equals(checksum)) throw new IllegalStateException("Manifest checksum mismatch");
        var value=new ObjectMapper().readTree(payload);
        long scope=value.path("scopeId").asLong();
        boolean match=switch (value.path("source").asText()) {
            case "AC" -> feature==null && ac!=null && scope==ac;
            case "FEATURE" -> ac==null && feature!=null && scope==feature;
            case "FEATURE_IMPACT" -> ac==null && feature==null && scope<0;
            case "FULL_SELECTION" -> ac==null && feature==null && scope==project;
            case "BUSINESS_PROCESS" -> ac==null && feature==null && scope>0;
            default -> false;
        };
        if (!match || value.path("version").asInt()!=1 || !id.toString().equals(value.path("id").asText())
                || project!=value.path("projectId").asLong() || plan!=value.path("planId").asLong()
                || !suite.equals(value.path("suite").asText()) || !value.path("env").asText().equals(env)
                || !"ERP".equals(value.path("profile").path("adapter").asText()) || !value.path("tests").isArray())
            throw new IllegalStateException("Manifest scope mismatch");
        var ids=new LinkedHashSet<String>();
        for (var test:value.path("tests")) {
            String code=test.path("code").asText("").trim().toUpperCase(Locale.ROOT);
            if (code.isBlank() || !ids.add(code) || test.path("caseId").asLong()<=0)
                throw new IllegalStateException("Invalid automation ID");
        }
        if (ids.isEmpty()) throw new IllegalStateException("Empty test selection");
        return Set.copyOf(ids);
    }
}
