#Requires -Version 5.1
<#
.SYNOPSIS
  Replaces template coordinates and moves Java package directories.
.EXAMPLE
  .\scripts\rename-template.ps1 -NewGroupId com.acme.orders -NewRootArtifactId orders-service `
    -NewBasePackage com.acme.orders -NewAppName orders-service
#>
param(
    [Parameter(Mandatory = $true)][string]$NewGroupId,
    [Parameter(Mandatory = $true)][string]$NewRootArtifactId,
    [Parameter(Mandatory = $true)][string]$NewBasePackage,
    [Parameter(Mandatory = $true)][string]$NewAppName
)

$ErrorActionPreference = "Stop"

$OldGroupId = "com.example.template"
$OldRootArtifactId = "service-template"
$OldBasePackage = "com.example.template"
$OldAppName = "service-template"

$Root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
Set-Location $Root

$files = Get-ChildItem -Path $Root -Recurse -File | Where-Object {
    $_.FullName -notmatch '\\\.git\\|\\target\\' -and (
        $_.Extension -in @(".java", ".yml", ".yaml", ".md", ".xml") -or
        $_.Name -eq "Dockerfile" -or
        $_.FullName -match '\\.github\\workflows\\[^\\]+\.ya?ml$'
    )
}

foreach ($f in $files) {
    $c = [System.IO.File]::ReadAllText($f.FullName)
    if ($c.Contains($OldGroupId) -or $c.Contains($OldRootArtifactId) -or $c.Contains($OldBasePackage) -or $c.Contains($OldAppName)) {
        $c = $c.Replace($OldGroupId, $NewGroupId)
        $c = $c.Replace($OldRootArtifactId, $NewRootArtifactId)
        $c = $c.Replace($OldBasePackage, $NewBasePackage)
        $c = $c.Replace($OldAppName, $NewAppName)
        [System.IO.File]::WriteAllText($f.FullName, $c)
    }
}

$oldPath = $OldBasePackage -replace "\.", "\\"
$newPath = $NewBasePackage -replace "\.", "\\"

foreach ($kind in @("main", "test")) {
    $srcOld = Join-Path $Root "src\$kind\java\$oldPath"
    $srcNew = Join-Path $Root "src\$kind\java\$newPath"
    if (Test-Path -LiteralPath $srcOld) {
        $parent = Split-Path -Parent $srcNew
        if (-not (Test-Path -LiteralPath $parent)) {
            New-Item -ItemType Directory -Path $parent -Force | Out-Null
        }
        Move-Item -LiteralPath $srcOld -Destination $srcNew
    }
}

Write-Host "Rename complete. Run: mvn -B clean verify"
