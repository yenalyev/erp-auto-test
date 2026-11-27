param(
    [string]$RunId = ('category-flat-' + (Get-Date -Format 'yyyyMMdd-HHmmss')),
    [Parameter(Mandatory = $true)][string]$CompiledRun,
    [string]$Suite = 'category-filters'
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$sourceRoot = Join-Path $repoRoot "target/$CompiledRun"
$buildRoot = Join-Path $repoRoot "target/$RunId"
if (Test-Path $buildRoot) { throw "Run directory already exists: $buildRoot" }
New-Item -ItemType Directory -Path $buildRoot | Out-Null
Copy-Item -LiteralPath (Join-Path $sourceRoot 'classes') -Destination $buildRoot -Recurse
Copy-Item -LiteralPath (Join-Path $sourceRoot 'test-classes') -Destination $buildRoot -Recurse
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
$previousDownload = $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
try {
    $env:JAVA_HOME = 'C:\Users\gigam\.jdks\corretto-21.0.9'
    $env:PATH = "$env:JAVA_HOME\bin;$previousPath"
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = '1'
    Push-Location $repoRoot
    try {
        $ErrorActionPreference = 'Continue'
        & mvn surefire:test "-Dtest.output.directory=$buildRoot" '-Denv=dev' "-Dsuite=$Suite" `
            '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
            '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
            "-Dallure.results.directory=$buildRoot/allure-results" *> (Join-Path $buildRoot 'maven.log')
        $runExit = $LASTEXITCODE
    } finally { Pop-Location }
    Write-Output "Run directory: $buildRoot"
    Write-Output "Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = $previousDownload
}
exit $runExit
