param([string]$RunId='cpma-1277-dev-r1',
      [ValidateSet('disassemble-component-batches','framework')][string]$Suite='disassemble-component-batches',
      [string]$TestSelection='',
      [string]$BuildId='',
      [switch]$SkipCompile)
$ErrorActionPreference='Stop'
$repoRoot=Split-Path -Parent $PSScriptRoot
if(-not $BuildId){$BuildId=$RunId}
$buildDir=Join-Path $repoRoot "target/$BuildId"
$runDir=Join-Path $repoRoot "target/$RunId"
$savedJava=$env:JAVA_HOME
$savedPath=$env:PATH
$savedDownload=$env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD
try {
    New-Item -ItemType Directory -Force -Path $buildDir | Out-Null
    New-Item -ItemType Directory -Force -Path $runDir | Out-Null
    $env:JAVA_HOME='C:\Users\gigam\.jdks\corretto-21.0.9'
    $env:PATH="$env:JAVA_HOME\bin;$savedPath"
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD='1'
    Push-Location $repoRoot
    try {
        $ErrorActionPreference='Continue'
        $selection=@();if($TestSelection){$selection += "-Dtest=$TestSelection"}
        $goal=if($SkipCompile){'surefire:test'}else{'test'}
        & mvn -o $goal "-Dtest.output.directory=$buildDir" '-Denv=dev' "-Dsuite=$Suite" `
            '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' `
            '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
            "-Dsurefire.reportsDirectory=$runDir/surefire-reports" `
            "-Dallure.results.directory=$runDir/allure-results" @selection *> (Join-Path $runDir 'maven.log')
        $runExit=$LASTEXITCODE
    } finally {Pop-Location}
    Write-Output "Run directory: $runDir"
    Write-Output "Maven exit code: $runExit"
} finally {
    $env:JAVA_HOME=$savedJava
    $env:PATH=$savedPath
    $env:PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=$savedDownload
}
exit $runExit
