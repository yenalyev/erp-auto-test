param(
    [ValidateSet('order-rota','order-filters','framework')][string]$Suite = 'order-rota',
    [string]$RunId = ('order-rota-dev-' + (Get-Date -Format 'yyyyMMdd-HHmmss')),
    [string]$ReuseCompiledFrom = '',
    [ValidatePattern('^[a-zA-Z0-9_-]*$')][string]$CompileIn = ''
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$runDir = Join-Path $repoRoot "target/$RunId"
$buildDir = if ($CompileIn) { Join-Path $repoRoot "target/$CompileIn" } else { $runDir }
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
$previousDownload = $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
try {
    if (Test-Path -LiteralPath $runDir) { throw 'Choose a unique RunId' }
    if ($CompileIn -and !(Test-Path -LiteralPath $buildDir)) { throw 'CompileIn must name an existing build' }
    New-Item -ItemType Directory -Path $runDir | Out-Null
    if ($ReuseCompiledFrom) {
        $compiledDir = Join-Path $repoRoot "target/$ReuseCompiledFrom"
        foreach ($part in @('classes', 'test-classes', 'maven-status')) {
            $sourcePart = Join-Path $compiledDir $part
            if (Test-Path -LiteralPath $sourcePart) { Copy-Item -LiteralPath $sourcePart -Destination $buildDir -Recurse }
        }
        # Maven still checks source timestamps; test reports and Allure are never reused.
    }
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
            "-Dsurefire.reportsDirectory=$runDir/surefire-reports" `
            "-Dallure.results.directory=$runDir/allure-results" --log-file (Join-Path $runDir 'maven.log') `
            *> (Join-Path $runDir 'launcher.log')
        $runExit = $LASTEXITCODE
        $ErrorActionPreference = 'Stop'
    } finally { Pop-Location }
    Write-Output "Run directory: $runDir"
    Write-Output "Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = $previousDownload
}
exit $runExit
