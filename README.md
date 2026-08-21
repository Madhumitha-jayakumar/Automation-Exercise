# Automation-Exercise
Automated test suite for AutomationExercise.com covering 26 test cases
Automated test suite for [AutomationExercise.com](https://automationexercise.com) built using Selenium WebDriver and TestNG, covering 26 official functional test cases.

## 🛠 Tech Stack
- **Java**
- **Selenium WebDriver 4**
- **TestNG**
- **Maven**
- **Page Object Model (POM)** design pattern

## 📁 Project Structure
src/test/java/com/autoshop
├── base # BaseClass - WebDriver setup, teardown, config
├── pages # Page classes (HomePage, LoginPage, Dashboard, etc.)
├── tests # Test classes with TestNG annotations
└── utilities # ConfigManager, WaitUtil, ElementUtil

##  Test Coverage
This suite automates 26 functional test cases on AutomationExercise.com, including:
- User registration & login
- Product search & cart operations
- Checkout flow
- Contact Us form submission
- Account management

##  How to Run
1. Clone the repository  git clone https://github.com/Madhumitha-jayakumar/Automation-Exercise.git
2. Import as a Maven project in Eclipse/IntelliJ
3. . Run tests via `testng.xml` or individual test classes

## 📌 Notes
This project is a work in progress and part of my QA/SDET portfolio, alongside manual testing artifacts (Test Plan, RTM, Bug Reports) for the same application.

## 👩‍💻 Author
**Madhumitha Jayakumar**
[LinkedIn](https://linkedin.com/in/madhumitha-jayakumar-32613a244) |
[GitHub](https://github.com/Madhumitha-jayakumar)
