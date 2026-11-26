param(
 [string]$BuildDirectory='target/nsp-transfer-dev-20261028',
 [string]$Manifest='docs/audits/2026-10-28/nsp-transfer-initial-owned-responses.json',
 [string]$Report='docs/audits/2026-10-28/nsp-transfer-initial-cleanup-recovery.md'
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$javaRoot = 'C:\Users\gigam\.jdks\corretto-21.0.9'
Push-Location $repoRoot
try {
    [xml]$resultXml = Get-Content (Join-Path $BuildDirectory 'surefire-reports/TEST-TestSuite.xml') -Raw
    $runClasspath = ($resultXml.testsuite.properties.property | Where-Object { $_.name -eq 'java.class.path' }).value
    if (-not $runClasspath) { throw 'Runtime classpath missing' }
    $cleanupClasses = Join-Path $repoRoot 'target/nsp-transfer-cleanup'
    New-Item -ItemType Directory -Force -Path $cleanupClasses | Out-Null
    & "$javaRoot/bin/javac.exe" '-proc:none' '-cp' $runClasspath '-d' $cleanupClasses 'scripts/NonSeriesTransferCleanup.java'
    if ($LASTEXITCODE -ne 0) { throw 'Cleanup compilation failed' }
    & "$javaRoot/bin/java.exe" '-Denv=dev' '-Dframework.browser.channel=chrome' '-Duse.database=false' '-Dssh.enabled=false' `
        '-cp' "$cleanupClasses;$runClasspath" 'NonSeriesTransferCleanup' `
        $Manifest $Report
    if ($LASTEXITCODE -ne 0) { throw 'Cleanup incomplete; inspect failure before retrying' }
} finally { Pop-Location }
