[CmdletBinding()]
param(
    [string]$SnapshotDirectory,
    [string]$OutputDirectory,
    [string]$BackendImage = 'sha256:83ade5c3b46341f7b7fb6a86e346343ef0c4c882c0f13143cb4e41685cf65ff2',
    [string]$TestImage = 'erp-auto-test:local-parallel',
    [switch]$SkipTestBuild
)

$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent $PSScriptRoot
if (-not $SnapshotDirectory) {
    $SnapshotDirectory = Join-Path (Split-Path -Parent $repoRoot) 'tk/build/local-runtime/dev-refresh-20261123'
}
if (-not $OutputDirectory) {
    $OutputDirectory = Join-Path $repoRoot 'target/local-parallel-inputs'
}

$SnapshotDirectory = (Resolve-Path -LiteralPath $SnapshotDirectory).Path
$output = (New-Item -ItemType Directory -Force -Path $OutputDirectory).FullName
$verificationPath = Join-Path $SnapshotDirectory 'forgejo-update-verification.json'
$verification = Get-Content -Raw -LiteralPath $verificationPath | ConvertFrom-Json
if ($verification.backendHealth -ne 'UP' -or
    $verification.backendCommit -cnotmatch '^[0-9a-f]{40}$' -or
    $verification.frontendCommit -cnotmatch '^[0-9a-f]{40}$' -or
    [long]$verification.schemaVersion -le 0) {
    throw "The local AUT snapshot has no successful version verification: $verificationPath"
}

$dist = (Resolve-Path -LiteralPath (Join-Path $SnapshotDirectory 'forgejo-frontend/dist')).Path
$buildId = (Get-Content -Raw -LiteralPath (Join-Path $dist 'version.json') | ConvertFrom-Json).buildId
if ($buildId -isnot [string] -or [string]::IsNullOrWhiteSpace($buildId)) {
    throw 'Frontend dist/version.json must contain a buildId.'
}
$dump = (Get-Item -LiteralPath (Join-Path $SnapshotDirectory 'dev.dump')).FullName
$realm = (Get-Item -LiteralPath (Join-Path $SnapshotDirectory '../tk-realm.json')).FullName

function Get-ImageId([string]$Reference) {
    $imageId = & docker image inspect --format '{{.Id}}' $Reference
    if ($LASTEXITCODE -ne 0 -or $imageId -cnotmatch '^sha256:[0-9a-f]{64}$') {
        throw "Local image unavailable: $Reference"
    }
    return $imageId
}

$backendId = Get-ImageId $BackendImage
$verifiedLocalBackendId = 'sha256:83ade5c3b46341f7b7fb6a86e346343ef0c4c882c0f13143cb4e41685cf65ff2'
if ($backendId -ceq $verifiedLocalBackendId) {
    $backendRevision = '011e10c132a30e82dd378d4f4bb5d70135ec3384'
} else {
    $backendRevision = & docker image inspect --format '{{index .Config.Labels "org.opencontainers.image.revision"}}' $backendId
    if ($LASTEXITCODE -ne 0) { throw "Cannot verify the backend Git SHA: $backendId" }
}
if ($backendRevision -cne $verification.backendCommit) {
    throw "The backend image Git SHA differs from the verified snapshot: $backendId"
}
$postgresId = Get-ImageId 'postgres:17.0'
$keycloakId = Get-ImageId 'quay.io/keycloak/keycloak:26.4.7'

$framework = & (Join-Path $PSScriptRoot 'prepare-local-parallel-framework.ps1') -BuildOnly -TestImage $TestImage -SkipTestBuild:$SkipTestBuild

$frontendContext = Join-Path $output ".frontend-$([guid]::NewGuid().ToString('N'))"
New-Item -ItemType Directory -Path $frontendContext | Out-Null
try {
    Copy-Item -LiteralPath $dist -Destination (Join-Path $frontendContext 'dist') -Recurse
    Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'local-parallel/frontend.Dockerfile') -Destination (Join-Path $frontendContext 'Dockerfile')
    Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'local-parallel/local-parallel.conf') -Destination $frontendContext
    $frontendIid = Join-Path $frontendContext 'image-id'
    & docker build --iidfile $frontendIid --tag "erp-local-pilot-ui:$($verification.frontendCommit)" `
        --label "org.opencontainers.image.revision=$($verification.frontendCommit)" $frontendContext
    if ($LASTEXITCODE -ne 0) { throw 'Pilot frontend image build failed.' }
    $frontendId = Get-ImageId ((Get-Content -LiteralPath $frontendIid -Raw).Trim())
} finally {
    $resolvedContext = (Resolve-Path -LiteralPath $frontendContext).Path
    $expectedParent = [System.IO.Path]::GetFullPath($output)
    if ((Split-Path -Parent $resolvedContext) -ne $expectedParent -or
        (Split-Path -Leaf $resolvedContext) -cnotmatch '^\.frontend-[a-f0-9]{32}$') {
        throw "Unexpected Docker frontend build context: $resolvedContext"
    }
    Remove-Item -LiteralPath $resolvedContext -Recurse -Force
}

$manifest = [ordered]@{
    aut = [ordered]@{
        backend = [ordered]@{ commit = $verification.backendCommit; imageId = $backendId }
        frontend = [ordered]@{ commit = $verification.frontendCommit; imageId = $frontendId; buildId = $buildId }
    }
    images = [ordered]@{ tests = $framework.imageId; postgres = $postgresId; keycloak = $keycloakId }
    framework = $framework
    schemaVersion = [long]$verification.schemaVersion
    seedSha256 = (Get-FileHash -LiteralPath $dump -Algorithm SHA256).Hash.ToLowerInvariant()
}
$manifestPath = Join-Path $output 'manifest.json'
$temporaryManifest = Join-Path $output ".manifest-$([guid]::NewGuid().ToString('N')).json"
$manifest | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath $temporaryManifest -Encoding utf8NoBOM
[System.IO.File]::Move($temporaryManifest, $manifestPath, $true)
Write-Host "AUT manifest: $manifestPath"
Write-Host "Database dump: $dump"
Write-Host "Keycloak realm template: $realm"
