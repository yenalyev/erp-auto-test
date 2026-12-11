param(
    [ValidateSet('feature', 'framework', 'regression')][string]$Mode = 'feature',
    [string]$RunId = ('user-2fa-dev-' + (Get-Date -Format 'yyyyMMdd-HHmmss')),
    [string]$JavaHome = 'C:\Users\gigam\.jdks\corretto-21.0.9',
    [string]$TestSelection = '',
    [string]$BuildDirectory = ''
)
$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
$runDir = Join-Path $repoRoot "target/$RunId"
if (!$BuildDirectory) { $BuildDirectory = $runDir }
$previousJava = $env:JAVA_HOME
$previousPath = $env:PATH
$previousDownload = $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
try {
    New-Item -ItemType Directory -Force -Path $runDir | Out-Null
    $env:JAVA_HOME = $JavaHome
    $env:PATH = "$JavaHome\bin;$previousPath"
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = '1'
    $argsForMaven = @('test', '-Denv=dev', '-Dsuite=users', '-Duse.database=false', '-Dssh.enabled=false',
        '-Dsuite.artifact.sweep=false', '-Dtcm.enabled=false', '-Dgoogle.sheets.enabled=false',
        '-Dframework.browser.channel=chrome', "-Dtest.output.directory=$BuildDirectory",
        "-Dsurefire.reportsDirectory=$runDir/surefire-reports", "-Dallure.results.directory=$runDir/allure-results")
    if ($Mode -eq 'feature') { $argsForMaven = @($argsForMaven | Where-Object { $_ -ne '-Dsuite=users' }); $argsForMaven += '-Dsuite=user-2fa' }
    elseif ($Mode -eq 'framework') { $argsForMaven = @($argsForMaven | Where-Object { $_ -ne '-Dsuite=users' }); $argsForMaven += '-Dsuite=framework' }
    else { $argsForMaven += '-Dtest=UsersAdminUiTest#usersListLanding+viewUserDetail+editUserFirstName' }
    if ($TestSelection) { $argsForMaven += "-Dtest=$TestSelection" }
    Push-Location $repoRoot
    try {
        $ErrorActionPreference = 'Continue'
        & mvn @argsForMaven *> (Join-Path $runDir 'maven.log')
        $runExit = $LASTEXITCODE
    } finally { $ErrorActionPreference = 'Stop'; Pop-Location }
    Write-Output "Run directory: $runDir"
    Write-Output "Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME = $previousJava
    $env:PATH = $previousPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD = $previousDownload
}
exit $runExit
