param(
    [Parameter(Mandatory = $true)][string]$CompiledRun,
    [Parameter(Mandatory = $true)][string]$RunId,
    [ValidateSet('relocation-batch-quick-fill','framework')][string]$Suite='relocation-batch-quick-fill',
    [string]$Test
)
$ErrorActionPreference='Stop'
$root=Split-Path -Parent $PSScriptRoot
$source=Join-Path $root "target/$CompiledRun"
$dest=Join-Path $root "target/$RunId"
if (Test-Path $dest) { throw 'Run directory already exists' }
New-Item -ItemType Directory $dest | Out-Null
Copy-Item -LiteralPath "$source/classes" -Destination $dest -Recurse
Copy-Item -LiteralPath "$source/test-classes" -Destination $dest -Recurse
$report = Get-ChildItem -Path "$source/surefire-reports/TEST-*.xml" -File | Select-Object -First 1
if (-not $report) { throw 'Completed source run has no JUnit XML report' }
[xml]$xml=Get-Content -LiteralPath $report.FullName -Raw
$runtimeCp=($xml.testsuite.properties.property | Where-Object { $_.name -eq 'java.class.path' }).value
if (-not $runtimeCp) { throw 'Runtime classpath missing' }
$javaRoot='C:\Users\gigam\.jdks\corretto-21.0.9'
$savedJava=$env:JAVA_HOME
$savedPath=$env:PATH
try {
    $env:JAVA_HOME=$javaRoot
    $env:PATH="$javaRoot/bin;$savedPath"
    Push-Location $root
    try {
        $cp="$dest/classes;$dest/test-classes;$runtimeCp"
        & "$javaRoot/bin/javac.exe" '-encoding' 'UTF-8' '-proc:none' '-cp' $cp '-d' "$dest/classes" `
            'src/main/java/com/erp/fixtures/ReceivedDateFixture.java' 'src/main/java/com/erp/fixtures/RelocationBatchQuickFillFixture.java'
        if ($LASTEXITCODE -ne 0) { throw 'Fixture compilation failed' }
        & "$javaRoot/bin/javac.exe" '-encoding' 'UTF-8' '-proc:none' '-cp' $cp '-d' "$dest/test-classes" `
            'src/test/java/com/erp/tests/ui/RelocationBatchQuickFillUiTest.java' `
            'src/test/java/com/erp/tests/functional/relocation/RelocationBatchQuickFillApiTest.java'
        if ($LASTEXITCODE -ne 0) { throw 'Test compilation failed' }
        $selection=@()
        if ($Test) { $selection += "-Dtest=$Test" }
        $ErrorActionPreference='Continue'
        & mvn surefire:test "-Dtest.output.directory=$dest" '-Denv=dev' "-Dsuite=$Suite" @selection `
            '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' '-Dtcm.enabled=false' `
            '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome' `
            "-Dallure.results.directory=$dest/allure-results" *> "$dest/maven.log"
        $code=$LASTEXITCODE
    } finally { Pop-Location }
} finally { $env:JAVA_HOME=$savedJava; $env:PATH=$savedPath }
Write-Output "Run directory: $dest; Maven exit code: $code"
exit $code
