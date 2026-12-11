@echo off
setlocal
cd /d "%~dp0"
chcp 65001 >nul
where javac >nul 2>nul
if errorlevel 1 (
    echo Java nao encontrado. Instale o JDK 17 ou superior e tente de novo.
    goto fim
)
if exist out rmdir /s /q out
javac --release 17 -encoding UTF-8 -d out -sourcepath src src\elevador\App.java
if errorlevel 1 goto fim
java -cp out elevador.App
:fim
echo %cmdcmdline% | find /i "%~0" >nul && pause
