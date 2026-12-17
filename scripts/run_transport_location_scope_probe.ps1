param([string]$BuildId='transport-scope-compile-r1',[string]$RunId='transport-location-scope-r1')
$ErrorActionPreference='Stop'
$root=Split-Path -Parent $PSScriptRoot
$run=Join-Path $root "target/$RunId"
$build=Join-Path $root "target/$BuildId"
$audit=Join-Path $root 'docs/audits/2026-12-17/transport-location-scope-r1'
New-Item -ItemType Directory -Force $run | Out-Null
[xml]$xml=Get-Content (Join-Path $root 'target/transport-requests-dev-r6/surefire-reports/TEST-TestSuite.xml') -Raw
$runtimeCp=($xml.testsuite.properties.property | Where-Object {$_.name -eq 'java.class.path'}).value
if(-not $runtimeCp){throw 'Classpath missing'}
$cp="$build/classes;$build/test-classes;$runtimeCp"
$javaRoot='C:/Users/gigam/.jdks/corretto-21.0.9'
& "$javaRoot/bin/javac.exe" '-encoding' 'UTF-8' '-proc:none' '-cp' $cp '-d' $run (Join-Path $root 'scripts/TransportLocationScopeProbe.java')
if($LASTEXITCODE -ne 0){throw 'Probe compile failed'}
& "$javaRoot/bin/java.exe" '-Denv=dev' '-Dframework.browser.channel=chrome' '-Duse.database=false' '-Dsuite.artifact.sweep=false' '-Dfile.encoding=UTF-8' '-cp' "$run;$cp" 'TransportLocationScopeProbe' $audit *> (Join-Path $run 'probe.log')
Write-Output "Probe exit: $LASTEXITCODE; observations: $audit; log: $run/probe.log"
exit $LASTEXITCODE
