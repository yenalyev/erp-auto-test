package com.erp.tests.framework;

import com.erp.listeners.ExecutionFiles;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import java.security.MessageDigest;
import org.testng.annotations.*;
import static org.assertj.core.api.Assertions.*;

public class ExecutionFilesTest {
    @Test public void readsExactBytesWithoutNetwork() throws Exception {
        var mapper=new ObjectMapper();
        String run=UUID.randomUUID().toString(), id=UUID.randomUUID().toString();
        Path dir=Files.createDirectory(Files.createTempDirectory("adapter-input").resolve(run));
        var selection=dir.resolve("selection.json");
        mapper.writeValue(selection.toFile(),Map.of("id",id,"version",1,"suite","framework","env","framework",
                "tests",List.of(Map.of("caseId",7,"code","a1"))));
        var hash=HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(selection)));
        mapper.writeValue(dir.resolve("execution.json").toFile(),Map.of("version",1,"runId",run,"adapter","ERP",
                "suite","framework","env","framework","count",1,"checksum",hash,"selectionId",id));
        var request=ExecutionFiles.open(dir,"framework","framework");
        assertThat(request.selection()).containsExactly("A1");
        assertThatThrownBy(()->ExecutionFiles.open(dir,"framework","dev")).isInstanceOf(IllegalArgumentException.class);
        Files.writeString(selection," ",StandardOpenOption.APPEND);
        assertThatThrownBy(request::selection).hasMessageContaining("CHECKSUM");
    }
}
