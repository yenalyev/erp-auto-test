$ErrorActionPreference='Stop'
$repoRoot=Split-Path -Parent $PSScriptRoot
Push-Location $repoRoot
try {
    [xml]$results=Get-Content 'target/plan-analytics-excel-stable-dev-20261027-02/surefire-reports/TEST-com.erp.tests.functional.analytics.PlanAnalyticsExcelExportApiTest.xml' -Raw
    $taskClasspath=($results.testsuite.properties.property | Where-Object { $_.name -eq 'java.class.path' }).value
    if (-not $taskClasspath) { throw 'Missing Maven runtime classpath' }
    $javaRoot='C:\Users\gigam\.jdks\corretto-21.0.9'
    $outputRoot=Join-Path $repoRoot 'target/plan-faita-source-discovery-20261027'
    New-Item -ItemType Directory -Force -Path $outputRoot | Out-Null
    & "$javaRoot/bin/javac.exe" '-encoding' 'UTF-8' '-cp' $taskClasspath '-d' $outputRoot 'scripts/PlanFaitaSchemaAudit.java'
    if ($LASTEXITCODE -ne 0) { throw 'Schema audit compilation failed' }
    & "$javaRoot/bin/java.exe" '-Denv=dev' '-Dssh.enabled=false' '-cp' "$outputRoot;$taskClasspath" 'PlanFaitaSchemaAudit' 'docs/audits/2026-10-27/plan-faita-source-schema.json' *> "$outputRoot/audit.log"
    $exitCode=$LASTEXITCODE
    Write-Output "Audit exit code: $exitCode"
    exit $exitCode
} finally { Pop-Location }
