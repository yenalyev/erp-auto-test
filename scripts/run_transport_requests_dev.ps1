param(
    [string]$JavaHome = 'C:\Users\gigam\.jdks\corretto-21.0.9',
    [string]$RunId = ('transport-requests-dev-' + (Get-Date -Format 'yyyyMMdd-HHmmss')),
    [ValidateSet('transport-requests', 'transport-request-visibility', 'transport-request-role', 'framework', 'location-region-archive')]
    [string]$Suite = 'transport-requests',
    [string]$BuildId = 'transport-compile-r1',
    [string]$TestSelection = '',
    [string]$RecoveryManifest = '',
    [switch]$CompileOnly,
    [switch]$SkipCompile
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$buildDir = Join-Path $repoRoot "target/$BuildId"
$runDir = Join-Path $repoRoot "target/$RunId"
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
$previousDownload = $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
$buildLock = $null
try {
    New-Item -ItemType Directory -Force -Path $buildDir | Out-Null
    New-Item -ItemType Directory -Force -Path $runDir | Out-Null
    # One Maven process may own a compiled output directory at a time.
    $buildLock = [System.IO.File]::Open((Join-Path $buildDir '.runner.lock'), 'OpenOrCreate', 'ReadWrite', 'None')
    $env:JAVA_HOME = $JavaHome
    $env:PATH = "$JavaHome\bin;$previousPath"
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = '1'
    Push-Location $repoRoot
    try {
        $ErrorActionPreference = 'Continue'
        $goal = if ($CompileOnly) { 'test-compile' } elseif ($SkipCompile) { 'surefire:test' } else { 'test' }
        $selectionArgs = @()
        if ($TestSelection) { $selectionArgs += "-Dtest=$TestSelection" }
        if ($RecoveryManifest) { $selectionArgs += "-Dtransport.recovery.manifest=$RecoveryManifest" }
        & mvn $goal @selectionArgs "-Dtest.output.directory=$buildDir" '-Denv=dev' "-Dsuite=$Suite" `
            '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
            '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
            "-Dsurefire.reportsDirectory=$runDir/surefire-reports" `
            "-Dallure.results.directory=$runDir/allure-results" *> (Join-Path $runDir 'maven.log')
        $runExit = $LASTEXITCODE
    } finally { $ErrorActionPreference = 'Stop'; Pop-Location }
    Write-Output "Run directory: $runDir"
    Write-Output "Maven exit code: $runExit"
} finally {
    if ($null -ne $buildLock) { $buildLock.Dispose() }
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = $previousDownload
}
exit $runExit
