param(
    [ValidateSet('region-archive-marking', 'framework')][string]$Suite = 'region-archive-marking',
    [Parameter(Mandatory = $true)][string]$RunId
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
if ($RunId -notmatch '^[A-Za-z0-9_-]+$') { throw 'RunId must be a simple directory name' }
$buildDir = Join-Path $repoRoot "target/$RunId"
if (Test-Path -LiteralPath $buildDir) { throw "Run directory already exists: $buildDir" }
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
try {
    $env:JAVA_HOME = 'C:\Users\gigam\.jdks\corretto-21.0.9'
    $env:PATH = "$env:JAVA_HOME\bin;$previousPath"
    New-Item -ItemType Directory -Path $buildDir | Out-Null
    # Run the maintained suite against the latest successful test-compile, preserving artifacts per attempt.
    Copy-Item -LiteralPath (Join-Path $repoRoot 'target/classes') -Destination $buildDir -Recurse
    Copy-Item -LiteralPath (Join-Path $repoRoot 'target/test-classes') -Destination $buildDir -Recurse
    Push-Location $repoRoot
    try {
        & mvn -o surefire:test "-Dtest.output.directory=$buildDir" '-Denv=dev' "-Dsuite=$Suite" `
            '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
            '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
            "-Dallure.results.directory=$buildDir/allure-results" *> (Join-Path $buildDir 'maven.log')
        $runExit = $LASTEXITCODE
    } finally { Pop-Location }
    Write-Output "Run directory: $buildDir"
    Get-Content (Join-Path $buildDir 'maven.log') -Tail 24
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
}
exit $runExit
