param([string]$RunId = ('receipt-documents-' + (Get-Date -Format 'yyyyMMdd-HHmmss')),
      [ValidateSet('receipt-documents','framework','expense-write-off')][string]$Suite = 'receipt-documents',
      [string]$TestMethod, [string]$BuildId, [string]$SourceSnapshot)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$runDir = Join-Path $repoRoot "target/$RunId"
$buildDir = if ($BuildId) { Join-Path $repoRoot "target/$BuildId" } else { $runDir }
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
try {
    New-Item -ItemType Directory -Force -Path $runDir | Out-Null
    $env:JAVA_HOME = 'C:\Users\gigam\.jdks\corretto-21.0.9'
    $env:PATH = "$env:JAVA_HOME\bin;$previousPath"
    $diagnosticArgs = @()
    if ($TestMethod) { $diagnosticArgs += "-Dtest=$TestMethod" }
    if ($SourceSnapshot) { $diagnosticArgs += @('-f', (Join-Path $repoRoot "target/$SourceSnapshot/pom.xml")) }
    $ErrorActionPreference = 'Continue'
    & mvn -o test "-Dtest.output.directory=$buildDir" '-Denv=dev' "-Dsuite=$Suite" `
        "-Dsurefire.reportsDirectory=$runDir/surefire-reports" `
        '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
        '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
        "-Dallure.results.directory=$runDir/allure-results" @diagnosticArgs *> (Join-Path $runDir 'maven.log')
    $runExit = $LASTEXITCODE
    $ErrorActionPreference = 'Stop'
    Write-Output "Run directory: $runDir"
    Write-Output "Maven exit code: $runExit"
} finally { $env:JAVA_HOME = $previousJava; $env:PATH = $previousPath }
exit $runExit
