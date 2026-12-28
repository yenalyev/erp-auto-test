package com.erp.tests.framework;

import com.erp.listeners.RunProgressListener;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.TestNG;
import org.testng.annotations.*;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

public class SuiteDiscoveryTest {
    @Test public void selectedXmlGroupsAliasesDependenciesAndDataProviders() throws Exception {
        Path root=Files.createTempDirectory("testng-selection-");
        var props=Map.of("runner.discovery.id",UUID.randomUUID().toString(),"runner.progress.file",root.resolve("progress.json").toString(),
                "tcm.remote.run.id",UUID.randomUUID().toString(),"tcm.project.id","19","suite","fixture");
        Map<String,String> old=new HashMap<>();
        props.forEach((k,v)->old.put(k,System.setProperty(k,v)));
        try {
            var testng=new TestNG(false);
            testng.setTestClasses(new Class[]{DiscoveryFixture.class});
            testng.addListener(new RunProgressListener());
            testng.setGroups("keep");
            testng.run();
            assertThat(testng.hasFailure()).isFalse();
            var json=new ObjectMapper();
            var bytes=Files.readAllBytes(root.resolve("suite-manifest.json"));
            assertThat(Files.readString(root.resolve("suite-manifest.json.sha256")))
                    .isEqualTo(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)));
            var methods=json.readTree(bytes).get("methods");
            assertThat(methods.size()).isEqualTo(2);
            assertThat(methods.at("/0/ids").toString()).isEqualTo("[\"API-A\",\"UI-B\"]");
            assertThat(methods.at("/1/ids").size()).isZero();
            assertThat(json.readTree(root.resolve("progress.json").toFile()).path("completed").asInt()).isEqualTo(3);
        } finally {
            old.forEach((k,v)->{if(v==null) System.clearProperty(k); else System.setProperty(k,v);});
        }
    }
}
