$ErrorActionPreference = 'Stop'
if ($env:RUNNER_ENVIRONMENT -ne 'github-hosted') { throw 'Run this installation test on a disposable GitHub runner.' }
Add-Type @"
using System.Runtime.InteropServices;
public static class ShellIcons {
    [DllImport("shell32.dll", CharSet = CharSet.Unicode)]
    public static extern uint ExtractIconEx(string file, int index, System.IntPtr large, System.IntPtr small, uint count);
}
"@
$portable = (Resolve-Path 'dist/ArtFinder.exe').Path
$setup = (Resolve-Path 'dist/ArtFinder-Windows-Setup.exe').Path
$folder = Join-Path $env:RUNNER_TEMP 'ArtFinder-install'
$process = Start-Process -FilePath $setup -ArgumentList "/VERYSILENT /SUPPRESSMSGBOXES /NORESTART /TASKS=desktopicon /DIR=`"$folder`"" -WindowStyle Hidden -PassThru -Wait
if ($process.ExitCode -ne 0) { throw "Setup failed with exit code $($process.ExitCode)" }
$installed = Join-Path $folder 'ArtFinder.exe'
if ((Get-FileHash $installed).Hash -ne (Get-FileHash $portable).Hash) {
    throw 'Installed executable differs from the portable build.'
}
foreach ($file in @($portable, $setup, $installed)) {
    $count = [ShellIcons]::ExtractIconEx($file, -1, [IntPtr]::Zero, [IntPtr]::Zero, 0)
    if ($count -ne 1) { throw "Expected one icon group in $file, found $count" }
    Write-Host "Verified icon in $file"
}
$shell = New-Object -ComObject WScript.Shell
foreach ($shortcut in @('DesktopDirectory', 'Programs')) {
    $name = if ($shortcut -eq 'Programs') { 'ArtFinder/ArtFinder.lnk' } else { 'ArtFinder.lnk' }
    $path = Join-Path ([Environment]::GetFolderPath($shortcut)) $name
    if ($shell.CreateShortcut($path).TargetPath -ne $installed) { throw "Invalid shortcut $path" }
    Write-Host "Verified shortcut $path"
}
