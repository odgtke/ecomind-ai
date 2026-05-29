@echo off
cd /d c:\Users\Administrator\Desktop\lsdt\ecomind-ai

git add GITHUB_PUSH_GUIDE.md
git commit -m "Add push guide documentation"

echo.
echo === Current commits ===
git log --oneline

echo.
echo === Ready to push ===
echo Run: git branch -M main
echo Run: git push -u origin main
pause
