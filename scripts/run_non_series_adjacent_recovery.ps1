$ErrorActionPreference='Stop'
$repoRoot=Split-Path -Parent $PSScriptRoot
$javaRoot='C:\Users\gigam\.jdks\corretto-21.0.9'
Push-Location $repoRoot
try {
 [xml]$result=Get-Content 'target/nsp-adjacent-initial-20261029/surefire-reports/TEST-com.erp.tests.functional.non_series_production.NonSeriesAdjacentApiTest.xml' -Raw
 $cp=($result.testsuite.properties.property|Where-Object {$_.name -eq 'java.class.path'}).value
 if(-not $cp){throw 'Runtime classpath missing'}
 $classes=Join-Path $repoRoot 'target/nsp-adjacent-recovery'
 New-Item -ItemType Directory -Force $classes|Out-Null
 & "$javaRoot/bin/javac.exe" '-proc:none' '-cp' $cp '-d' $classes 'scripts/NonSeriesAdjacentRecovery.java'
 if($LASTEXITCODE -ne 0){throw 'Recovery compilation failed'}
 $ErrorActionPreference='Continue'
 & "$javaRoot/bin/java.exe" '-Denv=dev' '-Dframework.browser.channel=chrome' '-cp' "$classes;$cp" 'NonSeriesAdjacentRecovery' `
  'docs/audits/2026-10-29/nsp-adjacent-initial-20261029-recovery-owned.json' `
  'docs/audits/2026-10-29/nsp-adjacent-ui-20261029-recovery-owned.json' `
  'docs/audits/2026-10-29/nsp-adjacent-interrupted-cleanup-recovery.md' *> 'target/nsp-adjacent-recovery.log'
 $ErrorActionPreference='Stop'
 if($LASTEXITCODE -ne 0){throw 'Recovery incomplete; inspect exact failed operation before retry'}
 Write-Output 'Interrupted cleanup restored and verified'
} finally {Pop-Location}
