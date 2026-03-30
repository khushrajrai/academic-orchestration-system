@echo off
cd /d "%~dp0"

echo === Cleaning old build ===
if exist out rmdir /s /q out

echo === Compiling project ===
for /R src %%f in (*.java) do @echo %%f >> sources.txt
javac -d out @sources.txt

if %ERRORLEVEL% neq 0 (
    echo Compilation failed. Check errors above.
    pause
    exit /b
)

echo === Running program ===
java -cp out edu.ccrm.cli.App

echo === Program finished ===
pause
