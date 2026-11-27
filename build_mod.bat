@echo off
echo === Build Aetheris 1.16.5 Fabric (.jar) ===
where gradle >nul 2>nul
if %errorlevel% neq 0 (
    echo [Error] Gradle not found. Install JDK 8 and Gradle 6.8.3, or use GitHub Actions (.github/workflows/build.yml).
    pause
    exit /b 1
)
gradle build
echo Ready mod jar: build\libs\aetheris-1.16.5-1.0.0.jar
pause
