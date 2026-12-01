# deploy.ps1 —— 一键部署：停容器、打包、清旧包、放新包、启动
param(
    [string]$TomcatHome = "C:\Users\dequa\Doubao\chats\2026-09-19\new-chat\javaee_work\tools\apache-tomcat-9.0.85",
    [string]$ProjectDir = "C:\Users\dequa\Doubao\chats\2026-09-19\new-chat\javaee_work\partner\java-student-manage-system-main",
    [string]$Maven = "C:\Users\dequa\Doubao\chats\2026-09-19\new-chat\javaee_work\tools\apache-maven-3.8.6\bin\mvn.cmd"
)
$ErrorActionPreference = "Stop"

Write-Host "[1/5] 停止 Tomcat" -ForegroundColor Cyan
Get-Process java -ErrorAction SilentlyContinue | Stop-Process -Force
Start-Sleep -Seconds 2

Write-Host "[2/5] 备份上一版" -ForegroundColor Cyan
if (Test-Path "$TomcatHome\webapps\score-management.war") {
    Copy-Item "$TomcatHome\webapps\score-management.war" "$TomcatHome\webapps\score-management.war.bak" -Force
}

Write-Host "[3/5] 构建" -ForegroundColor Cyan
Push-Location $ProjectDir
& $Maven -B clean package
Pop-Location
$war = Join-Path $ProjectDir "target\score-management.war"
if (-not (Test-Path $war)) { throw "构建失败：找不到 $war" }
Write-Host ("      war 字节数：" + (Get-Item $war).Length)

Write-Host "[4/5] 清旧包并复制新包" -ForegroundColor Cyan
Remove-Item "$TomcatHome\webapps\score-management" -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item "$TomcatHome\webapps\score-management.war" -Force -ErrorAction SilentlyContinue
Copy-Item $war "$TomcatHome\webapps\" -Force

Write-Host "[5/5] 启动 Tomcat" -ForegroundColor Cyan
$env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_261"
$env:CATALINA_HOME = $TomcatHome
Start-Process -FilePath "$TomcatHome\bin\startup.bat" -WindowStyle Hidden
Write-Host "部署完成，访问 http://localhost:18080/score-management/" -ForegroundColor Green
