# Selenium Java Data-Driven Framework

A scalable, customizable Selenium + TestNG automation starter with opinionated data-driven capabilities, environment-aware configuration, and CI/CD boilerplate.

## Tech Stack
- Java 17, Maven
- Selenium WebDriver 4, TestNG 7
- WebDriverManager for binary management
- Jackson YAML + Commons CSV for data sources

## Project Layout
```
config/                  # Framework & data configs
src/main/java/com/example/framework
  base/                  # Base test scaffolding
  config/                # Property + YAML loaders
  drivers/               # DriverFactory (thread-safe)
  pages/                 # Page Objects
  utils/                 # Shared utilities (data providers)
src/test/java/com/example/tests
  login/                 # Sample login TestNG tests
src/test/resources/testdata
.github/workflows        # GitHub Actions pipeline
Jenkinsfile              # Jenkins pipeline
```

## Getting Started
1. **Install prerequisites**: JDK 17+, Maven 3.9+, Chrome/Firefox/Edge browsers.
2. **Configure framework**: adjust `config/framework.properties` for base URL, browser, timeouts, headless mode.
3. **Configure data sources**: edit `config/data-config.yaml` and new CSV/REST sources.
4. **Run tests**:
   ```bash
   mvn clean test
   ```
5. **Override data source at runtime** via TestNG parameter:
   ```bash
   mvn clean test -Dtestng.dtd.http=true -DsuiteXmlFile=testng.xml -DdataSource=usersCsv
   ```

## Data-Driven Strategy
- Centralized YAML describing available data providers.
- CSV provider implemented via `DataProviderUtils.csvUsers`; easily extend to REST/DB by adding new handlers.
- Sample dataset lives in `src/test/resources/testdata/users.csv` with `success` flags for positive/negative case handling.

## CI/CD
- **GitHub Actions**: `.github/workflows/maven.yml` runs Maven tests on push/PR, caches dependencies, uploads screenshots on failure.
- **Jenkins**: `Jenkinsfile` stages for checkout, build/test, HTML reporting, and screenshot archiving.

## Extending
- Add new page objects under `com.example.framework.pages`.
- Create additional TestNG classes referencing the same data providers.
- Plug in S3/DB/API data sources by branching inside `DataProviderUtils` (strategy interface recommended for complex needs).
- For grid/cloud runs, enhance `DriverFactory` to create RemoteWebDriver instances based on new config keys.

## Reporting & Artifacts
- TestNG + Surefire HTML output under `target/surefire-reports`.
- Failure screenshots stored in `target/screenshots` and uploaded in CI jobs.

Happy testing!
