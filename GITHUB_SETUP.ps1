# GitHub Setup Script for Movie Suggestion App
# This script helps connect your local repository to GitHub

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Movie Suggestion App - GitHub Setup" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

$gitPath = "C:\Program Files\Git\bin\git.exe"

# Check if Git is available
if (-not (Test-Path $gitPath)) {
  Write-Host "❌ Git not found. Please install Git from https://git-scm.com/download/win" -ForegroundColor Red
  exit 1
}

# Get user input
Write-Host ""
Write-Host "Please provide the following information:" -ForegroundColor Yellow

$gitName = Read-Host "Your Name (for git commits)"
$gitEmail = Read-Host "Your GitHub Email"
$githubUsername = Read-Host "Your GitHub Username"

Write-Host ""
Write-Host "Configuring Git..." -ForegroundColor Cyan

# Configure git
& $gitPath config --global user.name $gitName
& $gitPath config --global user.email $gitEmail

Write-Host "✅ Git configured" -ForegroundColor Green

# Go to project directory
cd (Split-Path -Parent $PSCommandPath)

Write-Host ""
Write-Host "Current directory: $(pwd)" -ForegroundColor Cyan

# Check git status
Write-Host ""
Write-Host "Git Status:" -ForegroundColor Cyan
& $gitPath status --short | Select-Object -First 10
Write-Host "... (showing first 10 files)"

# Commit
Write-Host ""
Write-Host "Committing files..." -ForegroundColor Cyan
& $gitPath commit -m "Initial commit: Full movie suggestion app with microservices architecture"

if ($LASTEXITCODE -ne 0) {
  Write-Host "❌ Commit failed" -ForegroundColor Red
  exit 1
}

Write-Host "✅ Files committed" -ForegroundColor Green

# Add remote
Write-Host ""
Write-Host "Adding GitHub remote..." -ForegroundColor Cyan
$remoteUrl = "https://github.com/$githubUsername/movie-suggestion-app.git"
& $gitPath remote add origin $remoteUrl

Write-Host "✅ Remote added: $remoteUrl" -ForegroundColor Green

# Rename branch to main
Write-Host ""
Write-Host "Setting branch to main..." -ForegroundColor Cyan
& $gitPath branch -M main

Write-Host "✅ Branch set to main" -ForegroundColor Green

# Push to GitHub
Write-Host ""
Write-Host "Pushing to GitHub..." -ForegroundColor Cyan
Write-Host "You may be prompted to authenticate. Use your GitHub credentials or PAT token." -ForegroundColor Yellow
Write-Host ""

& $gitPath push -u origin main

if ($LASTEXITCODE -eq 0) {
  Write-Host ""
  Write-Host "========================================" -ForegroundColor Green
  Write-Host "✅ Successfully pushed to GitHub!" -ForegroundColor Green
  Write-Host "========================================" -ForegroundColor Green
  Write-Host ""
  Write-Host "Your repository is now available at:" -ForegroundColor Cyan
  Write-Host "https://github.com/$githubUsername/movie-suggestion-app" -ForegroundColor Yellow
  Write-Host ""
} else {
  Write-Host ""
  Write-Host "❌ Push failed. Please check your credentials and try again." -ForegroundColor Red
  Write-Host "Common issues:" -ForegroundColor Yellow
  Write-Host "  - Incorrect GitHub credentials" -ForegroundColor Yellow
  Write-Host "  - Repository already exists on GitHub" -ForegroundColor Yellow
  Write-Host "  - Network connectivity issues" -ForegroundColor Yellow
}
