param([string]$RunId='equipment-service-requests-r1',
      [ValidateSet('equipment-service-requests','equipment-bulk-edit','service-auto-subscription','framework')][string]$Suite='equipment-service-requests',
      [string]$Test)
$ErrorActionPreference='Stop'
$repoRoot=Split-Path -Parent $PSScriptRoot
$buildDir=Join-Path $repoRoot "target/$RunId"
$savedJava=$env:JAVA_HOME
$savedPath=$env:PATH
$savedDownload=$env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
try {
    New-Item -ItemType Directory -Force -Path $buildDir | Out-Null
    $env:JAVA_HOME='C:\Users\gigam\.jdks\corretto-21.0.9'
    $env:PATH="$env:JAVA_HOME\bin;$savedPath"
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD='1'
    Push-Location $repoRoot
    try {
        $ErrorActionPreference='Continue'
        $selection=@()
        if($Test){$selection += "-Dtest=$Test"}
        & mvn -o test "-Dtest.output.directory=$buildDir" '-Denv=dev' "-Dsuite=$Suite" `
            '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
            '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
            "-Dallure.results.directory=$buildDir/allure-results" @selection *> (Join-Path $buildDir 'maven.log')
        $runExit=$LASTEXITCODE
    } finally {Pop-Location}
    Write-Output "Run directory: $buildDir"
    Write-Output "Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME=$savedJava
    $env:PATH=$savedPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=$savedDownload
}
exit $runExit
