[CmdletBinding()]
param([switch]$Uninstall)
$ErrorActionPreference = 'Stop'
$name = 'ERP local test results cleanup (7 days)'
$homeDir = Join-Path $env:LOCALAPPDATA 'ERP-TestResults'
$installed = Join-Path $homeDir 'cleanup_erp_results.py'
$source = Join-Path $PSScriptRoot 'cleanup_erp_results.py'
$arguments = '-I -B -S "' + $installed + '" --scheduled'
$identity = [Security.Principal.WindowsIdentity]::GetCurrent().Name
$existing = Get-ScheduledTask -TaskPath '\' | Where-Object { $_.TaskName -eq $name }
if ($existing -and ($existing.Actions.Count -ne 1 -or $existing.Actions[0].Arguments -ne $arguments)) {
    throw 'A different scheduled task is using this name.'
}
if ($Uninstall) {
    if ($existing) { Unregister-ScheduledTask -TaskPath '\' -TaskName $name -Confirm:$false }
    return
}
if ($existing -and $existing.State -eq 'Running') { throw 'Cleanup is already running.' }
$project = Join-Path $env:USERPROFILE 'IdeaProjects\erp-auto-test'
if ((Split-Path -Parent $PSScriptRoot) -ne $project -or $project -notlike 'C:\*') {
    throw 'Install from the local ERP project on drive C.'
}
$python = (Get-Command python.exe -CommandType Application | Select-Object -First 1).Source
$pythonw = Join-Path (Split-Path $python) 'pythonw.exe'
if (!(Test-Path -LiteralPath $pythonw -PathType Leaf)) { throw 'Missing pythonw.exe' }
& $python -I -B -S -c "import sys; sys.exit(sys.version_info < (3,12))"
if ($LASTEXITCODE -ne 0) { throw 'Python 3.12 or later is required.' }
if (!(Test-Path -LiteralPath $homeDir)) {
    New-Item -Path $homeDir -ItemType Directory | Out-Null
}
foreach ($path in @($source,$homeDir,$installed)) {
    if ((Test-Path -LiteralPath $path) -and
            ((Get-Item -LiteralPath $path -Force).Attributes -band [IO.FileAttributes]::ReparsePoint)) {
        throw "Refusing redirected path $path"
    }
}
Copy-Item -LiteralPath $source -Destination $installed
if ((Get-FileHash -LiteralPath $source).Hash -ne (Get-FileHash -LiteralPath $installed).Hash) {
    throw 'Installed script verification failed.'
}
$action = New-ScheduledTaskAction -Execute $pythonw -Argument $arguments -WorkingDirectory $homeDir
$daily = New-ScheduledTaskTrigger -Daily -At '03:30'
$logon = New-ScheduledTaskTrigger -AtLogOn -User $identity
$principal = New-ScheduledTaskPrincipal -UserId $identity -LogonType Interactive -RunLevel Limited
$settings = New-ScheduledTaskSettingsSet -StartWhenAvailable -AllowStartIfOnBatteries -DontStopIfGoingOnBatteries -MultipleInstances IgnoreNew -ExecutionTimeLimit (New-TimeSpan -Hours 6) -RestartCount 2 -RestartInterval (New-TimeSpan -Minutes 30)
Register-ScheduledTask -TaskPath '\' -TaskName $name -Action $action -Trigger @($daily,$logon) -Principal $principal -Settings $settings -Force -Description "Remove generated ERP results older than 7 days only under $project\target. Log: $homeDir\cleanup.jsonl"
