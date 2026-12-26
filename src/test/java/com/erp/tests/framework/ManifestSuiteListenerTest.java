package com.erp.tests.framework;

import com.erp.listeners.ManifestSuiteListener;
import org.testng.annotations.Test;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.UUID;
import static org.assertj.core.api.Assertions.*;

public class ManifestSuiteListenerTest {
    @Test public void bindsTheFixedSelectionToProjectSuiteAndScope() throws Exception {
        var id=UUID.randomUUID();
        String payload="""
                {"version":1,"id":"%s","projectId":7,"planId":15,"suite":"smoke","env":"dev",
                "source":"FEATURE","scopeId":6,"profile":{"adapter":"ERP"},"tests":[{"code":"tc-a","caseId":5}]}
                """.formatted(id);
        var hash=HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                .digest(payload.getBytes(java.nio.charset.StandardCharsets.UTF_8)));
        assertThat(ManifestSuiteListener.verifiedIds(payload,hash,id,7,15,"smoke","dev",6L,null)).containsExactly("TC-A");
        assertThatThrownBy(()->ManifestSuiteListener.verifiedIds(payload+" ",hash,id,7,15,"smoke","dev",6L,null))
                .hasMessageContaining("checksum");
        assertThatThrownBy(()->ManifestSuiteListener.verifiedIds(payload,hash,id,8,15,"smoke","dev",6L,null))
                .hasMessageContaining("scope");
        assertThatThrownBy(()->ManifestSuiteListener.verifiedIds(payload,hash,id,7,15,"smoke","dev",null,6L))
                .hasMessageContaining("scope");
    }
}
