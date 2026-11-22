@echo off
if exist out rmdir /s /q out
mkdir out
dir /s /b src\*.java > sources.txt
javac --release 11 -encoding UTF-8 -d out @sources.txt
if errorlevel 1 exit /b 1
xcopy resources out /E /I /Y >nul
jar --create --file Smieciara.jar --main-class pl.smieciara.Main -C out .
echo Gotowe: Smieciara.jar