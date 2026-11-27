param(
    [string]$JavaHome = 'C:\Users\gigam\.jdks\corretto-21.0.9',
    [string]$RunId = ('production-raw-batch-' + (Get-Date -Format 'yyyyMMdd-HHmmss')),
    [string]$BrowserChannel = 'chrome',
    [string]$Test = ''
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$buildDir = Join-Path $repoRoot "target/$RunId"
$oldJavaHome = $env:JAVA_HOME
$oldPath = $env:PATH
$oldSkipDownload = $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
try {
    New-Item -ItemType Directory -Force -Path $buildDir | Out-Null
    $env:JAVA_HOME = $JavaHome
    $env:PATH = "$JavaHome\bin;$oldPath"
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = '1'
    Push-Location $repoRoot
    try {
        $selectionArgs = @()
        if ($Test) { $selectionArgs = @("-Dtest=$Test") }
        & mvn test "-Dtest.output.directory=$buildDir" '-Denv=dev' '-Dsuite=production-raw-batch-validation' `
            '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
            '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' `
            "-Dframework.browser.channel=$BrowserChannel" `
            "-Dallure.results.directory=$buildDir/allure-results" @selectionArgs *> (Join-Path $buildDir 'maven.log')
        $runExitCode = $LASTEXITCODE
    } finally { Pop-Location }
    Write-Output "Run directory: $buildDir"
    Write-Output "Maven exit code: $runExitCode"
} finally {
    $env:JAVA_HOME = $oldJavaHome
    $env:PATH = $oldPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = $oldSkipDownload
}
exit $runExitCode
