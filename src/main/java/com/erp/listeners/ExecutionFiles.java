package com.erp.listeners;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** File-only TestNG entry point. No service credentials or HTTP client. */
public record ExecutionFiles(Path root, String runId, String suite, int requested) {
    static final ObjectMapper JSON = new ObjectMapper();

    public static ExecutionFiles open(Path root, String suite, String env) throws IOException {
        JsonNode input = JSON.readTree(root.resolve("execution.json").toFile());
        String id = input.path("runId").asText("");
        int count = input.path("count").asInt();
        if (!UUID.fromString(id).toString().equals(id) || !root.isAbsolute()
                || !root.getFileName().toString().equals(id) || input.path("version").asInt()!=1
                || !"ERP".equals(input.path("adapter").asText()) || !suite.matches("[a-zA-Z0-9_-]+")
                || !suite.equals(input.path("suite").asText()) || env.isBlank()
                || !env.equals(input.path("env").asText()) || count<1)
            throw new IllegalArgumentException("Invalid execution contract");
        return new ExecutionFiles(root,id,suite,count);
    }

    public Set<String> selection() throws Exception {
        var input = JSON.readTree(root.resolve("execution.json").toFile());
        byte[] bytes = Files.readAllBytes(root.resolve("selection.json"));
        String digest = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
        if (!digest.equals(input.path("checksum").asText())) throw new IOException("CHECKSUM");
        JsonNode value = JSON.readTree(bytes);
        String selectionId = UUID.fromString(input.path("selectionId").asText()).toString();
        if (value.path("version").asInt()!=1 || !selectionId.equals(value.path("id").asText())
                || !suite.equals(value.path("suite").asText()) || !value.path("env").equals(input.path("env"))
                || !value.path("tests").isArray() || value.path("tests").size()!=requested)
            throw new IOException("Invalid selection");
        Set<String> ids = new LinkedHashSet<>();
        for (var row : value.path("tests")) {
            String code = row.path("code").asText("").trim().toUpperCase(Locale.ROOT);
            if (code.isBlank() || row.path("caseId").asLong()<=0 || !ids.add(code))
                throw new IOException("Invalid test ID");
        }
        return Set.copyOf(ids);
    }

    void publish(String name, Object value) throws IOException {
        Path temp=Files.createTempFile(root,name,".tmp");
        JSON.writeValue(temp.toFile(),value);
        Files.move(temp,root.resolve(name),StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);
    }

    void summary(String state,int matched,int reported,String reason) throws IOException {
        publish("summary.json",Map.of("version",1,"runId",runId,"requested",requested,
                "matched",matched,"reported",reported,"state",state,"reason",reason));
    }
}
