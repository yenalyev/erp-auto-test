# Immutable ERP test artifact. Runtime configuration and secrets are injected by the runner.
ARG TEST_BASE_IMAGE=mcr.microsoft.com/playwright/java:v1.50.0-noble
FROM ${TEST_BASE_IMAGE}

ARG MAVEN_VERSION=3.9.9
ARG VCS_REF=local
ARG FRAMEWORK_SOURCE_SHA256=unknown
ENV MAVEN_HOME=/opt/maven
ENV PATH="${MAVEN_HOME}/bin:${PATH}"
ENV MAVEN_OPTS="-Dfile.encoding=UTF-8"

RUN apt-get update \
    && apt-get install -y --no-install-recommends curl ca-certificates python3 \
    && curl -fsSL --connect-timeout 15 --max-time 120 --retry 2 \
       "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/${MAVEN_VERSION}/apache-maven-${MAVEN_VERSION}-bin.tar.gz" \
       -o /tmp/apache-maven.tar.gz \
    && tar -xzf /tmp/apache-maven.tar.gz -C /opt \
    && rm /tmp/apache-maven.tar.gz \
    && ln -s "/opt/apache-maven-${MAVEN_VERSION}" "${MAVEN_HOME}" \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /workspace/erp-auto-test

COPY pom.xml ./
RUN mvn --batch-mode --no-transfer-progress dependency:go-offline -DskipTests

# Scan a read-only BuildKit bind mount before creating a source layer.
RUN --mount=type=bind,target=/inputs python3 /inputs/scripts/check_image_inputs.py
COPY src ./src
RUN mvn --batch-mode --no-transfer-progress test-compile -DskipTests

ARG WARM_SUREFIRE=false
RUN if [ "$WARM_SUREFIRE" = true ]; then \
        mvn --batch-mode --no-transfer-progress surefire:test \
            -Dtest=BatchIdentityContractTest -Dtcm.enabled=false -Dgoogle.sheets.enabled=false; \
    fi

LABEL com.erp.test.framework.source-sha256="${FRAMEWORK_SOURCE_SHA256}" \
      com.erp.test.execution.version="1" \
      org.opencontainers.image.title="erp-auto-test" \
      org.opencontainers.image.revision="${VCS_REF}"

ENTRYPOINT ["mvn"]
CMD ["test", "--batch-mode", "--no-transfer-progress"]
