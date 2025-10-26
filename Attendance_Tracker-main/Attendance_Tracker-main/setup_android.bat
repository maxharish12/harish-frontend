@echo off
echo Setting up Attendance Tracker Android App...
echo.

echo Checking Android Studio installation...
where android-studio >nul 2>nul
if %errorlevel% neq 0 (
    echo Android Studio not found in PATH.
    echo Please install Android Studio from: https://developer.android.com/studio
    echo.
    pause
    exit /b 1
)

echo.
echo Project setup complete!
echo.
echo To run the app:
echo 1. Open Android Studio
echo 2. Open this project folder
echo 3. Wait for Gradle sync to complete
echo 4. Connect an Android device or start an emulator
echo 5. Click the Run button (green play icon)
echo.
echo Demo login tips:
echo - Use email with "student" for student dashboard
echo - Use email with "teacher" for teacher dashboard
echo - Any password will work for demo
echo.
echo Features:
echo - Beautiful gradient backgrounds
echo - Modern Material Design UI
echo - Student and Teacher dashboards
echo - Interactive student lists
echo - Class management for teachers
echo - Responsive design for all screen sizes
echo.
pause
