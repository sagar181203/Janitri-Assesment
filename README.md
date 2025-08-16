# Login Page Automation Framework

This project implements a complete login page automation framework using Java, Selenium WebDriver, and the Page Object Model (POM) design pattern for the Janitri Dashboard.

## Project Overview

The framework is designed to automate the login page UI testing of the Janitri Dashboard located at `https://dev-dash.janitri.in/`.

## Technology Stack

- **Java 11**
- **Selenium WebDriver 4.15.0**
- **TestNG 7.8.0**
- **Maven 3.x**
- **WebDriverManager 5.6.2**
- **Chrome WebDriver**

## Project Structure

```
Login-Automation/
├── src/
│   ├── main/java/com/janitri/automation/
│   │   ├── BaseTest.java          # Base test class for browser setup/teardown
│   │   └── LoginPage.java         # Page Object Model for login page
│   └── test/java/com/janitri/automation/
│       └── LoginPageTest.java     # Test scenarios implementation
├── pom.xml                        # Maven dependencies and configuration
├── testng.xml                     # TestNG suite configuration
└── README.md                      # Project documentation
```

## Features Implemented

### Page Object Model (LoginPage.java)
- **Locators**: User ID input, Password input, Login button, Password visibility toggle
- **Methods**: All required test methods as specified in the assignment

### Test Scenarios
1. **Page Elements Validation**: Verify presence of all required UI elements
2. **Login Button State**: Test login button disabled when fields are empty
3. **Password Masking**: Validate password visibility toggle functionality
4. **Error Handling**: Test invalid login error message display
5. **Complete Flow**: End-to-end login flow testing
6. **UI Behavior**: Test different input combinations and their effects

### BaseTest Class
- Automatic Chrome WebDriver setup using WebDriverManager
- Browser configuration and optimization
- Automatic test setup and teardown
- Implicit and explicit wait configurations

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser installed
- Internet connection for downloading dependencies

## Setup Instructions

### 1. Clone/Download the Project
```bash
git clone <repository-url>
cd Login-Automation
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Run Tests

#### Option 1: Run all tests using Maven
```bash
mvn test
```

#### Option 2: Run specific test class
```bash
mvn test -Dtest=LoginPageTest
```

#### Option 3: Run specific test method
```bash
mvn test -Dtest=LoginPageTest#testPageElementsPresence
```

#### Option 4: Run using TestNG XML
```bash
mvn test -DsuiteXmlFile=testng.xml
```

## Test Execution

The framework will:
1. Automatically download and configure Chrome WebDriver
2. Open Chrome browser with optimized settings
3. Navigate to `https://dev-dash.janitri.in/`
4. Execute all test scenarios
5. Generate detailed console output for each test
6. Automatically close browser after each test

## Test Output

Each test provides detailed console output including:
- Test step descriptions
- Element validation results
- UI behavior analysis
- Success/warning messages
- Error details when applicable

## Customization

### Adding New Test Scenarios
1. Add new methods to `LoginPage.java`
2. Create corresponding test methods in `LoginPageTest.java`
3. Update `testng.xml` if needed

### Modifying Locators
Update the locator variables in `LoginPage.java` to match the actual application's HTML structure.

### Browser Configuration
Modify `BaseTest.java` to change browser options, timeouts, or add support for other browsers.

## Troubleshooting

### Common Issues

1. **Chrome Driver Issues**
   - Ensure Chrome browser is installed
   - WebDriverManager will automatically handle driver compatibility

2. **Element Not Found**
   - Check if the application URL is accessible
   - Verify locators match the actual page structure
   - Increase wait timeouts if needed

3. **Test Failures**
   - Review console output for detailed error messages
   - Check network connectivity to the test application
   - Verify the application is accessible from your environment

### Debug Mode
To run tests with more detailed logging:
```bash
mvn test -Dselenium.log.level=DEBUG
```

## Assignment Requirements Met

✅ **Java and Selenium WebDriver**: Implemented with latest versions  
✅ **Maven Dependency Management**: All dependencies properly configured  
✅ **TestNG Test Runner**: Configured and implemented  
✅ **Page Object Model**: Complete POM structure implemented  
✅ **BaseTest Class**: Browser setup/teardown automation  
✅ **Required Test Methods**: All specified methods implemented  
✅ **Test Scenarios**: All required scenarios covered  
✅ **No Advanced Frameworks**: Pure Java + Selenium + POM + TestNG  

## Support

For any issues or questions:
1. Check the console output for detailed error messages
2. Verify all prerequisites are met
3. Ensure the test application is accessible
4. Review the locators in `LoginPage.java` for accuracy

## License

This project is created for QA Internship Assignment purposes.
