<#
.SYNOPSIS
    PixelBoard / Custom Keyboard - Windows 11 Build & Patch Automation Script
.DESCRIPTION
    Native PowerShell automation script for compiling patch bundles, running patcher.jar,
    sanitizing Android resources, and signing the output APK on Windows 11.
.PARAMETER Rebuild
    Recompile the patch bundle (.mpp) from pixelboard-patches/ using Gradle.
.PARAMETER InputApk
    Path to the input stock Gboard APK (default: input/gboard.apk).
.PARAMETER VerifyOnly
    Inspect development environment, Java, Android SDK tools, and patch bundle without patching an APK.
#>

[CmdletBinding()]
param (
    [Alias("r", "compile")]
    [switch]$Rebuild,

    [Alias("i")]
    [string]$InputApk = "input/gboard.apk",

    [Alias("c", "config")]
    [switch]$ApplyConfig,

    [string]$ConfigFile = "keyboard.config.json",

    [switch]$VerifyOnly
)

$ErrorActionPreference = "Stop"
$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $ScriptDir

Write-Host "========================================================" -ForegroundColor Cyan
Write-Host " Android Keyboard Patcher & Build System (Windows 11)" -ForegroundColor Cyan
Write-Host "========================================================" -ForegroundColor Cyan

# 1. Detect Java 21+
$JavaBin = $null
$cleanedJavaHome = if ($env:JAVA_HOME) { $env:JAVA_HOME.TrimEnd('\', '/') } else { $null }

$JavaCandidates = @(
    (Join-Path $cleanedJavaHome "bin\java.exe"),
    "C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot\bin\java.exe",
    "C:\Program Files\Java\jdk-21\bin\java.exe",
    (Get-Command java -ErrorAction SilentlyContinue | Select-Object -ExpandProperty Source)
) | Where-Object { $_ -ne $null -and (Test-Path $_) }

foreach ($candidate in $JavaCandidates) {
    try {
        $pinfo = New-Object System.Diagnostics.ProcessStartInfo
        $pinfo.FileName = $candidate
        $pinfo.Arguments = "-version"
        $pinfo.RedirectStandardError = $true
        $pinfo.UseShellExecute = $false
        $pinfo.CreateNoWindow = $true
        $p = [System.Diagnostics.Process]::Start($pinfo)
        $stderr = $p.StandardError.ReadToEnd()
        $p.WaitForExit()

        if ($stderr -match 'version "([0-9]+)') {
            $majorVer = [int]$Matches[1]
            if ($majorVer -ge 21) {
                $JavaBin = $candidate
                break
            }
        }
    } catch {}
}

if (-not $JavaBin) {
    Write-Error "Error: Java 21 or higher is required. Please set JAVA_HOME to a valid JDK 21+ installation."
}
Write-Host "[OK] Java 21+ Runtime : $JavaBin" -ForegroundColor Green

# 2. Detect Android SDK & Build Tools
$AndroidHome = $env:ANDROID_HOME
if (-not $AndroidHome) { $AndroidHome = $env:ANDROID_SDK_ROOT }
if (-not $AndroidHome -or -not (Test-Path $AndroidHome)) {
    $AndroidHome = "C:\AndroidSDK"
}

$ZipalignBin = $null
$ApksignerBin = $null
if (Test-Path "$AndroidHome\build-tools") {
    $toolsDirs = Get-ChildItem "$AndroidHome\build-tools" | Sort-Object Name -Descending
    foreach ($dir in $toolsDirs) {
        $za = Join-Path $dir.FullName "zipalign.exe"
        $as = Join-Path $dir.FullName "apksigner.bat"
        if ((Test-Path $za) -and (Test-Path $as)) {
            $ZipalignBin = $za
            $ApksignerBin = $as
            break
        }
    }
}

if ($ZipalignBin) {
    Write-Host "[OK] Android Tools    : Found in $(Split-Path -Parent $ZipalignBin)" -ForegroundColor Green
} else {
    Write-Warning "Android build-tools (zipalign / apksigner) not found in '$AndroidHome\build-tools'. Resource sanitization will fallback to unaligned mode."
}

# 3. Detect Python
$PythonBin = (Get-Command python -ErrorAction SilentlyContinue | Select-Object -ExpandProperty Source)
if ($PythonBin) {
    Write-Host "[OK] Python Runtime   : $PythonBin" -ForegroundColor Green
} else {
    Write-Warning "Python not found in PATH. Required for sanitize_apk_resources.py."
}

# 4. Resolve Patch Version
$PatchVersion = "1.3.5"
$gradleProp = "pixelboard-patches\gradle.properties"
if (Test-Path $gradleProp) {
    Get-Content $gradleProp | ForEach-Object {
        if ($_ -match '^\s*version\s*=\s*(.+)$') {
            $PatchVersion = $Matches[1].Trim()
        }
    }
}
$MppPath = "patches\PixelBoard.mpp"

if ($VerifyOnly) {
    Write-Host "`n[OK] Environment and toolchain verification complete!" -ForegroundColor Green
    Write-Host "Patch version target : v$PatchVersion" -ForegroundColor White
    $mppStatus = if (Test-Path $MppPath) { "Present (" + (Get-Item $MppPath).Length + " bytes)" } else { "Missing (run -Rebuild)" }
    Write-Host "Pre-bundled patch    : $mppStatus" -ForegroundColor White
    if (Test-Path $ConfigFile) {
        Write-Host "Declarative config   : Present ($ConfigFile)" -ForegroundColor White
    }
    exit 0
}

# 5. Patch Recompilation from Source
if ($Rebuild -or -not (Test-Path $MppPath)) {
    Write-Host "`n=== Compiling Patch Bundle (.mpp) from Source ===" -ForegroundColor Yellow
    Set-Location "pixelboard-patches"
    .\gradlew.bat clean :patches:buildAndroid
    Set-Location $ScriptDir

    $compiledMpp = "pixelboard-patches\patches\build\libs\patches-$PatchVersion.mpp"
    if (-not (Test-Path $compiledMpp)) {
        $candidates = Get-ChildItem "pixelboard-patches\patches\build\libs\patches-*.mpp" -ErrorAction SilentlyContinue |
            Where-Object { $_.Name -notmatch "javadoc" -and $_.Name -notmatch "sources" }
        if ($candidates) {
            $compiledMpp = $candidates[0].FullName
        }
    }

    if (-not (Test-Path $compiledMpp)) {
        Write-Error "Error: Patch bundle failed to build at pixelboard-patches\patches\build\libs\"
    }

    if (-not (Test-Path "patches")) { New-Item -ItemType Directory -Path "patches" | Out-Null }
    Copy-Item $compiledMpp -Destination $MppPath -Force
    Copy-Item $compiledMpp -Destination "patches\patches-$PatchVersion.mpp" -Force
    Write-Host "[OK] Patch bundle compiled & synced to: $MppPath" -ForegroundColor Green
} else {
    Write-Host "[OK] Using local patch bundle: $MppPath" -ForegroundColor Green
}

# 6. Check for Input APK
if (-not (Test-Path $InputApk)) {
    Write-Host "`nNotice: Stock Gboard base APK not found at: '$InputApk'" -ForegroundColor Yellow
    Write-Host "To produce a patched, ready-to-install APK:" -ForegroundColor White
    Write-Host "  1. Download stock Gboard release APK v18.6.3.100 (arm64-v8a)" -ForegroundColor Cyan
    Write-Host "     Target version: 18.6.3.1002251336-release-arm64-v8a" -ForegroundColor Gray
    Write-Host "  2. Place it at '$InputApk' (or pass -InputApk path)" -ForegroundColor Cyan
    Write-Host "  3. Re-run: .\build.ps1`n" -ForegroundColor Cyan
    Write-Host "[OK] Patch engine and build scripts are fully configured and ready." -ForegroundColor Green
    exit 0
}

# 6b. Automatically Fuse Split APK Resources if present
$SplitsDir = "input\splits"
$FusedApk = "input\fused_gboard.apk"
$ForbiddenSplits = @("split_brella_feature_split.apk", "split_tenoranimation_feature_split.apk")

if ((Test-Path $SplitsDir) -and (Get-ChildItem "$SplitsDir\*.apk" -ErrorAction SilentlyContinue)) {
    Write-Host "`n=== Pre-Fusing Split APK Resources (Density drawables & Shift key) ===" -ForegroundColor Yellow
    $AllowedSplitsDir = "input\allowed-splits"
    if (Test-Path $AllowedSplitsDir) { Remove-Item -Recurse -Force $AllowedSplitsDir }
    New-Item -ItemType Directory -Path $AllowedSplitsDir | Out-Null

    Get-ChildItem "$SplitsDir\*.apk" | ForEach-Object {
        if ($ForbiddenSplits -notcontains $_.Name -and $_.Name.StartsWith("split_config.")) {
            Write-Host "  -> Including split: $($_.Name)" -ForegroundColor Cyan
            Copy-Item $_.FullName -Destination $AllowedSplitsDir
        } else {
            Write-Host "  -> Excluding large feature split ($($_.Length / 1MB | ForEach-Object {'{0:N1}' -f $_}) MB): $($_.Name)" -ForegroundColor DarkGray
        }
    }

    if (-not (Test-Path "tools\com\keyboard\qwerton\tools\FuseApkSplits.class")) {
        Write-Host "Compiling FuseApkSplits..." -ForegroundColor White
        & javac -encoding UTF-8 -cp "tools\patcher.jar" -d tools tools\FuseApkSplits.java
    }
    Write-Host "Running FuseApkSplits on safe density splits..." -ForegroundColor White
    & $JavaBin -cp "tools\patcher.jar;tools" com.keyboard.qwerton.tools.FuseApkSplits "$InputApk" "$AllowedSplitsDir" "$FusedApk"
    if (Test-Path $AllowedSplitsDir) { Remove-Item -Recurse -Force $AllowedSplitsDir }

    if ((Test-Path $FusedApk) -and ((Get-Item $FusedApk).Length -gt 1000000)) {
        Write-Host "[OK] Using unified fused APK: $FusedApk" -ForegroundColor Green
        $InputApk = $FusedApk
    }
}

# 7. Apply Patches
Write-Host "`n=== Applying Patches to $InputApk ===" -ForegroundColor Yellow
if (-not (Test-Path "output")) { New-Item -ItemType Directory -Path "output" | Out-Null }
if (-not (Test-Path "tools\patcher-data")) { New-Item -ItemType Directory -Path "tools\patcher-data" | Out-Null }

$KeystorePath = "tools\patcher-data\qwerton.keystore"
if (-not (Test-Path $KeystorePath)) {
    Write-Host "Generating release keystore: $KeystorePath..." -ForegroundColor Yellow
    & keytool -genkeypair `
        -keystore "$KeystorePath" `
        -alias qwerton `
        -keyalg RSA `
        -keysize 4096 `
        -validity 10000 `
        -storepass qwerton `
        -keypass qwerton `
        -dname "CN=Qwerton, OU=Mobile Keyboard Engineering, O=Qwerton, L=San Francisco, ST=California, C=US" 2>&1 | Out-Null
}

$PatcherJar = "tools\patcher.jar"
if (-not (Test-Path $PatcherJar)) {
    Write-Error "Error: $PatcherJar not found."
}

$EffectiveOptionsFile = "options.json"
$TargetAppName = "Qwerton"
if ($ApplyConfig) {
    if (Test-Path $ConfigFile) {
        Write-Host "`n=== Applying Declarative Config from $ConfigFile ===" -ForegroundColor Cyan
        try {
            $cfg = Get-Content $ConfigFile -Raw | ConvertFrom-Json
            if ($cfg.project.displayName) {
                $TargetAppName = $cfg.project.displayName
                Write-Host "Target Application Name: $TargetAppName" -ForegroundColor Green
            }
            $tmpOptions = "tools\patcher-data\active-options.json"
            $optionsData = Get-Content "options.json" -Raw | ConvertFrom-Json
            if ($optionsData[0].patches."Package Rename".options) {
                $optionsData[0].patches."Package Rename".options.app_display_name = $TargetAppName
            }
            $singleJson = $optionsData[0] | ConvertTo-Json -Depth 10
            $jsonText = "[`n$singleJson`n]"
            [System.IO.File]::WriteAllText((Resolve-Path -Path "tools\patcher-data").Path + "\active-options.json", $jsonText, [System.Text.UTF8Encoding]::new($false))
            $EffectiveOptionsFile = $tmpOptions
            Write-Host "[OK] Dynamic options prepared: $tmpOptions" -ForegroundColor Green
        } catch {
            Write-Warning "Could not parse $ConfigFile; using default options.json ($($_.Exception.Message))"
        }
    } else {
        Write-Warning "Config file '$ConfigFile' not found; using default options.json"
    }
}

Write-Host "Executing patcher.jar..." -ForegroundColor White
& $JavaBin -jar $PatcherJar patch `
    --patches="$MppPath" `
    --options-file="$EffectiveOptionsFile" `
    --striplibs="arm64-v8a" `
    --signer="Qwerton" `
    --keystore="$KeystorePath" `
    --keystore-password="qwerton" `
    --keystore-entry-alias="qwerton" `
    --keystore-entry-password="qwerton" `
    --temporary-files-path="tools\patcher-data\tmp" `
    -o="output\Qwerton.apk" `
    -r="output\patching-result.json" `
    -f `
    "$InputApk"

if ($LASTEXITCODE -ne 0) {
    Write-Error "Patching failed with exit code $LASTEXITCODE"
}

# 8. Sanitize Resources
if ($PythonBin -and (Test-Path "tools\sanitize_apk_resources.py")) {
    Write-Host "`nSanitizing APK resources and re-signing..." -ForegroundColor White
    & $PythonBin "tools\sanitize_apk_resources.py" "output\Qwerton.apk" "$InputApk" "$KeystorePath" "qwerton" "qwerton"
}

if ($TargetAppName -ne "Qwerton") {
    Copy-Item "output\Qwerton.apk" "output\$TargetAppName.apk" -Force
    Write-Host "Custom-branded APK saved to: output\$TargetAppName.apk" -ForegroundColor Green
}

# 9. Versioned Copy
if (Test-Path "output\patching-result.json") {
    $resultJson = Get-Content "output\patching-result.json" -Raw
    if ($resultJson -match '"packageVersion":"([^"-]+)') {
        $gboardVer = $Matches[1]
        Copy-Item "output\Qwerton.apk" "output\Qwerton-$gboardVer.apk" -Force
        Write-Host "Versioned APK saved to: output\Qwerton-$gboardVer.apk" -ForegroundColor Green
    }
}
if ($PatchVersion) {
    Copy-Item "output\Qwerton.apk" "output\Qwerton-$PatchVersion.apk" -Force
}

Write-Host "`n[OK] Successfully built: output\Qwerton.apk!" -ForegroundColor Green
