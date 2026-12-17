param(
    [string]$JavaHome = 'C:\Users\gigam\.jdks\corretto-21.0.9',
    [string]$RunId = ('relocation-quick-fill-dev-' + (Get-Date -Format 'yyyyMMdd-HHmmss')),
    [ValidateSet('relocation-batch-quick-fill', 'framework')]
    [string]$Suite = 'relocation-batch-quick-fill',
    [string]$Test
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$buildDir = Join-Path $repoRoot "target/$RunId"
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
$previousDownload = $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
try {
    New-Item -ItemType Directory -Force -Path $buildDir | Out-Null
    $env:JAVA_HOME = $JavaHome
    $env:PATH = "$JavaHome\bin;$previousPath"
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = '1'
    Push-Location $repoRoot
    try {
        $ErrorActionPreference = 'Continue'
        $selection = @()
        if ($Test) { $selection += "-Dtest=$Test" }
        & mvn test "-Dtest.output.directory=$buildDir" '-Denv=dev' "-Dsuite=$Suite" @selection `
            '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
            '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
            "-Dallure.results.directory=$buildDir/allure-results" *> (Join-Path $buildDir 'maven.log')
        $runExit = $LASTEXITCODE
    } finally { $ErrorActionPreference = 'Stop'; Pop-Location }
    Write-Output "Run directory: $buildDir"
    Write-Output "Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = $previousDownload
}
exit $runExit
