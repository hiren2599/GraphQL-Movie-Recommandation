@echo off
REM Movie Suggestion App - Quick Start Script for Windows

echo 🎬 Movie Suggestion App - Quick Start
echo =====================================
echo.

REM Check prerequisites
echo Checking prerequisites...

where java >nul 2>nul
if errorlevel 1 (
    echo ❌ Java is not installed
    exit /b 1
)

where mvn >nul 2>nul
if errorlevel 1 (
    echo ❌ Maven is not installed
    exit /b 1
)

where node >nul 2>nul
if errorlevel 1 (
    echo ❌ Node.js is not installed
    exit /b 1
)

echo ✓ All prerequisites found
echo.

REM Build Backend
echo Building Backend Services...
cd backend
call mvn clean install -DskipTests
if errorlevel 1 (
    echo ❌ Backend build failed
    exit /b 1
)
cd ..
echo ✓ Backend built successfully
echo.

REM Build Frontend
echo Installing Frontend Dependencies...
cd frontend
call npm install
if errorlevel 1 (
    echo ❌ Frontend dependency installation failed
    exit /b 1
)
cd ..
echo ✓ Frontend dependencies installed
echo.

echo ✓ Setup completed successfully!
echo.
echo Next steps:
echo 1. Start Movies Service:       cd backend\movies-service ^&^& mvn spring-boot:run
echo 2. Start Preferences Service:  cd backend\preferences-service ^&^& mvn spring-boot:run
echo 3. Start Gateway:              cd backend\gateway ^&^& mvn spring-boot:run
echo 4. Start Frontend:             cd frontend ^&^& npm start
echo.
echo Then open http://localhost:3000 in your browser
