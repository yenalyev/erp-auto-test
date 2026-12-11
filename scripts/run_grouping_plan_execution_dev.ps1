param(
    [ValidateSet('plan-execution-grouping', 'framework')]
    [string]$Suite = 'plan-execution-grouping',
    [string]$RunId = 'grouping-plan-execution-dev-20261207-01',
    [string]$BuildId,
    [ValidateSet('electronics', 'all')]
    [string]$Scope = 'electronics'
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$runDir = Join-Path $repoRoot "target/$RunId"
$buildDir = if ($BuildId) { Join-Path $repoRoot "target/$BuildId" } else { $runDir }
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
$previousDownload = $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
try {
    New-Item -ItemType Directory -Force -Path $runDir | Out-Null
    New-Item -ItemType Directory -Force -Path $buildDir | Out-Null
    $env:JAVA_HOME = 'C:\Users\gigam\.jdks\corretto-21.0.9'
    $env:PATH = "$env:JAVA_HOME\bin;$previousPath"
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = '1'
    $ErrorActionPreference = 'Continue'
    $scopeArgs = @()
    if ($Suite -eq 'plan-execution-grouping' -and $Scope -eq 'electronics') {
        $scopeArgs += '-Dgroups=plan-execution-electronics'
    }
    & mvn -o test "-Dtest.output.directory=$buildDir" '-Denv=dev' "-Dsuite=$Suite" `
        "-Dsurefire.reportsDirectory=$runDir/surefire-reports" `
        '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
        '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
        "-Dallure.results.directory=$runDir/allure-results" @scopeArgs *> (Join-Path $runDir 'maven.log')
    $runExit = $LASTEXITCODE
    Write-Output "Run directory: $runDir"
    Write-Output "Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = $previousDownload
}
exit $runExit
