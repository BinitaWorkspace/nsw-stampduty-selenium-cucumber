# NSW Stamp Duty Selenium Cucumber Automation

This project is a **UI test automation framework** for validating the NSW Stamp Duty Calculator.  
It uses **Java 17**, **Selenium WebDriver**, **Cucumber (BDD)**, **JUnit 5**, and **Allure Reports** for rich reporting with screenshots and video evidence.

---

## 📂 Project Structure

nsw-stampduty-selenium-cucumber/
├── pom.xml
├── README.md
└── src
└── test
├── java
│ └── com
│ └── example
│ └── nsw
│ ├── hooks/
│ │ └── TestHooks.java # Before/After hooks (screenshots, video)
│ ├── pages/
│ │ └── StampDutyPage.java # Page Object classes
│ ├── runner/
│ │ └── RunCucumberTest.java # JUnit 5 suite runner
│ └── steps/
│ └── StampDutySteps.java # Step definitions
└── resources
├── features/
│ └── stampduty.feature # Gherkin feature files

---

## ⚙️ Tech Stack

- **Java 17**
- **Maven**
- **Selenium 4**
- **Cucumber 7**
- **JUnit 5 (JUnit Platform)**
- **WebDriverManager** (auto driver management)
- **Monte Media** (screen recording, `.avi` format)

---

---

## ⚙️ Tech Stack

- **Java 17**
- **Maven**
- **Selenium 4**
- **Cucumber 7**
- **JUnit 5 (JUnit Platform)**
- **WebDriverManager** (auto driver management)
- **Monte Media** (screen recording, `.avi` format)

---

## 🖥️ Prerequisites

- Install **Java 17+**
- Install **Maven 3.8+**
- Ensure the following environment variables are set:
  - `JAVA_HOME` → points to your JDK 17 installation
  - `MAVEN_HOME` → points to your Maven installation
  - Add both `JAVA_HOME/bin` and `MAVEN_HOME/bin` to your system `PATH`
- Verify installation:
  ```bash
  java -version
  mvn -version
  ```

---

## ⚙️ Tech Stack

- **Java 17**
- **Maven**
- **Selenium 4**
- **Cucumber 7**
- **JUnit 5 (JUnit Platform)**
- **WebDriverManager** (auto driver management)
- **Monte Media** (screen recording, `.avi` format)

---

## 🖥️ Prerequisites

- Install **Java 17+**
- Install **Maven 3.8+**
- Ensure the following environment variables are set:
  - `JAVA_HOME` → points to your JDK 17 installation
  - `MAVEN_HOME` → points to your Maven installation
  - Add both `JAVA_HOME/bin` and `MAVEN_HOME/bin` to your system `PATH`

### Windows (PowerShell)

````powershell
setx JAVA_HOME "C:\Program Files\Java\jdk-17"
setx MAVEN_HOME "C:\Program Files\Apache\maven"
setx PATH "$env:JAVA_HOME\bin;$env:MAVEN_HOME\bin;$env:PATH"
``` 
 Verify installation:
  ```bash
  java -version
  mvn -version
- Clone this repository
---
```
```
## macOS / Linux (bash/zsh)
Add the following to your ~/.bashrc or ~/.zshrc:
``` bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
export MAVEN_HOME=/usr/local/apache-maven
export PATH=$JAVA_HOME/bin:$MAVEN_HOME/bin:$PATH
```
Verify Installations:
```bash
java -version
mvn -version
```
## ▶️ Running the Tests

Run all scenarios:

```bash
mvn clean test
````

# For each scenario, evidence is stored under:

target/evidence/<ScenarioName_timestamp>/
├── <ScenarioName>.avi # Video recording
└── <ScenarioName>\_final.png # Final screenshot

```

```

# 📊 Reporting

By default:
• Test results are visible in the console output.
• Maven Surefire generates reports under:

target/surefire-reports/
