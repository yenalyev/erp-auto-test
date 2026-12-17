param([string]$RunId='equipment-state-dev-r1',
      [ValidateSet('equipment-state','framework')][string]$Suite='equipment-state',
      [string]$Test)
$ErrorActionPreference='Stop'
$repoRoot=Split-Path -Parent $PSScriptRoot
$buildDir=Join-Path $repoRoot "target/$RunId"
$savedJava=$env:JAVA_HOME
$savedPath=$env:PATH
try {
    New-Item -ItemType Directory -Force -Path $buildDir | Out-Null
    $env:JAVA_HOME='C:\Users\gigam\.jdks\corretto-21.0.9'
    $env:PATH="$env:JAVA_HOME\bin;$savedPath"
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
}
exit $runExit
