# Reuse a successfully compiled run; retain its TestNG/Allure evidence before invoking this.
param([string]$BuildDirectory = 'target/nsp-transfer-ui-retest-20261028')
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$buildDir = Join-Path $repoRoot $BuildDirectory
$javaRoot = 'C:\Users\gigam\.jdks\corretto-21.0.9'
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
Push-Location $repoRoot
try {
    $env:JAVA_HOME = $javaRoot
    $env:PATH = "$javaRoot/bin;$previousPath"
    $reportFile = Get-ChildItem (Join-Path $buildDir 'surefire-reports') -Filter 'TEST-*.xml' | Select-Object -First 1
    [xml]$reportXml = Get-Content $reportFile.FullName -Raw
    $runClasspath = ($reportXml.testsuite.properties.property | Where-Object { $_.name -eq 'java.class.path' }).value
    if (-not $runClasspath) { throw 'Compiled runtime classpath missing' }
    # The only source edit after this build is a cleanup evidence message; compile that current fixture explicitly.
    & "$javaRoot/bin/javac.exe" '-proc:none' '-parameters' '-cp' $runClasspath '-d' (Join-Path $buildDir 'classes') 'src/main/java/com/erp/fixtures/NonSeriesTransferFixture.java'
    if ($LASTEXITCODE -ne 0) { throw 'Current fixture compilation failed' }
    $ErrorActionPreference = 'Continue'
    & mvn surefire:test "-Dtest.output.directory=$buildDir" '-Denv=dev' '-Dsuite=framework' '-Dtcm.enabled=false' `
        '-Dgoogle.sheets.enabled=false' "-Dallure.results.directory=$buildDir/framework-allure-results" *> (Join-Path $buildDir 'framework-maven.log')
    $runExit = $LASTEXITCODE
    Write-Output "Framework Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
    Pop-Location
}
exit $runExit
