@echo off
echo ===================================================
echo Pushing Project to GitHub Repository
echo Target: https://github.com/Siddhant8055/LastTask.git
echo ===================================================
echo.

:: Initialize Git repository if it hasn't been already
if not exist .git (
    echo [1/5] Initializing local Git repository...
    git init
) else (
    echo [1/5] Git repository already initialized.
)

:: Add all files to staging (respecting .gitignore)
echo [2/5] Staging files...
git add .

:: Commit files
echo [3/5] Committing changes...
git commit -m "Initial commit with professional README and gitignore"

:: Set branch name to main
echo [4/5] Setting default branch to main...
git branch -M main

:: Add remote origin (remove old if exists)
echo [5/5] Configuring remote origin...
git remote remove origin >nul 2>&1
git remote add origin https://github.com/Siddhant8055/LastTask.git

:: Push to GitHub
echo.
echo Pushing code to https://github.com/Siddhant8055/LastTask.git...
git push -u origin main

echo.
echo ===================================================
echo Git process complete!
echo ===================================================
pause
