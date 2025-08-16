#!/bin/bash

echo "========================================"
echo "Login Page Automation Framework"
echo "========================================"
echo

show_menu() {
    echo "Select an option:"
    echo "1. Run all tests"
    echo "2. Run basic tests only"
    echo "3. Run enhanced tests only"
    echo "4. Clean and install dependencies"
    echo "5. Exit"
    echo
}

run_all_tests() {
    echo
    echo "Running all tests..."
    mvn test -DsuiteXmlFile=testng.xml
}

run_basic_tests() {
    echo
    echo "Running basic tests only..."
    mvn test -Dtest=LoginPageTest
}

run_enhanced_tests() {
    echo
    echo "Running enhanced tests only..."
    mvn test -Dtest=EnhancedLoginPageTest
}

clean_install() {
    echo
    echo "Cleaning and installing dependencies..."
    mvn clean install
}

while true; do
    show_menu
    read -p "Enter your choice (1-5): " choice
    
    case $choice in
        1)
            run_all_tests
            ;;
        2)
            run_basic_tests
            ;;
        3)
            run_enhanced_tests
            ;;
        4)
            clean_install
            ;;
        5)
            echo
            echo "Goodbye!"
            exit 0
            ;;
        *)
            echo "Invalid choice. Please try again."
            echo
            ;;
    esac
    
    echo
    echo "Test execution completed."
    read -p "Press Enter to continue..."
    echo
done
