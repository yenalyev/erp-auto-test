[CmdletBinding()]
param(
    [string]$ManifestPath,
    [string]$TestImage = 'erp-auto-test:local-parallel',
    [switch]$BuildOnly,
    [switch]$SkipTestBuild
)

$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
if (-not $ManifestPath) {
    $ManifestPath = Join-Path $repoRoot 'target/local-parallel-inputs/manifest.json'
}
if (-not $BuildOnly) {
    $ManifestPath = (Resolve-Path -LiteralPath $ManifestPath).Path
}

function Get-FrameworkFingerprint {
    $digest = & python (Join-Path $PSScriptRoot 'run_local_parallel.py') --framework-fingerprint
    if ($LASTEXITCODE -ne 0 -or $digest -cnotmatch '^[0-9a-f]{64}$') {
        throw 'Could not fingerprint the local framework build inputs.'
    }
    return $digest
}

$revision = & git -C $repoRoot rev-parse HEAD
if ($LASTEXITCODE -ne 0 -or $revision -cnotmatch '^[0-9a-f]{40}$') {
    throw 'Could not read the Git revision of the local framework.'
}
$status = & git -C $repoRoot status --porcelain --untracked-files=normal -- Dockerfile .dockerignore pom.xml src scripts/check_image_inputs.py
if ($LASTEXITCODE -ne 0) { throw 'Could not read the status of the framework build inputs.' }
$fingerprint = Get-FrameworkFingerprint

if (-not $SkipTestBuild) {
    $buildArgs = @('build', '--build-arg', 'WARM_SUREFIRE=true', '--build-arg', "VCS_REF=$revision",
        '--build-arg', "FRAMEWORK_SOURCE_SHA256=$fingerprint", '--tag', $TestImage, $repoRoot)
    & docker @buildArgs | Out-Host
    if ($LASTEXITCODE -ne 0) { throw 'Pilot test image build failed.' }
}

$inspect = & docker image inspect --format '{{json .}}' $TestImage
if ($LASTEXITCODE -ne 0) { throw "Local framework image is unavailable: $TestImage" }
$image = $inspect | ConvertFrom-Json
$labels = $image.Config.Labels
if ($image.Id -cnotmatch '^sha256:[0-9a-f]{64}$' -or
    $labels.'org.opencontainers.image.revision' -cne $revision -or
    $labels.'com.erp.test.framework.source-sha256' -cne $fingerprint) {
    throw 'Framework image does not match the current checkout. Build the test image before reusing it.'
}
if ((Get-FrameworkFingerprint) -cne $fingerprint) {
    throw 'Framework build inputs changed during the build. Repeat the framework preparation.'
}

$framework = [ordered]@{
    gitRevision = $revision
    sourceSha256 = $fingerprint
    imageId = $image.Id
    worktreeChanges = [bool]$status
}
if ($BuildOnly) {
    return $framework
}

$manifest = Get-Content -Raw -LiteralPath $ManifestPath | ConvertFrom-Json -AsHashtable
$manifest.images.tests = $framework.imageId
$manifest.framework = $framework
$temporaryManifest = Join-Path (Split-Path -Parent $ManifestPath) ".manifest-$([guid]::NewGuid().ToString('N')).json"
$manifest | ConvertTo-Json -Depth 7 | Set-Content -LiteralPath $temporaryManifest -Encoding utf8NoBOM
[System.IO.File]::Move($temporaryManifest, $ManifestPath, $true)
Write-Host "Framework $revision ($($framework.imageId))"
Write-Host "Updated framework in $ManifestPath"
