# SauceDemo-QA-Testing

Manual and automated UI tests for [SauceDemo](https://www.saucedemo.com/) in Google Chrome. The tests cover login, product browsing and sorting, cart management, checkout, order confirmation, logout and session handling. They also check how the application behaves with different demo accounts.

## Test coverage

| Scope | Count |
|---|---:|
| Documented test cases | 100 |
| Automated regression tests | 62 |
| Automated smoke tests | 11 |
| Manual-only test cases | 38 |
| Bug reports from manual testing | 24 |

The 11 smoke tests are part of the 62 regression tests.

## Manual testing

| File or folder | Contents |
|---|---|
| [TestCases.xlsx](manual-testing/TestCases.xlsx) | Test cases in Excel with test run and bug reports sheets |
| [TestCases.csv](manual-testing/TestCases.csv) | Test cases for quick review on GitHub |
| [TestCases_TestRail.csv](manual-testing/TestCases_TestRail.csv) | CSV formatted for TestRail import |
| [BugReports.xlsx](manual-testing/BugReports.xlsx) | Defects documented during manual testing |
| [screenshots](manual-testing/screenshots/) | Screenshots and a video named by bug ID |
| [AutomationCoverage.csv](manual-testing/AutomationCoverage.csv) | Test case IDs, suite membership and corresponding Java test methods |

To review a defect, find its ID in the bug reports and look for the same ID in the evidence folder. For example, BUG_002 has [screenshot 1](manual-testing/screenshots/BUG_002-1.png) and [screenshot 2](manual-testing/screenshots/BUG_002-2.png), and BUG_024 has a [video](manual-testing/screenshots/BUG_024.mp4).

To use relative links in Excel, download and extract the repository with the `screenshots` folder next to the workbooks.

## UI automation

The [automation project](automation/) uses Java, Selenium WebDriver, TestNG and Maven. It follows the Page Object Model (POM) with PageFactory. WebDriverManager manages ChromeDriver, and Apache POI reads login and checkout data from [TestData.xlsx](automation/TestData.xlsx).

- [Base](automation/src/test/java/Base/) contains browser setup, teardown and Excel utilities.
- [Pages](automation/src/test/java/Pages/) contains page elements and user actions.
- [Tests](automation/src/test/java/Tests/) contains test scenarios and assertions.

## Running the tests

Install Google Chrome and a JDK compatible with the Java 21 compiler settings in [pom.xml](automation/pom.xml). The project has also been run with JDK 27.

### IntelliJ IDEA

1. Open `automation/pom.xml` as a Maven project and load the dependencies.
2. Set the working directory to `automation/` so the tests can find `TestData.xlsx`.
3. Right-click [smoke.xml](automation/smoke.xml) for a quick check or [testng.xml](automation/testng.xml) for the full regression suite. Select **Run**.

### Maven

From the repository root, run the smoke suite with Maven installed.

```sh
cd automation
mvn test -DsuiteXmlFile=smoke.xml
```

For the full regression suite, run the following command from the same `automation/` directory.

```sh
mvn test
```

Maven Surefire writes the results to `automation/target/surefire-reports/`. Tests check expected behavior, so defects affecting special demo accounts can cause failures. Review the failed step and reproduce the issue manually before filing a bug.
