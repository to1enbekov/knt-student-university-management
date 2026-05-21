param(
    [Parameter(Mandatory = $true)]
    [ValidatePattern('^[A-Z][A-Za-z0-9]+$')]
    [string]$NewPrefix
)

$oldPrefix = 'KntStudent'
$root = Resolve-Path (Join-Path $PSScriptRoot '..')

$textFiles = Get-ChildItem -Path $root -Recurse -File |
    Where-Object {
        $_.FullName -notmatch '\\target\\' -and
        $_.FullName -notmatch '\\.git\\' -and
        $_.FullName -ne $PSCommandPath -and
        $_.Extension -in '.java', '.md', '.xml', '.yml', '.yaml', '.http', '.ps1'
    }

foreach ($file in $textFiles) {
    $content = Get-Content -LiteralPath $file.FullName -Raw
    if ($content.Contains($oldPrefix)) {
        $content.Replace($oldPrefix, $NewPrefix) | Set-Content -LiteralPath $file.FullName -NoNewline -Encoding utf8
    }
}

Get-ChildItem -Path (Join-Path $root 'src') -Recurse -File -Filter "$oldPrefix*.java" |
    Sort-Object FullName -Descending |
    ForEach-Object {
        $newName = $_.Name.Replace($oldPrefix, $NewPrefix)
        Rename-Item -LiteralPath $_.FullName -NewName $newName
    }

Write-Host "Renamed class prefix from $oldPrefix to $NewPrefix. Run ./mvnw.cmd test after this."
