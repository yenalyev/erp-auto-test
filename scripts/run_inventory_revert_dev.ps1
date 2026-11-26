param(
    [string]$JavaHome = 'C:\Users\gigam\.jdks\corretto-21.0.9',
    [string]$RunId = ('inventory-revert-' + (Get-Date -Format 'yyyyMMdd-HHmmss')),
    [string]$Method = '',
    [string]$Suite = 'inventory-revert'
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$buildDir = Join-Path $repoRoot "target/$RunId"
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
try {
    New-Item -ItemType Directory -Force -Path $buildDir | Out-Null
    $env:JAVA_HOME = $JavaHome
    $env:PATH = "$JavaHome\bin;$previousPath"
    Push-Location $repoRoot
    try {
        $ErrorActionPreference = 'Continue'
        $runArgs = @('test', "-Dtest.output.directory=$buildDir", '-Denv=dev', "-Dsuite=$Suite",
            '-Duse.database=false', '-Dssh.enabled=false', '-Dsuite.artifact.sweep=false',
            '-Dtcm.enabled=false', '-Dgoogle.sheets.enabled=false', '-Dframework.browser.channel=chrome',
            "-Dallure.results.directory=$buildDir/allure-results")
        if ($Method) { $runArgs += "-Dtest=$Method" }
        & mvn @runArgs *> (Join-Path $buildDir 'maven.log')
        $runExit = $LASTEXITCODE
    } finally { $ErrorActionPreference = 'Stop'; Pop-Location }
    Write-Output "Run directory: $buildDir"
    Write-Output "Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
}
exit $runExit
