@echo off
echo ========================================
echo   Padel With Us — FastAPI Backend
echo ========================================
echo.

:: Check Python
python --version >nul 2>&1
IF %ERRORLEVEL% NEQ 0 (
    echo [ERREUR] Python n'est pas installe !
    echo Telechargez Python sur https://www.python.org/downloads/
    pause
    exit /b 1
)

:: Install dependencies if needed
echo Installation des dependances...
pip install -r requirements.txt --quiet

echo.
echo Demarrage du serveur FastAPI sur http://localhost:8000
echo Appuyez sur CTRL+C pour arreter.
echo.
uvicorn main:app --host 0.0.0.0 --port 8000 --reload
pause
