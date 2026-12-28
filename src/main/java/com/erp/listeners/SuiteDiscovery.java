package com.erp.listeners;

import com.erp.utils.helpers.TestCaseIdExtractor;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.ISuite;
import org.testng.ITestNGMethod;

import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.stream.Collectors;

/** Invoked for unrestricted FULL runs only. TestNG has already resolved XML and groups. */
final class SuiteDiscovery {
    private static final ObjectMapper JSON = new ObjectMapper();
    private SuiteDiscovery() {}

    static void publish(ISuite suite, Path progress) {
        String selection = System.getProperty("runner.discovery.id");
        if (selection == null) return;
        try {
            var methods = discover(suite.getAllMethods());
            var data = JSON.createObjectNode().put("version", 1)
                    .put("selectionId", UUID.fromString(selection).toString())
                    .put("runId", UUID.fromString(System.getProperty("tcm.remote.run.id")).toString())
                    .put("projectId", Long.parseLong(System.getProperty("tcm.project.id")))
                    .put("adapter", "ERP").put("suite", System.getProperty("suite"))
                    .put("env", System.getProperty("env")).put("parts", 1);
            var list = data.putArray("methods");
            methods.forEach((name, ids) -> list.addObject().put("name", name).set("ids", JSON.valueToTree(ids)));
            byte[] bytes = JSON.writeValueAsBytes(data);
            if (bytes.length > 8388608) throw new IllegalStateException("Oversized suite manifest");
            String checksum = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
            String file = progress.getFileName().toString().replaceFirst("^progress", "suite-manifest");
            if (!file.matches("suite-manifest(-[0-9]+)?[.]json")) throw new IllegalArgumentException();
            Path path = progress.toAbsolutePath().resolveSibling(file);
            Files.createDirectories(path.getParent());
            Path tmp = Files.createTempFile(path.getParent(), "discovery", ".tmp");
            Files.write(tmp, bytes);
            Files.writeString(path.resolveSibling(file + ".sha256"), checksum, StandardOpenOption.CREATE_NEW);
            Files.move(tmp, path, StandardCopyOption.ATOMIC_MOVE);
        } catch (Exception e) {
            throw new IllegalStateException("Cannot publish TestNG discovery", e);
        }
    }

    static Map<String,List<String>> discover(Collection<ITestNGMethod> tests) {
        Map<String,List<String>> methods = new TreeMap<>();
        for (var test : tests) {
            if (!test.isTest() || !test.getEnabled()) continue;
            var method = test.getConstructorOrMethod().getMethod();
            String name = test.getRealClass().getName() + "#" + method.getName()
                    + Arrays.stream(method.getParameterTypes()).map(Class::getTypeName)
                    .collect(Collectors.joining(",", "(", ")"));
            var ids = TestCaseIdExtractor.getTestCaseIds(method).stream()
                    .map(id -> id.toUpperCase(Locale.ROOT)).distinct().toList();
            methods.put(name, ids);
        }
        return methods;
    }
}
