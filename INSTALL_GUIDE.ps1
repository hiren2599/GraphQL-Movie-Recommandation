# Movie Suggestion App - Installation Helper Script
# This script will help you install Java, Maven, and Node.js

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Movie Suggestion App - Installation Guide" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check for admin rights
$isAdmin = ([Security.Principal.WindowsPrincipal] [Security.Principal.WindowsIdentity]::GetCurrent()).IsInRole([Security.Principal.WindowsBuiltInRole] "Administrator")

if (-not $isAdmin) {
    Write-Host "⚠️  Please run this script as Administrator for best results" -ForegroundColor Yellow
    Write-Host "Right-click PowerShell and select 'Run as Administrator'" -ForegroundColor Yellow
    Write-Host ""
}

Write-Host "This script will help you install:" -ForegroundColor Green
Write-Host "  1. Java 17 (OpenJDK)" -ForegroundColor Green
Write-Host "  2. Maven 3.9" -ForegroundColor Green
Write-Host "  3. Node.js 18 LTS" -ForegroundColor Green
Write-Host ""

Write-Host "INSTALLATION LINKS:" -ForegroundColor Yellow
Write-Host ""
Write-Host "1️⃣  Java 17 (OpenJDK) - Adoptium:" -ForegroundColor Cyan
Write-Host "    Download: https://adoptium.net/" -ForegroundColor White
Write-Host "    - Choose OpenJDK 17 (LTS)"
Write-Host "    - Windows x64 MSI Installer"
Write-Host "    - Download and run the .msi file"
Write-Host ""

Write-Host "2️⃣  Maven 3.9:" -ForegroundColor Cyan
Write-Host "    Download: https://maven.apache.org/download.cgi" -ForegroundColor White
Write-Host "    - Download: apache-maven-3.9.x-bin.zip"
Write-Host "    - Extract to: C:\Maven"
Write-Host "    - Then add to PATH (see instructions below)"
Write-Host ""

Write-Host "3️⃣  Node.js 18 LTS:" -ForegroundColor Cyan
Write-Host "    Download: https://nodejs.org/" -ForegroundColor White
Write-Host "    - Choose LTS version (18.x or newer)"
Write-Host "    - Windows Installer (.msi)"
Write-Host "    - Download and run the installer"
Write-Host ""

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "STEP-BY-STEP INSTALLATION:" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

Write-Host "STEP 1: Install Java 17" -ForegroundColor Yellow
Write-Host "-" * 40
Write-Host "1. Open: https://adoptium.net/" -ForegroundColor White
Write-Host "2. Click 'Latest LTS Release' button"
Write-Host "3. Select: 'Windows x64' and 'MSI'"
Write-Host "4. Click Download"
Write-Host "5. Run the downloaded .msi file"
Write-Host "6. Click 'Next' through all screens"
Write-Host "7. Accept defaults, click 'Finish'"
Write-Host ""
Read-Host "Press Enter when Java installation is complete"

Write-Host ""
Write-Host "STEP 2: Install Maven" -ForegroundColor Yellow
Write-Host "-" * 40
Write-Host "1. Open: https://maven.apache.org/download.cgi" -ForegroundColor White
Write-Host "2. Download: apache-maven-3.9.x-bin.zip"
Write-Host "3. Extract to: C:\Maven"
Write-Host ""
Write-Host "Adding Maven to PATH:" -ForegroundColor Cyan
Write-Host "4. Press Windows Key + X, select 'System'"
Write-Host "5. Click 'Advanced system settings'"
Write-Host "6. Click 'Environment Variables' button"
Write-Host "7. Under 'System variables', click 'New'"
Write-Host "8. Variable name: MAVEN_HOME"
Write-Host "9. Variable value: C:\Maven"
Write-Host "10. Click OK"
Write-Host "11. Select 'Path' in System variables, click Edit"
Write-Host "12. Click 'New' and add: C:\Maven\bin"
Write-Host "13. Click OK, OK, OK to close all windows"
Write-Host ""
Read-Host "Press Enter when Maven installation and PATH setup is complete"

Write-Host ""
Write-Host "STEP 3: Install Node.js" -ForegroundColor Yellow
Write-Host "-" * 40
Write-Host "1. Open: https://nodejs.org/" -ForegroundColor White
Write-Host "2. Click the LTS version button (18.x or newer)"
Write-Host "3. Run the downloaded .msi installer"
Write-Host "4. Click 'Next' through all screens"
Write-Host "5. Accept defaults, click 'Finish'"
Write-Host ""
Read-Host "Press Enter when Node.js installation is complete"

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "VERIFICATION:" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Close all terminal windows and open a NEW PowerShell window as Administrator" -ForegroundColor Yellow
Write-Host "Then run these commands to verify:" -ForegroundColor Yellow
Write-Host ""
Write-Host "java -version" -ForegroundColor Green
Write-Host "mvn -version" -ForegroundColor Green
Write-Host "node -v" -ForegroundColor Green
Write-Host "npm -v" -ForegroundColor Green
Write-Host ""
Write-Host "If all show versions, you're ready! ✅" -ForegroundColor Green
Write-Host ""

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "NEXT STEPS:" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "After installation, I'll help you run the application with:" -ForegroundColor Cyan
Write-Host "1. Terminal 1: Movies Service" -ForegroundColor White
Write-Host "2. Terminal 2: Preferences Service" -ForegroundColor White
Write-Host "3. Terminal 3: Gateway Service" -ForegroundColor White
Write-Host "4. Terminal 4: Frontend" -ForegroundColor White
Write-Host ""
Write-Host "Let me know when installations are done! 🚀" -ForegroundColor Green
