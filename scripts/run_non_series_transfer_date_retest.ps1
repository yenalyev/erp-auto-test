# Focused diagnostic via the maintained Maven/TestNG runner; no temporary suite XML.
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$sourceBuild = Join-Path $repoRoot 'target/nsp-transfer-ui-retest-20261028'
$buildDir = Join-Path $repoRoot 'target/nsp-transfer-date-retest-20261028'
$javaRoot = 'C:\Users\gigam\.jdks\corretto-21.0.9'
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
Push-Location $repoRoot
try {
    $env:JAVA_HOME = $javaRoot
    $env:PATH = "$javaRoot/bin;$previousPath"
    New-Item -ItemType Directory -Force -Path $buildDir | Out-Null
    Copy-Item -LiteralPath (Join-Path $sourceBuild 'classes') -Destination $buildDir -Recurse
    Copy-Item -LiteralPath (Join-Path $sourceBuild 'test-classes') -Destination $buildDir -Recurse
    [xml]$reportXml = Get-Content (Join-Path $sourceBuild 'surefire-reports/TEST-com.erp.tests.ui.NonSeriesTransferUiTest.xml') -Raw
    $runClasspath = ($reportXml.testsuite.properties.property | Where-Object { $_.name -eq 'java.class.path' }).value
    if (-not $runClasspath) { throw 'Compiled runtime classpath missing' }
    & "$javaRoot/bin/javac.exe" '-proc:none' '-parameters' '-cp' $runClasspath '-d' (Join-Path $buildDir 'test-classes') 'src/test/java/com/erp/tests/functional/non_series_production/NonSeriesTransferApiTest.java'
    if ($LASTEXITCODE -ne 0) { throw 'Current API test compilation failed' }
    $ErrorActionPreference = 'Continue'
    & mvn surefire:test "-Dtest.output.directory=$buildDir" '-Denv=dev' '-Dsuite=non-series-transfer' `
        '-Dtest=NonSeriesTransferApiTest#twoDayBoundaryUsesStartAndAdminMayBackdate' `
        '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' '-Dtcm.enabled=false' `
        '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' "-Dallure.results.directory=$buildDir/allure-results" *> (Join-Path $buildDir 'maven.log')
    $runExit = $LASTEXITCODE
    Write-Output "Date boundary Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
    Pop-Location
}
exit $runExit
