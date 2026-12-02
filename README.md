# SauceDemo Selenium Automation (Java + TestNG + POM)

A beginner-friendly test automation project that logs in to <https://www.saucedemo.com/> with Chrome.

## Tech stack
- Java 17
- Maven (build tool, downloads libraries)
- Selenium WebDriver 4 (controls the browser)
- TestNG (runs tests and checks results)
- Page Object Model (POM) design pattern

## Project structure
```
DevinTest
├── pom.xml                         # Maven config: Java version, Selenium/TestNG dependencies, plugins
├── testng.xml                      # Which test classes TestNG should run
├── mvnw / mvnw.cmd / .mvn/         # Maven Wrapper: run Maven without installing it
└── src/test
    ├── java/com/saucedemo
    │   ├── base/BaseTest.java      # Opens Chrome before each test, closes it after
    │   ├── pages/LoginPage.java    # Page Object for the login page
    │   ├── pages/ProductsPage.java # Page Object for the page shown after login
    │   └── tests/LoginTest.java    # The actual test cases
    └── resources/config.properties # URL, username, password, headless setting
```

## Prerequisites
- JDK 17 installed (`java -version`)
- Google Chrome installed
- Internet access (Selenium Manager downloads the matching ChromeDriver automatically)

## How to run
```bash
# Linux / macOS
./mvnw test

# Windows
mvnw.cmd test

# Run without opening a browser window
./mvnw test -Dheadless=true
```
If Maven is installed you can use `mvn test` instead of `./mvnw test`.

Results are printed in the console. An HTML report is created at `target/surefire-reports/index.html`.

## Tests
| Test | What it checks |
|------|----------------|
| `validLoginTest` | `standard_user` / `secret_sauce` logs in and the "Products" page opens |
| `invalidLoginTest` | A wrong password shows the error message |

## Notes
- A console warning like `Unable to find CDP implementation matching ...` is harmless. It only matters if you use Chrome DevTools features, which this project does not.
