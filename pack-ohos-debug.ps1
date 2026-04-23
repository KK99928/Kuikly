# 一键：shared(K/N) -> libshared.so -> 拷贝到 entry -> ohpm -> assembleHap（Debug 签名 HAP）
# 用法：在仓库根目录执行  powershell -ExecutionPolicy Bypass -File .\pack-ohos-debug.ps1
# 若 DevEco / SDK 不在 D 盘，请改下面两个变量。

$DevecoRoot = "D:\SOFT\DevEco Studio"
$env:OHOS_SDK_HOME = "$DevecoRoot\sdk\default\openharmony"
$env:DEVECO_SDK_HOME = "$DevecoRoot\sdk"
$ErrorActionPreference = "Stop"
$Root = if ($PSScriptRoot) { $PSScriptRoot } else { Split-Path -Parent $MyInvocation.MyCommand.Path }
Set-Location $Root

Write-Host "[1/4] Gradle linkDebugSharedOhosArm64..."
& "$Root\gradlew.bat" -c "$Root\settings.ohos.gradle.kts" :shared:linkDebugSharedOhosArm64 --no-daemon

$soSrc = Join-Path $Root "shared\build\bin\ohosArm64\debugShared\libshared.so"
$hdrSrc = Join-Path $Root "shared\build\bin\ohosArm64\debugShared\libshared_api.h"
$libDir = Join-Path $Root "ohosApp\entry\libs\arm64-v8a"
$incDir = Join-Path $Root "ohosApp\entry\src\main\cpp\include"
New-Item -ItemType Directory -Force -Path $libDir | Out-Null
New-Item -ItemType Directory -Force -Path $incDir | Out-Null
Write-Host "[2/4] Copy libshared.so + libshared_api.h..."
Copy-Item -Force $soSrc (Join-Path $libDir "libshared.so")
Copy-Item -Force $hdrSrc (Join-Path $incDir "libshared_api.h")

$OhosApp = Join-Path $Root "ohosApp"
Set-Location $OhosApp
Write-Host "[3/4] ohpm install..."
& "$DevecoRoot\tools\ohpm\bin\ohpm.bat" install --all

Write-Host "[4/4] hvigor assembleHap..."
& "$DevecoRoot\tools\node\node.exe" "$DevecoRoot\tools\hvigor\bin\hvigorw.js" --mode module -p module=entry@default -p product=default -p requiredDeviceType=phone assembleHap --analyze=normal --parallel

$hap = Get-Item (Join-Path $Root "ohosApp\entry\build\default\outputs\default\entry-default-signed.hap")
Write-Host ""
Write-Host "Done: $($hap.FullName)"
Write-Host "Size: $($hap.Length) bytes"
