$ErrorActionPreference='Stop'
$base=$PSScriptRoot
$pack=Split-Path $base -Parent
$props=@{}
Get-Content -LiteralPath "$base\payload.properties" | ForEach-Object {$v=$_ -split '=',2;if($v.Count -eq 2){$props[$v[0]]=$v[1]}}
if($props.version -notmatch '^[a-zA-Z0-9.-]+$' -or $props.file -ne 'runtime-windows-x64.zip'){throw 'Invalid payload metadata'}
$archive=Join-Path $base $props.file
$stream=[IO.File]::OpenRead($archive);$digest=[Security.Cryptography.SHA256]::Create()
try {$hash=([BitConverter]::ToString($digest.ComputeHash($stream))).Replace('-','').ToLowerInvariant()}
finally {$stream.Dispose();$digest.Dispose()}
if($hash -ne $props.sha256){throw 'Payload checksum mismatch'}
$java=Join-Path $base ('state\'+$props.version+'\java\bin\java.exe')
if(-not (Test-Path -LiteralPath $java)){
 [void][Reflection.Assembly]::LoadWithPartialName('System.IO.Compression.FileSystem')
 $seed=Join-Path $base ('seed-'+[guid]::NewGuid().ToString())
 [IO.Directory]::CreateDirectory($seed) | Out-Null
 $zip=[IO.Compression.ZipFile]::OpenRead($archive)
 try {
  foreach($entry in $zip.Entries){
   if(-not $entry.FullName.StartsWith('java/') -or $entry.FullName.EndsWith('/')){continue}
   if($entry.FullName.Contains('..') -or $entry.FullName.Contains(':') -or $entry.FullName.Contains('\')){throw 'Unsafe archive path'}
   $dest=[IO.Path]::GetFullPath((Join-Path $seed $entry.FullName))
   if(-not $dest.StartsWith($seed+'\',[StringComparison]::OrdinalIgnoreCase)){throw 'Archive escaped destination'}
   [IO.Directory]::CreateDirectory([IO.Path]::GetDirectoryName($dest)) | Out-Null
   [IO.Compression.ZipFileExtensions]::ExtractToFile($entry,$dest,$false)
  }
 } finally {$zip.Dispose()}
 $java=Join-Path $seed 'java\bin\java.exe'
}
& $java -cp "$base\bootstrap.jar" manhunt.bootstrap.Bootstrap --install $pack
if($LASTEXITCODE -ne 0){throw 'Offline installation failed'}
Write-Output 'Cleanroom runtime ready. Launch this Forge profile with its default Java 8.'
