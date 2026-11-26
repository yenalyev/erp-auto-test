# Feature TestNG evidence must already be copied by report_non_series_adjacent.py.
$ErrorActionPreference='Stop'
$repoRoot=Split-Path -Parent $PSScriptRoot
$javaRoot='C:\Users\gigam\.jdks\corretto-21.0.9'
$buildDir=Join-Path $repoRoot 'target/nsp-adjacent-viewer-retest-20261029'
Push-Location $repoRoot
$previousJava=$env:JAVA_HOME
$previousPath=$env:PATH
try {
 if(-not(Test-Path 'docs/audits/2026-10-29/nsp-adjacent-viewer-retest-20261029-testng.xml')){throw 'Preserve feature results first'}
 $resultFile=Get-ChildItem (Join-Path $buildDir 'surefire-reports') -Filter 'TEST-*.xml'|Select-Object -First 1
 [xml]$result=Get-Content $resultFile.FullName -Raw
 $cp=($result.testsuite.properties.property|Where-Object {$_.name -eq 'java.class.path'}).value
 if(-not $cp){throw 'Compiled classpath missing'}
 & "$javaRoot/bin/javac.exe" '-proc:none' '-parameters' '-cp' $cp '-d' (Join-Path $buildDir 'test-classes') 'src/test/java/com/erp/tests/functional/non_series_production/NonSeriesAdjacentApiTest.java'
 if($LASTEXITCODE -ne 0){throw 'Current test compilation failed'}
 $env:JAVA_HOME=$javaRoot
 $env:PATH="$javaRoot/bin;$previousPath"
 $ErrorActionPreference='Continue'
 & mvn -o surefire:test "-Dtest.output.directory=$buildDir" '-Denv=dev' '-Dsuite=framework' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' `
  "-Dallure.results.directory=$buildDir/framework-allure-results" *> (Join-Path $buildDir 'framework-maven.log')
 $code=$LASTEXITCODE
 $ErrorActionPreference='Stop'
 Copy-Item -LiteralPath (Join-Path $buildDir 'surefire-reports/testng-results.xml') -Destination 'docs/audits/2026-10-29/nsp-adjacent-framework-last-code-testng.xml'
 Write-Output "Last-code framework exit: $code"
} finally { $env:JAVA_HOME=$previousJava;$env:PATH=$previousPath;Pop-Location }
exit $code
