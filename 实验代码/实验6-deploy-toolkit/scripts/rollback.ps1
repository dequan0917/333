# rollback.ps1 —— 回滚到上一版 war 备份
param(
    [string]$TomcatHome = "C:\Users\dequa\Doubao\chats\2026-09-19\new-chat\javaee_work\tools\apache-tomcat-9.0.85"
)
$ErrorActionPreference = "Stop"
$bak = "$TomcatHome\webapps\score-management.war.bak"
if (-not (Test-Path $bak)) { throw "没有可用的备份：$bak" }

Get-Process java -ErrorAction SilentlyContinue | Stop-Process -Force
Start-Sleep -Seconds 2
Remove-Item "$TomcatHome\webapps\score-management" -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item "$TomcatHome\webapps\score-management.war" -Force -ErrorAction SilentlyContinue
Copy-Item $bak "$TomcatHome\webapps\score-management.war" -Force
$env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_261"
Start-Process -FilePath "$TomcatHome\bin\startup.bat" -WindowStyle Hidden
Write-Host "已回滚到备份版本" -ForegroundColor Green
