@echo off
REM Movie Suggestion App - Start All Services
REM This script starts all 4 services in separate windows

setlocal enabledelayedexpansion

REM Set Java, Maven paths
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-25.0.1.8-hotspot
set PATH=!JAVA_HOME!\bin;C:\Maven\bin;C:\Program Files\nodejs;%PATH%

REM Verify installations
echo.
echo ======================================
echo Verifying installations...
echo ======================================
echo.

"%JAVA_HOME%\bin\java.exe" -version
echo.

C:\Maven\bin\mvn.cmd -version
echo.

"C:\Program Files\nodejs\node.exe" -v
echo.

"C:\Program Files\nodejs\npm.cmd" -v
echo.

echo ======================================
echo Starting Movie Suggestion App...
echo ======================================
echo.

REM Change to project directory
cd /d "e:\Github Copilot Projects\movie-suggestion-app"

REM Start Movies Service
echo Starting Movies Service (Port 8081)...
start "Movies Service" cmd /k "cd backend\movies-service && C:\Maven\bin\mvn.cmd spring-boot:run"

REM Wait a bit
timeout /t 3

REM Start Preferences Service
echo Starting Preferences Service (Port 8082)...
start "Preferences Service" cmd /k "cd backend\preferences-service && C:\Maven\bin\mvn.cmd spring-boot:run"

REM Wait a bit
timeout /t 3

REM Start Gateway Service
echo Starting Gateway Service (Port 8080)...
start "Gateway Service" cmd /k "cd backend\gateway && C:\Maven\bin\mvn.cmd spring-boot:run"

REM Wait a bit
timeout /t 3

REM Start Frontend
echo Starting Frontend (Port 3000)...
start "Frontend" cmd /k "cd frontend && "C:\Program Files\nodejs\npm.cmd" install && "C:\Program Files\nodejs\npm.cmd" start"

echo.
echo ======================================
echo All services started!
echo ======================================
echo.
echo Services will start in separate windows:
echo   - Movies Service: Port 8081
echo   - Preferences Service: Port 8082
echo   - Gateway Service: Port 8080
echo   - Frontend: Port 3000
echo.
echo Once all services are running (look for "started on port" messages):
echo   1. Open your browser to: http://localhost:3000
echo   2. GraphQL API: http://localhost:8080/api/graphql
echo   3. API Explorer: http://localhost:8080/api/graphiql
echo.
echo Note: First startup may take 2-5 minutes as dependencies download
echo Press Ctrl+C in any window to stop that service
echo.
pause
