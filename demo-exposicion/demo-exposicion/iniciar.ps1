# FMAT-Bot - arranque de la demo de exposicion
# Compila el proyecto, pide la clave de Gemini (no se guarda en ningun archivo) y abre el servidor.
Set-Location -Path $PSScriptRoot
Write-Host "Compilando FMAT-Bot..." -ForegroundColor Cyan
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d out $files
if ($LASTEXITCODE -ne 0) { Write-Host "Error al compilar. Revisa que tengas Java 17 o superior." -ForegroundColor Red; Read-Host "Enter para salir"; exit 1 }

$env:FMAT_ADMIN_USER = "admin"
$env:FMAT_ADMIN_PASSWORD = "demoPassword123"

# Modelo de Gemini (Flash-Lite = mas rapido). Para usar el modelo normal pon un # al inicio de la siguiente linea:
$env:FMAT_GEMINI_MODEL = "gemini-flash-lite-latest"

if (-not $env:FMAT_GEMINI_API_KEY) {
    $segura = Read-Host "Pega tu clave de Gemini y presiona Enter (o solo Enter para usar sin IA)" -AsSecureString
    $env:FMAT_GEMINI_API_KEY = [System.Net.NetworkCredential]::new("", $segura).Password
}
if ($env:FMAT_GEMINI_API_KEY) { java -cp out fmatbot.ProbarGemini }

Start-Process "http://127.0.0.1:8080"
Write-Host "Servidor encendido. NO cierres esta ventana. Para apagarlo presiona Ctrl + C." -ForegroundColor Green
java -cp out fmatbot.App
