# **Automation Exercises – Selenium Automation Framework**

A hybrid test automation framework for [automationexercise.com](https://www.automationexercise.com/) that combines **UI tests (Selenium)**, **API tests (REST Assured)**, and **UI + API integration tests**.

It is built with the Page Object Model, runtime-generated test data, and Allure reporting, and runs automatically on GitHub Actions.

---

## Hybrid Approach

UI tests that need an account create it through the API (fast and stable) and delete it afterwards, instead of clicking through the signup form each time.

    API: create account  ->  UI: scenario under test  ->  API: delete account

One integration test registers a user through the UI and then verifies, through the API, that the server stored the submitted data.

---

## Known Limitations

- The API returns HTTP 200 even for errors, so the real status is read from the `responseCode` field in the body.
- Ads on the site can intercept clicks. Ad requests are blocked for Chrome and Edge, but not for Firefox.
- The "order placed" message disappears quickly, so the checkout test verifies the confirmation page instead.
- Contact-form submissions and product reviews cannot be cleaned up, since there is no API for them.
- Test Case 24 (invoice download) is not automated.
- The pipeline is CI only. The project tests an external site, so there is nothing to deploy.

---

## **Technologies & Tools**

| Category | Technology | Used for |
|---|---|---|
| Language | **Java 21** | Framework and test code |
| Build | **Maven** | Dependency management and test execution |
| Test runner | **TestNG 7.12** | Test structure, annotations, setup and cleanup |
| UI automation | **Selenium WebDriver 4.55** | Browser automation (Chrome, Edge, Firefox) |
| API automation | **REST Assured 6.3** | Sending API requests and validating responses |
| Design pattern | **Page Object Model** | Keeping locators and page actions out of the tests |
| Test data | **Datafaker** | Generating random users, contact details, and payment data |
| Logging | **Log4j2** | Console and file logs |
| Reporting | **Allure Report** | Test reports with failure screenshots |
| CI | **GitHub Actions** | Running the suite headless on every push |
| Version control | **Git and GitHub** | Source control |

---

## **Prerequisites**

| Tool | Version | Check |
|---|---|---|
| JDK | 21 | `java -version` |
| Maven | 3.9 or later | `mvn -version` |
| Browser | Chrome (default), Edge, or Firefox | |
| Git | Any recent version | `git --version` |

- An internet connection is required: the tests run against the live site, https://www.automationexercise.com/.
- No manual driver setup is needed. The browser driver is downloaded automatically.
- No separate Allure installation is needed. The Maven plugin downloads what it requires the first time you run `mvn allure:serve`.
- Make sure `JAVA_HOME` points to JDK 21, because Maven uses it to compile and run the tests.

---

## **Getting Started**

### 1. Clone the Repository

```bash
git clone https://github.com/AmrAbdalla74/AutomationExercise-Hybrid-Framework.git
cd AutomationExercise-Hybrid-Framework
mvn clean test -Dheadless=true
```

### 2. Open the Project

1. Open IntelliJ IDEA.
2. Select **Open** and choose the cloned project folder.
3. Wait for Maven to import the project and download the dependencies.
4. Make sure the project SDK is **JDK 21** (`File > Project Structure > Project`).

### 3. Review the Configuration

Settings live in `src/test/resources/config.properties`. The defaults work out of the box, so you only need to edit this file if you want to change something:

| Property | Purpose |
|---|---|
| `base.url` | Site under test |
| `browser` | `chrome`, `edge`, or `firefox` |
| `timeout` | Explicit wait timeout in seconds |

The browser and headless mode can also be set from the command line, which takes priority over the file:

```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dheadless=true
```

### 4. Run the Tests

**From IntelliJ:**

Open a test class under `src/test/java` and click the green arrow next to the class name, then select **Run**.

Good classes to start with:

- `LoginTest` (UI)
- `PlaceOrderTest` (UI, full checkout flow)
- `ProductsApiTest` (API, no browser needed)
- `UiApiIntegrationTest` (UI + API)

**From the command line:**

```bash
mvn clean test                          # full suite
mvn clean test -Dtest=LoginTest         # a single class
```

### 5. View the Report

```bash
mvn allure:serve
```

---

## **Framework Features**

- Selenium WebDriver with the **Page Object Model**, shared `BasePage`, and reusable page components.
- REST Assured API layer: endpoint classes, route constants, and a user POJO.
- **Hybrid tests**: accounts are created and deleted through the API, and one integration test verifies UI data through the API.
- Explicit waits only (no `Thread.sleep`), centralized in a `WaitUtils` class.
- Runtime-generated test data (Datafaker), so tests do not depend on existing accounts.
- Browser selection from configuration or the command line (Chrome by default, Edge and Firefox supported), plus headless mode.
- Ad-request blocking for Chrome and Edge to keep UI tests stable.
- Log4j2 logging to console and file.
- Allure reports with a screenshot attached to every failed UI test.
- GitHub Actions workflow that runs the suite headless on every push and uploads the Allure report.

---

## **Project Structure**

```text
AutomationExercise-Hybrid-Framework/
│
├── .github/
│   └── workflows/
│       └── tests.yml
│
├── src/
│   ├── main/
│   │   └── java/com/automationexercise/
│   │       ├── config/
│   │       │   └── ConfigReader.java
│   │       │
│   │       ├── api/
│   │       │   ├── Routes.java
│   │       │   ├── base/
│   │       │   │   └── BaseApi.java
│   │       │   ├── endpoints/
│   │       │   │   ├── BrandsEndpoints.java
│   │       │   │   ├── ProductsEndpoints.java
│   │       │   │   └── UserEndpoints.java
│   │       │   ├── pojo/
│   │       │   │   └── User.java
│   │       │   └── DataFactory/
│   │       │       └── UserDataFactory.java
│   │       │
│   │       └── ui/
│   │           ├── driver/
│   │           │   └── DriverFactory.java
│   │           ├── waits/
│   │           │   └── WaitUtils.java
│   │           ├── dataFactoryUI/
│   │           │   ├── ContactData.java
│   │           │   ├── ContactDataFactory.java
│   │           │   ├── PaymentData.java
│   │           │   └── PaymentDataFactory.java
│   │           └── pages/
│   │               ├── components/
│   │               │   ├── BrandsSidebarComponent.java
│   │               │   ├── RecommendedItemsComponent.java
│   │               │   └── SubscriptionComponent.java
│   │               ├── BasePage.java
│   │               ├── BrandProductsPage.java
│   │               ├── CartPage.java
│   │               ├── CategoryProductsPage.java
│   │               ├── CheckoutPage.java
│   │               ├── ContactUsPage.java
│   │               ├── HomePage.java
│   │               ├── LoginPage.java
│   │               ├── OrderPlacedPage.java
│   │               ├── PaymentPage.java
│   │               ├── ProductDetailsPage.java
│   │               ├── ProductsPage.java
│   │               ├── SignupPage.java
│   │               └── TestCasesPage.java
│   │
│   └── test/
│       ├── java/com/automationexercise/
│       │   ├── api/
│       │   │   ├── BrandsApiTest.java
│       │   │   ├── ProductsApiTest.java
│       │   │   ├── UserAccountApiTest.java
│       │   │   └── UserApiTest.java
│       │   │
│       │   ├── integration/
│       │   │   └── UiApiIntegrationTest.java
│       │   │
│       │   └── ui/
│       │       ├── base/
│       │       │   └── BaseTest.java
│       │       └── tests/
│       │           ├── AddProductsToCartTest.java
│       │           ├── BrandProductsTest.java
│       │           ├── CartSubscriptionTest.java
│       │           ├── CartTest.java
│       │           ├── CategoryProductsTest.java
│       │           ├── ContactUsTest.java
│       │           ├── LoginTest.java
│       │           ├── PlaceOrderTest.java
│       │           ├── ProductQuantityTest.java
│       │           ├── ProductsTest.java
│       │           ├── RecommendedItemsTest.java
│       │           ├── SearchProductTest.java
│       │           ├── SignupTest.java
│       │           ├── SubscriptionTest.java
│       │           └── TestCasesTest.java
│       │
│       └── resources/
│           ├── allure.properties
│           ├── config.properties
│           └── log4j2.xml
│
├── .gitignore
├── pom.xml
└── README.md
```

---

## **Package Responsibilities**

| Package | Description |
|---|---|
| `config` | Reads `config.properties` (base URL, browser, timeout) |
| `api` | API constants and the `User` model |
| `api/base` | Shared REST Assured request settings |
| `api/endpoints` | Request builders for the products, brands, and user endpoints |
| `api/DataFactory` | Random user generation for API and UI tests |
| `ui/driver` | WebDriver creation, browser selection, headless mode, and ad blocking |
| `ui/waits` | Explicit wait helpers |
| `ui/pages` | Page Object Model implementation |
| `ui/pages/components` | Reusable page sections shared across pages (subscription, brands sidebar, recommended items) |
| `ui/dataFactoryUI` | Test data for the contact form and payment |
| `test/api` | API test classes |
| `test/ui/base` | `BaseTest`: browser setup, teardown, and failure screenshots |
| `test/ui/tests` | UI test classes |
| `test/integration` | Tests that combine UI actions with API verification |
| `test/resources` | `config.properties`, `log4j2.xml`, and `allure.properties` |

---

## **Test Scenarios**

- User registration, login, and logout
- Registration with an existing email
- Product browsing, search, categories, and brands
- Product details and reviews
- Shopping cart: add, remove, and quantity
- Checkout and payment
- Contact form and subscription
- Scrolling
- API: products, brands, login verification, and account create, update, get, and delete
- UI + API integration: data entered in the registration form is verified through the API

---

## **CI – GitHub Actions**

The framework uses GitHub Actions to run the test suite automatically.

### Workflow Triggers

The pipeline runs on:

- **Push**: whenever code is pushed to the `main` branch.
- **Pull Request**: whenever a pull request targets `main`.
- **Manual Execution**: using the GitHub Actions `workflow_dispatch` feature (the **Run workflow** button in the Actions tab).

### Pipeline Steps

1. Check out the code.
2. Set up JDK 21 (Temurin) with Maven dependency caching.
3. Print the Java, Maven, and Chrome versions for troubleshooting.
4. Run the full suite in headless mode: `mvn -B clean test -Dheadless=true`.
5. Generate the Allure report (runs even when tests fail).
6. Upload the report as a build artifact named `allure-report`.

A 45-minute timeout prevents the job from hanging if the site stops responding.

### Viewing the Results

Open the **Actions** tab, select a run, and download the `allure-report` artifact from the bottom of the run summary.

---

## **Execution Environment**

| Environment | Operating System | Browser |
|---|---|---|
| CI | Ubuntu Latest | Google Chrome (headless) |
| Local | Windows | Chrome (default), Edge, or Firefox |

---

## **Pipeline Features**

- Automated Maven test execution on every push and pull request to `main`.
- Headless browser execution.
- Java 21 (Temurin) setup with Maven dependency caching.
- Allure report generated after every run, even when tests fail.
- Report uploaded as a build artifact.
- Job timeout to prevent hanging runs.

---

## **Test Reports**

Test execution results are generated using **Allure Report**.

The reports provide a detailed overview of test execution, including test results, execution status, and failure screenshots.

---

### Viewing Test Reports

**Local Execution:**

```bash
mvn allure:serve


```

**GitHub Actions:**

1. Open the repository's **Actions** tab.
2. Select the desired workflow run.
3. Navigate to the **Artifacts** section.
4. Download the `github-pages` artifact.
5. Extract and open the generated report.

The Allure Report is automatically generated and deployed to GitHub Pages after successful test execution.

---

**Live Allure Report:**

[View Allure Report](https://amrabdalla74.github.io/AutomationExercise-Hybrid-Framework/)

---

## **Author**

**Amr Abdallah**

**GitHub:** AmrAbdalla74

**Repository:** # AutomationExercise Hybrid Test Framework
