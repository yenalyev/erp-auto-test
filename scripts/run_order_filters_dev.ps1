param(
    [ValidateSet('order-filters','framework')][string]$Suite = 'order-filters',
    [string]$RunId = ('order-filters-dev-' + (Get-Date -Format 'yyyyMMdd-HHmmss'))
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$buildDir = Join-Path $repoRoot "target/$RunId"
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
$previousDownload = $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
try {
    if (Test-Path -LiteralPath $buildDir) { throw 'Choose a unique RunId' }
    New-Item -ItemType Directory -Path $buildDir | Out-Null
    $env:JAVA_HOME = 'C:\Users\gigam\.jdks\corretto-21.0.9'
    $env:PATH = "$env:JAVA_HOME\bin;$previousPath"
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = '1'
    Push-Location $repoRoot
    try {
        # Windows PowerShell treats Java's harmless startup stderr as a terminating error under Stop.
        $ErrorActionPreference = 'Continue'
        & mvn -o test "-Dtest.output.directory=$buildDir" '-Denv=dev' "-Dsuite=$Suite" `
            '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
            '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
            "-Dallure.results.directory=$buildDir/allure-results" --log-file (Join-Path $buildDir 'maven.log') `
            *> (Join-Path $buildDir 'launcher.log')
        $runExit = $LASTEXITCODE
        $ErrorActionPreference = 'Stop'
    } finally { Pop-Location }
    Write-Output "Run directory: $buildDir"
    Write-Output "Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = $previousDownload
}
exit $runExit
