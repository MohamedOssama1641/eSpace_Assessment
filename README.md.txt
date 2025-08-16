# OrangeHRM Test Automation

## Tools Used
- Java
- Selenium WebDriver
- TestNG
- REST Assured
- Maven

## Setup Instructions

1. Install Java +15
2. Install Maven
3. If the test fails to run, check your installed Chrome version. 
   Download the matching ChromeDriver version and place it in the resources/ folder.
4. Run: `mvn clean install`

## How to Run Tests

run `MainTest.java` from your IDE.

## Test Cases
- Login , search Admin user and Delete Admin (Con not delete admin so checking error message)
- Add candidate via API

## Configuration
- URL: https://opensource-demo.orangehrmlive.com
- Username: Admin
- Password: admin123