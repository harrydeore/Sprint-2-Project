# Sprint 2 MonteCarlo - Selenium Test Automation

Automated test suite for the MonteCarlo e-commerce app using **Java**, **Maven**, **Selenium WebDriver**, **TestNG**, and **Page Object Model (POM)**.

## Features
- Login (valid/invalid)
- User signup
- Product search
- Hover menu navigation
- Add to cart
- Homepage title verification
- Scroll to footer

## Structure
```
src/
  main/java/genericLib/   # Utilities
  main/java/pom/          # Page Objects
  test/java/scripts/      # TestNG test cases
  test/resources/         # Properties (local only)
pom.xml
testng.xml
```

## Setup
1. Install Java 11+ and Maven.
2. Clone this repo.
3. Copy `src/test/resources/data.properties.template` → `data.properties` and add your test values.

Example:
```
url=http://your-test-url
username=your-username
password=your-password
```

4. Run tests:
```bash
mvn clean test
```

## Notes
- `data.properties` is ignored in Git for security.
- TestNG reports generate in `test-output/` locally.
