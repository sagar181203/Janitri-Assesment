@echo off
echo ========================================
echo Login Page Automation Framework
echo ========================================
echo.

:menu
echo Select an option:
echo 1. Run all tests
echo 2. Run basic tests only
echo 3. Run enhanced tests only
echo 4. Clean and install dependencies
echo 5. Exit
echo.
set /p choice="Enter your choice (1-5): "

if "%choice%"=="1" goto runall
if "%choice%"=="2" goto runbasic
if "%choice%"=="3" goto runenhanced
if "%choice%"=="4" goto cleaninstall
if "%choice%"=="5" goto exit
echo Invalid choice. Please try again.
echo.
goto menu

:runall
echo.
echo Running all tests...
mvn test -DsuiteXmlFile=testng.xml
goto end

:runbasic
echo.
echo Running basic tests only...
mvn test -Dtest=LoginPageTest
goto end

:runenhanced
echo.
echo Running enhanced tests only...
mvn test -Dtest=EnhancedLoginPageTest
goto end

:cleaninstall
echo.
echo Cleaning and installing dependencies...
mvn clean install
goto end

:end
echo.
echo Test execution completed.
pause
goto menu

:exit
echo.
echo Goodbye!
pause
