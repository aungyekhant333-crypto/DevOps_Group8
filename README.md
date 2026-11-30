**DevOps Group 8 – Population Reporting System**

**Build Status**

[![Build](https://github.com/aungyekhant333-crypto/DevOps_Group8/actions/workflows/main.yml/badge.svg)](https://github.com/aungyekhant333-crypto/DevOps_Group8/actions/workflows/main.yml)

**Master Branch**

[![Master build](https://img.shields.io/github/actions/workflow/status/aungyekhant333-crypto/DevOps_Group8/main.yml?branch=master&label=master%20build&logo=github&style=flat-square&cacheSeconds=60)](https://github.com/aungyekhant333-crypto/DevOps_Group8/actions/workflows/main.yml?query=branch%3Amaster)
[![Releases](https://img.shields.io/github/release/aungyekhant333-crypto/DevOps_Group8/all.svg?style=flat-square)](https://github.com/aungyekhant333-crypto/DevOps_Group8/releases)

**Develop branch:**

[![Develop build](https://img.shields.io/github/actions/workflow/status/aungyekhant333-crypto/DevOps_Group8/main.yml?branch=develop&label=develop%20build&logo=github&style=flat-square&cacheSeconds=60)](https://github.com/aungyekhant333-crypto/DevOps_Group8/actions/workflows/main.yml?query=branch%3Adevelop)

[![License](https://img.shields.io/github/license/aungyekhant333-crypto/DevOps_Group8.svg?style=flat-square)](https://github.com/aungyekhant333-crypto/DevOps_Group8/blob/master/LICENSE)
[![Instruction Coverage](.github/badges/jacoco.svg)](https://github.com/aungyekhant333-crypto/DevOps_Group8/actions/workflows/main.yml)
[![Branch Coverage](.github/badges/branches.svg)](https://github.com/aungyekhant333-crypto/DevOps_Group8/actions/workflows/main.yml)


**Module:** SET09803 DevOps
**Project:** Population Reporting System
**Language:** Java

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Project Objectives](#2-project-objectives)
3. [Main Features](#3-main-features)
4. [Technology Stack](#4-technology-stack)
5. [Prerequisites](#5-prerequisites)
6. [Getting the Project](#6-getting-the-project)
7. [Database Setup](#7-database-setup)
8. [Building the Application with Maven](#8-building-the-application-with-maven)
9. [Running the Application](#9-running-the-application)
10. [Running the Application with Docker](#10-running-the-application-with-docker)
11. [Application Reports](#11-application-reports)
12. [Automated Testing and Code Coverage](#12-automated-testing-and-code-coverage)
13. [Continuous Integration with GitHub Actions](#13-continuous-integration-with-github-actions)
14. [Docker Architecture and Containerisation](#14-docker-architecture-and-containerisation)
15. [Version Control and Branching Strategy](#15-version-control-and-branching-strategy)
16. [Team Contributions and Responsibilities](#16-team-contributions-and-responsibilities)
17. [Project Management and Scrum Practices](#17-project-management-and-scrum-practices)
18. [Project Structure and Source Code Organisation](#18-project-structure-and-source-code-organisation)
19. [Error Handling and Input Validation](#19-error-handling-and-input-validation)
20. [Known Limitations and Future Improvements](#20-known-limitations-and-future-improvements)
21. [Conclusion](#21-conclusion)

## 1. Project Overview

The **Population Reporting System** is a Java-based application developed by DevOps Group 8 for the **SET09803 DevOps** module. It connects to the supplied `world` relational database to retrieve, calculate and present population information about countries, cities, capital cities, geographical areas and languages.

The application provides **32 reports** covering different geographical levels, including the world, continents, regions, countries, districts and cities. Users can access these reports through an interactive menu or execute all 32 reports automatically using batch mode.

The project was developed collaboratively using Git and GitHub, with Apache Maven for build management, JUnit for automated testing, Docker for containerisation and GitHub Actions for continuous integration.

The system aims to demonstrate both the development of a functional reporting application and the application of DevOps practices throughout the software development process.

## 2. Project Objectives

The main objectives of the project are to:

- **Develop a functional reporting application:** Implement the population reporting requirements using Java and the supplied `world` database.
- **Provide 32 population reports:** Cover countries, cities, capital cities, population statistics, population distributions and language statistics.
- **Support geographical filtering:** Allow reports to retrieve information at the appropriate geographical levels, including continents, regions, countries, districts and cities.
- **Implement population rankings:** Display population-based results in descending order and support user-defined top-N reports where required.
- **Calculate population statistics:** Present total, urban and non-urban population figures, together with their corresponding percentages.
- **Provide multiple execution modes:** Allow users to navigate reports through an interactive menu or execute all reports using batch mode.
- **Apply software testing:** Use automated tests to verify application behaviour, report functionality, input validation and database integration.
- **Practise collaborative development:** Use Git and GitHub for version control, branching, code reviews and team collaboration.
- **Establish a CI workflow:** Use Maven and GitHub Actions to automate building and testing.
- **Apply containerisation:** Use Docker and Docker Compose to support consistent application and database environments.

## 3. Main Features

The Population Reporting System provides 32 reports organised into the following categories:

### 3.1 Country Reports
- List all countries worldwide.
- List countries within a selected continent or region.
- Display the top N most populated countries worldwide, within a continent or within a region.

### 3.2 City Reports
- List all cities worldwide, within a continent, within a region, within a country or within a district.
- Display the top N most populated cities worldwide, within a continent, within a region, within a country or within a district.

### 3.3 Capital City Reports
- List all capital cities worldwide, within a continent or within a region.
- Display the top N most populated capital cities worldwide, within a continent or within a region.

### 3.4 Population Statistics
- Display the total population of the world, a selected continent, region, country, district or city.
- Present population breakdowns by continent, region and country.
- Show total, urban and non-urban population figures and their percentages.

### 3.5 Language Statistics
- Estimate the number of speakers of Chinese, English, Hindi, Spanish and Arabic.
- Display estimated speaker populations and their percentages of the world's population.

### 3.6 Application Execution Modes

**Interactive Mode**
- Navigate the reporting system through a menu-driven interface.
- Select report categories and individual reports.
- Enter geographical filters and top-N values when requested.

**Batch Mode**
- Run all 32 reports automatically using the `--batch` command-line argument.
- Use predefined geographical selections and a default top-N value.
- Display the results sequentially without requiring interactive menu selections.

### 3.7 Report Output
- Display report results in structured tabular formats.
- Present population rankings in descending order.
- Handle invalid user input and report execution errors.

## 4. Technology Stack

The project uses the following technologies and tools:

| Technology | Purpose |
|---|---|
| **Java 25** | Main programming language used to develop the reporting application. |
| **Apache Maven** | Manages project dependencies, compilation, testing and packaging. |
| **MariaDB** | Relational database management system used to store and retrieve the `world` dataset. |
| **MariaDB JDBC Driver** | Enables communication between the Java application and the MariaDB database. |
| **JUnit 5** | Framework used to develop and execute automated unit and integration tests. |
| **JaCoCo** | Measures test coverage and generates code coverage reports. |
| **Maven Surefire** | Executes the project's automated tests during the Maven test lifecycle. |
| **Git** | Tracks source-code changes and supports branching and merging. |
| **GitHub** | Hosts the project repository and supports team collaboration and code reviews. |
| **GitHub Actions** | Automates the project's build and testing workflow. |
| **Docker** | Packages the application into a container. |
| **Docker Compose** | Defines and manages the application and database container services. |

### Development Environment

The project is configured to target **Java 25**. Maven manages the build process, while GitHub Actions provides automated build and test execution.

Docker Compose is used to coordinate the application and database services, providing a consistent environment for running the system.

## 5. Prerequisites

Before building and running the Population Reporting System, ensure that the following software is installed:

| Requirement | Version / Details | Purpose |
|---|---|---|
| **Java Development Kit (JDK)** | Java 25 | Compiles and runs the application. |
| **Apache Maven** | Compatible with the project configuration | Builds, tests and packages the application. |
| **Git** | Recent version | Clones the repository and manages source-code changes. |
| **Docker Desktop / Docker Engine** | With Docker Compose support | Runs the application and MariaDB database containers. |

### Optional Development Tools

- **IntelliJ IDEA:** Recommended IDE for editing, building and testing the Java application.
- **Visual Studio Code or Eclipse:** Alternative code editors or development environments.
- **MariaDB client:** Useful for connecting to the database and inspecting its tables manually.

### Verify Your Installation

Open a terminal and run the following commands:

```bash
java -version
mvn -version
git --version
docker --version
docker compose version
```

Ensure that Java reports version 25 and that Docker is running before proceeding with the container-based setup.

**Note:** IntelliJ IDEA includes its own Maven installation, which can be used if Maven is not installed separately. The commands in this README assume Maven is available through your terminal or IDE.

## 6. Getting the Project

Follow the steps below to obtain the project source code from GitHub.

### Step 1: Clone the Repository

Open PowerShell or a terminal and run:

```bash
git clone https://github.com/aungyekhant333-crypto/DevOps_Group8.git
```

This downloads the project repository to your local machine.

### Step 2: Navigate to the Project Directory

```bash
cd DevOps_Group8
```

### Step 3: Check the Repository Contents

Display the files and directories:

```bash
dir
```

The project repository should contain the following main components:

| File / Directory | Description |
|---|---|
| `src/main/java/` | Java application source code. |
| `src/test/java/` | Automated unit and integration tests. |
| `docker/` | Database initialisation files. |
| `.github/workflows/` | GitHub Actions workflow configuration. |
| `Dockerfile` | Application container configuration. |
| `docker-compose.yml` | Docker Compose service configuration. |
| `pom.xml` | Maven project configuration. |
| `README.md` | Project documentation. |
| `LICENSE` | Project licence. |

### Step 4: Open the Project

Open the `DevOps_Group8` directory in IntelliJ IDEA or another Java-compatible IDE.

Allow Maven to load the project dependencies and recognise the source and test directories.

### Step 5: Check the Current Git Branch

To check which branch is currently checked out, run:

```bash
git branch
```

To retrieve the latest remote branch information, run:

```bash
git fetch origin
```

You are now ready to configure the database and build the application.

## 7. Database Setup

The Population Reporting System uses **MariaDB 11.7** and the supplied `world` database to retrieve population information. The repository includes an SQL initialisation file that creates and populates the database when the database volume is first initialised.

### 7.1 Database Configuration

The database is configured through Docker Compose with the following settings:

| Setting | Value |
|---|---|
| Database management system | MariaDB 11.7 |
| Database name | `world` |
| Database username | `root` |
| Database password | `DB_PASSWORD` environment variable |
| Database service | `database` |
| Database container | `devops-group8-db` |
| Container port | `3306` |
| Host port | `3307` |
| Initialisation file | `docker/mysql/init/world.sql` |
| Docker JDBC URL | `jdbc:mariadb://database:3306/world` |
| Local JDBC URL | `jdbc:mariadb://localhost:3307/world` |

### 7.2 Configure the Database Password

The database requires the `DB_PASSWORD` environment variable.

In Windows PowerShell, set the variable before starting Docker Compose:

```powershell
$env:DB_PASSWORD = "your_database_password"
```

Replace `your_database_password` with your chosen MariaDB root password.

**Important:** Do not commit database passwords or other credentials to the GitHub repository.

### 7.3 Start the Database Using Docker Compose

From the project root directory, run:

```powershell
docker compose up -d --wait database
```

Docker Compose starts the MariaDB database service. The `world.sql` file is mounted into the MariaDB initialisation directory and is imported when the database data volume is first created.

### 7.4 Verify the Database Container

Check the container status:

```powershell
docker compose ps
```

The database service should report a healthy status before the application is started.

To inspect the database logs, run:

```powershell
docker compose logs database
```

### 7.5 Database Connection

The application uses environment variables to configure its database connection.

**When running inside Docker Compose:**

```text
DB_URL=jdbc:mariadb://database:3306/world
DB_USER=root
DB_PASSWORD=your_database_password
```

**When running directly on the host machine:**

```text
DB_URL=jdbc:mariadb://localhost:3307/world
DB_USER=root
DB_PASSWORD=your_database_password
```

The application defaults to the local JDBC URL and the `root` username if `DB_URL` and `DB_USER` are not provided. However, `DB_PASSWORD` must always be configured.

### 7.6 Database Initialisation

The database initialisation script is located at:

```text
docker/mysql/init/world.sql
```

Docker Compose mounts this file into:

```text
/docker-entrypoint-initdb.d/world.sql
```

MariaDB executes the initialisation script when it creates a new database data directory.

**Note:** If the database volume has already been initialised, restarting the container will not automatically import the SQL file again. The existing database data is retained in the `world-db-data` Docker volume.

## 8. Building the Application with Maven

Apache Maven is used to compile the Java source code, execute automated tests and package the application into an executable JAR file.

### 8.1 Configure the Database

Before running the full build, ensure that the database container is running and healthy.

If you have not already configured the database password in your PowerShell session, run:

```powershell
$env:DB_PASSWORD = "your_database_password"
```

Start the database if it is not already running:

```powershell
docker compose up -d --wait database
```

### 8.2 Clean and Build the Project

From the project root directory, execute:

```powershell
mvn clean package
```

This command performs the following tasks:

- **Clean:** Removes previously generated build files from the `target` directory.
- **Compile:** Compiles the project's Java source code.
- **Test:** Executes the automated unit and integration tests.
- **Package:** Creates the executable JAR file, including its dependencies, if the build succeeds.

### 8.3 Run the Tests Separately

To execute the automated tests without packaging the application, run:

```powershell
mvn test
```

The project uses JUnit 5 for automated testing and Maven Surefire to execute the test suite.

The integration tests require a working database connection and the `DB_PASSWORD` environment variable.

### 8.4 Generate the Code Coverage Report

The project uses JaCoCo to measure automated test coverage.

Run:

```powershell
mvn clean verify
```

After the build completes, the JaCoCo HTML report is generated at:

```text
target/site/jacoco/index.html
```

Open this file in a web browser to inspect instruction coverage, branch coverage, classes and methods.

### 8.5 Locate the Executable JAR

The Maven Assembly Plugin packages the application and its dependencies into an executable JAR file.

With the current project version, the generated file is:

```text
target/DevOps_Group8-1.0-SNAPSHOT-jar-with-dependencies.jar
```

The JAR manifest specifies `com.napier.sem.App` as the application's main class.

The packaged application can be executed using:

```powershell
java -jar target/DevOps_Group8-1.0-SNAPSHOT-jar-with-dependencies.jar
```

To execute all reports in batch mode:

```powershell
java -jar target/DevOps_Group8-1.0-SNAPSHOT-jar-with-dependencies.jar --batch
```

**Note:** The JAR filename changes when the project version in `pom.xml` changes. Docker uses its own packaged application configuration.

## 9. Running the Application

The Population Reporting System supports two execution modes: **Interactive Mode** and **Batch Mode**.

Before running the application directly on your machine, ensure that the MariaDB database is running and the required environment variables are configured.

### 9.1 Configure the Database Connection

In Windows PowerShell, configure the database connection:

```powershell
$env:DB_URL = "jdbc:mariadb://localhost:3307/world"
$env:DB_USER = "root"
$env:DB_PASSWORD = "your_database_password"
```

Replace `your_database_password` with the password configured for MariaDB.

### 9.2 Main Menu

The application provides an interactive console menu with five main report categories:

1. **Countries Reports** – Country population and language reports.
2. **City Reports** – City reports organised by continent, region, country and district.
3. **Capital Reports** – Capital city reports and rankings.
4. **Population Reports** – Population statistics for the world, continents, regions, countries, districts and cities.
5. **Cities Reports** – Top cities ranked by population across different geographical levels.

Enter `0` to exit the application.

Each category provides access to its corresponding reports through a submenu.

### 9.3 Run in Batch Mode

Batch Mode executes all 32 reports automatically without requiring interactive menu selections.

Run the following command:

```powershell
java -jar target/DevOps_Group8-1.0-SNAPSHOT-jar-with-dependencies.jar --batch
```

The application uses predefined geographical selections and a default top-N value to generate the reports sequentially.

The batch execution includes reports for:

- Worldwide results
- Asia
- Southeast Asia
- Myanmar
- Rangoon [Yangon] district
- Rangoon (Yangon) city

The batch process is useful for automated execution and verification of the complete reporting functionality.

### 9.4 Exit the Application

In Interactive Mode, select the exit option from the main menu to close the application.

Batch Mode terminates automatically after processing the reports.

## 10. Running the Application with Docker

The project uses Docker and Docker Compose to run the Population Reporting System and its MariaDB database in separate containers.

Docker Compose manages both services and ensures that the application starts only after the database has passed its health check.

### 10.1 Configure the Database Password

Before starting the containers, configure the `DB_PASSWORD` environment variable in PowerShell:

```powershell
$env:DB_PASSWORD = "your_database_password"
```

Use the same password configured for the MariaDB root account.

### 10.2 Build and Start the Containers

From the project root directory, run:

```powershell
docker compose up --build -d
```

This command:

- Builds the application Docker image using the project's `Dockerfile`.
- Starts the MariaDB database container.
- Waits for the database health check before starting the application.
- Starts the application container in detached mode.

### 10.3 Verify the Container Status

Check the status of the containers:

```powershell
docker compose ps
```

The database should report a healthy status. The application container may show as exited after completing its batch execution, which is expected.

### 10.4 View Application Output

To view the application logs, run:

```powershell
docker compose logs app
```

To follow the logs while the application is running:

```powershell
docker compose logs -f app
```

The application executes all 32 reports automatically in Batch Mode and terminates after processing them.

### 10.5 View Database Logs

To inspect the MariaDB container logs, run:

```powershell
docker compose logs database
```

This can help identify database initialisation problems or connection issues.

### 10.6 Stop the Containers

To stop and remove the containers and the default Compose network, run:

```powershell
docker compose down
```

The database volume is retained, so the existing database data is preserved.

**Note:** Running `docker compose down -v` also removes the database volume and its stored data. Only use this command when you intentionally want to delete the existing database and initialise it again.

## 11. Application Reports

The Population Reporting System provides **32 reports**, organised into five categories accessible through the interactive application menu.

Each category contains reports that retrieve and present population information from the MariaDB `world` database. Sample screenshots are included to demonstrate the application's menus and report outputs.

### 11.1 Main Menu

The main menu provides access to the five report categories:

1. Countries Reports
2. City Reports
3. Capital Reports
4. Population Reports
5. Cities Reports
0. Exit

![Application main menu](images/app-main-menu.png)

### 11.2 Country Reports (Reports 1–8)

The Country Reports category provides country listings, population rankings, regional population statistics and language speaker estimates.

![Country reports menu](images/country-reports-menu.png)

| No. | Report | Description | Sample Output |
|---:|---|---|---|
| 1 | All countries worldwide | Lists all countries worldwide, ordered by population. | ![Country report](images/country-world.png) |
| 2 | Countries in a continent | Lists countries within a selected continent. | ![Country continent report](images/country-continent.png) |
| 3 | Countries in a region | Lists countries within a selected region. | ![Country region report](images/country-region.png) |
| 4 | Population breakdown by region | Displays total, urban and non-urban populations and percentages for each region. | ![Regional population report](images/population-region.png) |
| 5 | Top countries worldwide | Displays the N most populated countries worldwide. | ![Top countries report](images/top-countries.png) |
| 6 | Top countries in a continent | Displays the N most populated countries within a selected continent. | Same as Report 5 |
| 7 | Top countries in a region | Displays the N most populated countries within a selected region. | Same as Report 5 |
| 8 | Language speakers | Estimates speakers of Chinese, English, Hindi, Spanish and Arabic, with percentages of the world population. | ![Language speakers report](images/language-speakers.png) |

### 11.3 City Reports (Reports 9–14)

The City Reports category provides city listings filtered by geographical location and population statistics by continent.

![City reports menu](images/city-reports-menu.png)

| No. | Report | Description | Sample Output |
|---:|---|---|---|
| 9 | All cities worldwide | Lists all cities worldwide, ordered by population. | ![Worldwide cities report](images/cities-world.png) |
| 10 | Cities in a continent | Lists cities within a selected continent. | ![Cities by continent report](images/cities-continent.png) |
| 11 | Cities in a region | Lists cities within a selected region. | ![Cities by region report](images/cities-region.png) |
| 12 | Cities in a country | Lists cities within a selected country. | ![Cities by country report](images/cities-country.png) |
| 13 | Cities in a district | Lists cities within a selected district. | ![Cities by district report](images/cities-district.png) |
| 14 | Population breakdown by continent | Displays population statistics for each continent. | ![Continental population report](images/population-continent.png) |

### 11.4 Capital Reports (Reports 15–20)

The Capital Reports category provides capital city listings and population rankings at worldwide, continental and regional levels.

![Capital reports menu](images/capital-reports-menu.png)

| No. | Report | Description | Sample Output |
|---:|---|---|---|
| 15 | All capital cities worldwide | Lists all capital cities worldwide, ordered by population. | ![Worldwide capitals report](images/capitals-world.png) |
| 16 | Capital cities in a continent | Lists capital cities within a selected continent. | ![Capitals by continent report](images/capitals-continent.png) |
| 17 | Capital cities in a region | Lists capital cities within a selected region. | ![Capitals by region report](images/capitals-region.png) |
| 18 | Top capital cities worldwide | Displays the N most populated capital cities worldwide. | ![Top capitals report](images/top-capitals.png) |
| 19 | Top capital cities in a continent | Displays the N most populated capital cities within a selected continent. | Same as Report 18 |
| 20 | Top capital cities in a region | Displays the N most populated capital cities within a selected region. | Same as Report 18 |

### 11.5 Population Reports (Reports 21–26)

The Population Reports category provides population statistics at different geographical levels, from the entire world to individual cities.

![Population reports menu](images/population-reports-menu.png)

| No. | Report | Description | Sample Output |
|---:|---|---|---|
| 21 | World population | Displays the total population of the world. | ![World population report](images/population-world.png) |
| 22 | Continent population | Displays the total population of a selected continent. | ![Asia population report](images/population-asia.png) |
| 23 | Region population | Displays the total population of a selected region. | ![Region population report](images/population-region-total.png) |
| 24 | Country population | Displays the total population of a selected country. | ![Myanmar population report](images/population-myanmar.png) |
| 25 | District population | Displays the total population of a selected district. | ![Yangon district population report](images/population-yangon-district.png) |
| 26 | City population | Displays the total population of a selected city. | ![Yangon city population report](images/population-yangon-city.png) |

### 11.6 Top Cities Reports (Reports 27–32)

The Top Cities Reports category provides population rankings of cities at different geographical levels and a country population breakdown.

![Top cities reports menu](images/top-cities-reports-menu.png)

| No. | Report | Description | Sample Output |
|---:|---|---|---|
| 27 | Top cities worldwide | Displays the N most populated cities worldwide. | ![Top cities worldwide report](images/top-cities-world.png) |
| 28 | Top cities in a continent | Displays the N most populated cities within a selected continent. | ![Top cities by continent report](images/top-cities-continent.png) |
| 29 | Top cities in a region | Displays the N most populated cities within a selected region. | ![Top cities by region report](images/top-cities-region.png) |
| 30 | Top cities in a country | Displays the N most populated cities within a selected country. | ![Top cities by country report](images/top-cities-country.png) |
| 31 | Top cities in a district | Displays the N most populated cities within a selected district. | ![Top cities by district report](images/top-cities-district.png) |
| 32 | Population breakdown by country | Displays country population statistics, including total, urban and non-urban populations and percentages. | ![Country population breakdown report](images/population-country.png) |

### 11.7 Batch Report Execution

The application also supports automated execution through Batch Mode.

Run the application with the `--batch` argument:

```powershell
java -jar target/DevOps_Group8-1.0-SNAPSHOT-jar-with-dependencies.jar --batch
```

Batch Mode executes all 32 reports sequentially using predefined parameters:

| Parameter | Batch Value |
|---|---|
| Continent | Asia |
| Region | Southeast Asia |
| Country | Myanmar |
| District | Rangoon [Yangon] |
| City | Rangoon (Yangon) |
| Top-N value | 10 |

The application displays each report's results and prints a completion message after successful execution.

### 11.8 Report Output and Error Handling

The application presents report results using formatted console output.

Key features include:

- Population figures displayed with thousands separators.
- Population rankings presented in descending order where applicable.
- Total, urban and non-urban population figures and percentages in population breakdown reports.
- Informative messages when no matching records are found.
- Input validation for top-N values, requiring a whole number greater than zero.
- Error messages for database connection failures and report execution errors.

These features provide meaningful feedback and make the reporting system easier to navigate.

## 12. Automated Testing and Code Coverage

The Population Reporting System uses **JUnit 5** to verify application functionality through automated unit and integration tests. Maven Surefire executes the tests, while JaCoCo measures code coverage and generates coverage reports.

### 12.1 Testing Frameworks and Tools

The project uses the following testing tools:

| Tool | Purpose |
|---|---|
| **JUnit 5** | Provides the framework for writing and executing automated tests. |
| **Maven Surefire** | Executes the test suite during the Maven build lifecycle. |
| **JaCoCo** | Measures instruction and branch coverage and generates HTML coverage reports. |
| **MariaDB** | Provides the database environment required by integration tests. |

### 12.2 Types of Tests

The project includes two main categories of automated tests.

**Unit Tests**

Unit tests verify individual components and their behaviour independently.

Examples include:

- Population calculation logic.
- Input validation.
- Handling zero, invalid and positive values.
- Population percentage calculations.

**Integration Tests**

Integration tests verify that application components work correctly with the MariaDB `world` database.

Examples include:

- Database connection and configuration.
- Country, city and capital city reports.
- Population reports at different geographical levels.
- Top-N country and city reports.
- Language speaker statistics.
- Population breakdown reports.

### 12.3 Test Suite

The project contains automated test classes covering the main application components and reporting functionality.

The test source files are located in:

```text
src/test/java/com/napier/sem/
```

The test suite covers:

- Application menus and batch execution.
- Database connectivity.
- Input validation and population calculations.
- Country and city reports.
- Capital city reports.
- Population statistics and breakdowns.
- Top-N population rankings.
- Language speaker statistics.

### 12.4 Running the Automated Tests

Ensure that Docker is running, the MariaDB database is healthy and the `DB_PASSWORD` environment variable is configured.

Execute the following command from the project root:

```powershell
mvn test
```

To clean the previous build files and run the complete Maven build, execute:

```powershell
mvn clean package
```

A successful test execution should report zero failures and zero errors.

![Maven automated test results](images/test-results.png)

### 12.5 Code Coverage with JaCoCo

JaCoCo is configured in `pom.xml` to generate code coverage information during the Maven test lifecycle.

Run:

```powershell
mvn clean verify
```

The generated HTML coverage report is available at:

```text
target/site/jacoco/index.html
```

The report provides information about:

- **Instruction Coverage:** The proportion of executed bytecode instructions.
- **Branch Coverage:** The proportion of executed decision branches.
- **Class Coverage:** The proportion of classes covered by tests.
- **Method Coverage:** The proportion of methods covered by tests.

**Overall JaCoCo Coverage**

![JaCoCo overall coverage report](images/jacoco-overview.png)

**Package and Class Coverage Details**

![JaCoCo package and class coverage details](images/jacoco-package-detail.png)

### 12.6 Latest Test Results

The completed test run reported the following results:

| Test Result | Count |
|---|---:|
| Tests executed | 83 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

<badge color="success">BUILD SUCCESS</badge>

The completed test run achieved an overall **87% instruction coverage** and **88% branch coverage**, according to the JaCoCo report.

These results demonstrate that the automated test suite verifies a substantial proportion of the application's code and decision paths.

### 12.7 Continuous Integration Testing

Automated testing is also integrated into the GitHub Actions workflow.

The workflow prepares the MariaDB database, builds the Maven project, executes the automated tests and runs the application in a Docker environment.

This allows the project to be built and tested automatically whenever the configured GitHub Actions workflow is triggered.

## 13. Continuous Integration with GitHub Actions

The project uses **GitHub Actions** to automate the build, testing and execution process. Continuous Integration (CI) helps verify that the application can be built and tested consistently whenever changes are pushed to the repository or a configured workflow event occurs.

### 13.1 Workflow Configuration

The GitHub Actions workflow is stored in:

```text
.github/workflows/main.yml
```

The workflow is responsible for:

- Checking out the project source code.
- Setting up Java 25.
- Starting the MariaDB database using Docker Compose.
- Waiting for the database health check to pass.
- Building the application and executing automated tests with Maven.
- Building and running the application Docker container.
- Cleaning up the Docker environment after execution.

### 13.2 Workflow Execution

The CI workflow follows these main stages:

1. **Checkout:** Retrieves the latest project source code from the GitHub repository.
2. **Java Setup:** Configures Java 25 for the build environment.
3. **Database Setup:** Starts the MariaDB database service using Docker Compose.
4. **Database Health Check:** Waits for the database to become healthy before continuing.
5. **Maven Build and Tests:** Executes the Maven build and automated test suite.
6. **Docker Execution:** Builds and runs the application container in Batch Mode.
7. **Cleanup:** Stops the Docker services and removes the containers after execution.

### 13.3 Environment Variables and Secrets

The workflow requires the `DB_PASSWORD` environment variable to configure the MariaDB root password.

Database credentials should be stored securely using GitHub repository secrets rather than written directly into the workflow file.

The workflow passes the required password to the database and application services so they can establish their database connections.

### 13.4 Viewing the Workflow Results

To inspect the CI workflow:

1. Open the project repository on GitHub.
2. Select the **Actions** tab.
3. Choose the **Build and run DevOps Group 8** workflow.
4. Select a workflow run to inspect its execution stages and logs.

A successful workflow indicates that the configured build, automated tests and Docker execution steps have completed successfully.

![GitHub Actions workflow badge](https://github.com/aungyekhant333-crypto/DevOps_Group8/actions/workflows/main.yml/badge.svg)

### 13.5 Continuous Integration Benefits

Using GitHub Actions provides several benefits:

- **Automated verification:** Changes are checked through an automated build and test process.
- **Early error detection:** Build and test failures can be identified before changes are integrated into the main development branches.
- **Consistent environment:** Docker provides a predictable database and application environment.
- **Improved collaboration:** Team members can inspect workflow results when reviewing changes.
- **Reduced manual work:** Repetitive build and testing steps are performed automatically.

## 14. Docker Architecture and Containerisation

The Population Reporting System uses **Docker** to containerise the Java application and its MariaDB database. Docker Compose manages both services, providing a consistent environment for building and running the system.

### 14.1 Container Architecture

The project consists of two main services:

| Service | Container | Description |
|---|---|---|
| `database` | `devops-group8-db` | Runs MariaDB 11.7 and stores the `world` database. |
| `app` | `devops-group8-app` | Runs the Java application in Batch Mode. |

The application connects to the database through Docker Compose's internal network using the database service name.

**Container communication:**

- The database listens on port `3306` inside its container.
- Port `3307` on the host machine is mapped to the database container's port `3306`.
- The application connects to `database:3306` from inside the Docker network.
- Docker Compose waits for the database health check before starting the application.

### 14.2 Dockerfile

The `Dockerfile` defines how the Java application image is built.

The project uses the Eclipse Temurin Java 25 base image and packages the application into a container that executes the executable JAR.

The container starts the application using:

```dockerfile
ENTRYPOINT ["java", "-jar", "app.jar", "--batch"]
```

This ensures that the application automatically executes all 32 reports when the container starts.

### 14.3 Docker Compose Configuration

The `docker-compose.yml` file defines the application and database services.

Its main responsibilities include:

- Configuring the MariaDB 11.7 database service.
- Setting the database name and password through environment variables.
- Mapping the database port to the host machine.
- Mounting the SQL initialisation script.
- Persisting database data using a named Docker volume.
- Configuring a database health check.
- Building and starting the application container after the database becomes healthy.

### 14.4 Database Persistence

Docker Compose uses a named volume:

```text id="gk3t31"
world-db-data
```

This volume stores MariaDB data independently of the database container.

As a result, stopping or removing the containers does not automatically delete the database contents.

To remove the containers while retaining database data, use:

```powershell
docker compose down
```

To remove the containers and the associated database volume, use:

```powershell
docker compose down -v
```

**Warning:** The second command permanently removes the stored database volume. Use it only when you intend to delete the existing database data.

### 14.5 Docker Benefits

Containerisation provides several advantages:

- **Consistency:** The application and database run in defined environments.
- **Isolation:** The application and database operate in separate containers.
- **Portability:** The project can run on other machines with Docker support.
- **Service management:** Docker Compose manages the services together.
- **Data persistence:** Named volumes preserve database contents between container runs.
- **Automated startup:** Database health checks help ensure the application starts only when the database is ready.

## 15. Version Control and Branching Strategy

The project uses **Git** for version control and **GitHub** to host the shared repository. This allows team members to work on different parts of the application, track changes and collaborate throughout development.

### 15.1 GitHub Repository

The project repository is hosted on GitHub:

**Repository:** [DevOps Group 8 – Population Reporting System](https://github.com/aungyekhant333-crypto/DevOps_Group8)

The repository contains the application source code, automated tests, Docker configuration, Maven build configuration, CI workflow and project documentation.

### 15.2 Branching Strategy

The team uses separate branches to organise development, code reviews and release management.

| Branch | Purpose |
|---|---|
| `master` | Contains the integrated, stable versions of the application. |
| `develop` | Contains completed development work before release integration. |
| `release` | Used to maintain the release-ready version of the application. |
| `release-vX.Y.Z` | Temporary, version-specific branches used to prepare individual releases. |
| `feature/*` | Used by team members to develop individual features, reports, documentation and tests. |

Feature branches are created from the appropriate development branch. Once work is complete, changes are reviewed and merged into `develop`.

For a release, the completed development work is integrated into a version-specific release branch. After review and successful integration, the release branch is merged into `master`.

### 15.3 Development Workflow

The team's Git workflow follows these general steps:

1. **Create a branch:** Create a feature branch from the appropriate development branch.
2. **Develop:** Implement the assigned feature or fix.
3. **Commit:** Save changes using meaningful commit messages.
4. **Push:** Upload the branch to the shared GitHub repository.
5. **Review:** Review the changes to identify issues and maintain code quality.
6. **Merge:** Integrate approved changes into the appropriate branch.
7. **Release:** Prepare stable versions of the application through the release branch.

### 15.4 Collaboration and Code Reviews

GitHub supports team collaboration through shared branches and code reviews.

Code reviews allow team members to:

- Inspect changes made by other developers.
- Identify potential errors and improvements.
- Check that changes follow the project requirements.
- Provide feedback before changes are integrated.
- Maintain a shared understanding of the codebase.

### 15.5 Commit Management

The team uses Git commits to maintain a history of development activities.

Meaningful commit messages help identify the purpose of each change, making it easier to track features, fixes, testing work and documentation updates.

### 15.6 Release Management

The project uses Git tags and GitHub Releases to identify important versions of the Population Reporting System.

Version tags provide identifiable points in the repository's development history, allowing previous versions of the application to be located and retrieved.

The repository includes the following release tags:

- `v1.0.0`
- `v1.0.1`
- `v1.0.2`
- `v1.1.0`
- `v1.1.1`

Release preparation and integration are managed through version-specific release branches and pull requests. The `master` branch contains the integrated application, while the `release` branch is maintained for release management.

For the latest published release information, refer to the [GitHub Releases page](https://github.com/aungyekhant333-crypto/DevOps_Group8/releases).

## 16. Team Contributions and Responsibilities

The Population Reporting System was developed collaboratively by six team members following a Scrum-based approach. The 32 reporting requirements were distributed among the team to establish individual development responsibilities while supporting collaborative project delivery.

### 16.1 Team Roles and Report Allocation

| Student ID | Role | Assigned Reports | Number |
|---|---|---|---:|
| `40858560` | Product Owner | Reports 1–4: Country listings and regional population breakdown | 4 |
| `40858555` | Scrum Master | Reports 5–8: Top-N country reports and language statistics | 4 |
| `40858648` | Development Team Member | Reports 9–14: City listings and continental population breakdown | 6 |
| `40858600` | Development Team Member | Reports 15–20: Capital city listings and rankings | 6 |
| `40858665` | Development Team Member | Reports 21–26: Population statistics at different geographical levels | 6 |
| `40858647` | Development Team Member | Reports 27–32: Top-N city reports and country population breakdown | 6 |
| **Total** | **6 team members** | **32 reports** | **32** |

### 16.2 Individual Roles and Responsibilities

**Product Owner – `40858560`**

- Represented the project requirements and overall reporting objectives.
- Helped ensure that development activities aligned with the expected system functionality.
- Was allocated Reports 1–4, covering country listings and regional population statistics.

**Scrum Master – `40858555`**

- Supported the Scrum process and team coordination.
- Helped organise development activities and monitor project progress.
- Was allocated Reports 5–8, covering top-N country reports and language speaker statistics.

**Development Team Member – `40858648`**

- Was allocated Reports 9–14, covering city listings and continental population statistics.

**Development Team Member – `40858600`**

- Was allocated Reports 15–20, covering capital city listings and population rankings.

**Development Team Member – `40858665`**

- Was allocated Reports 21–26, covering population statistics at world, continent, region, country, district and city levels.

**Development Team Member – `40858647`**

- Was allocated Reports 27–32, covering top-N city rankings and country population breakdowns.

### 16.3 Collaborative Project Responsibilities

Beyond their individual report allocations, the team worked towards delivering one integrated reporting application.

The wider project activities included:

- Integrating individual reports into the main application.
- Developing and maintaining the interactive reporting menus.
- Supporting automated testing and database integration.
- Reviewing code and resolving implementation issues.
- Maintaining the GitHub repository and development branches.
- Configuring Maven, Docker and Docker Compose.
- Establishing the GitHub Actions continuous integration workflow.
- Preparing project documentation and release versions.

### 16.4 Team Collaboration

The division of reporting requirements provided each member with defined development responsibilities. However, successful delivery required collaboration beyond the implementation of individual reports.

Git and GitHub supported the team's development process through feature branches, commits, code reviews and merges. Integration and testing activities helped ensure that the separate components worked together as one application.

The combination of individual responsibilities and shared development activities contributed to the completion of the Population Reporting System.

## 17. Project Management and Scrum Practices

The Population Reporting System was developed using the **Scrum framework** to organise team activities, distribute responsibilities and support iterative software development.

The team used a collaborative approach in which individual reporting requirements were assigned to members while the overall application was developed and integrated as a shared project.

### 17.1 Scrum Roles

The project followed the Scrum role structure:

**Product Owner – `40858560`**

The Product Owner was responsible for representing the project requirements and ensuring that development remained aligned with the expected system functionality.

Key responsibilities included:

- Understanding and communicating the reporting requirements.
- Helping establish priorities for the project.
- Ensuring that the completed application addressed the required functionality.
- Representing the expected value and objectives of the product.

**Scrum Master – `40858555`**

The Scrum Master supported the team's application of Scrum practices and helped coordinate the development process.

Key responsibilities included:

- Supporting communication and collaboration within the team.
- Helping organise development activities.
- Monitoring progress towards project objectives.
- Helping identify and address obstacles affecting the team's work.

**Development Team**

The remaining team members contributed to implementing the reporting functionality, integrating components and supporting the delivery of the application.

### 17.2 Division of Work

The 32 reporting requirements were divided among the six team members.

Each member was assigned a defined group of reports, allowing development activities to progress across different areas of the system.

The report allocation and individual responsibilities are documented in [Section 16 – Team Contributions and Responsibilities](#16-team-contributions-and-responsibilities).

### 17.3 Iterative Development

The team developed the system through incremental implementation and integration.

The general development approach involved:

1. Reviewing the assigned reporting requirements.
2. Implementing the required functionality.
3. Committing changes to individual Git branches.
4. Integrating completed work into the shared development branch.
5. Reviewing and testing the integrated application.
6. Addressing issues and refining the implementation.

This approach allowed individual components to be developed and integrated progressively rather than waiting until every report was completed.

### 17.4 Communication and Collaboration

GitHub provided a shared environment for collaboration and progress tracking.

The team used repository branches, commits and code reviews to coordinate development activities and maintain a record of changes.

Code reviews also provided opportunities to identify implementation issues and improve the consistency of the application.

### 17.5 Project Delivery

The final development activities focused on bringing the individual components together into a complete application.

This included:

- Integrating all 32 reports.
- Completing the interactive and batch execution modes.
- Configuring the database and Docker environment.
- Running automated tests.
- Establishing the GitHub Actions CI workflow.
- Preparing the final project documentation and release.

The Scrum-based approach helped establish clear responsibilities while encouraging collaboration throughout the development and delivery of the Population Reporting System.

## 18. Project Structure and Source Code Organisation

The project follows a Maven directory structure to organise application source code, automated tests, database initialisation files and configuration.

The main project structure is shown below:

```text
DevOps_Group8/
│
├── .github/
│   └── workflows/
│       └── main.yml
│
├── docker/
│   └── mysql/
│       └── init/
│           └── world.sql
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── napier/
│   │               └── sem/
│   │                   ├── App.java
│   │                   └── [Application classes]
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── napier/
│                   └── sem/
│                       └── [Automated test classes]
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── README.md
└── LICENSE
```

### 18.1 Main Application Source Code

The Java application source code is located in:

```text
src/main/java/com/napier/sem/
```

This directory contains the application's main class and supporting classes responsible for database connectivity, report generation, population calculations and input validation.

The main application entry point is:

```text
App.java
```

The `App` class provides the interactive menu system and supports automatic report execution through Batch Mode.

### 18.2 Automated Test Source Code

The automated tests are stored in:

```text
src/test/java/com/napier/sem/
```

This directory contains the JUnit 5 unit and integration tests used to verify application functionality, database connectivity, report results and input validation.

### 18.3 Database Initialisation Files

The database initialisation script is located in:

```text
docker/mysql/init/world.sql
```

This SQL file provides the data used to initialise the MariaDB `world` database when its Docker data directory is first created.

### 18.4 GitHub Actions Workflow

The continuous integration configuration is stored in:

```text
.github/workflows/main.yml
```

This workflow defines the automated build, testing and Docker execution steps performed by GitHub Actions.

### 18.5 Docker Configuration

The project contains two main Docker configuration files:

| File | Purpose |
|---|---|
| `Dockerfile` | Defines how the Java application Docker image is built and executed. |
| `docker-compose.yml` | Defines the application and MariaDB services, their configuration and dependencies. |

### 18.6 Maven Configuration

The `pom.xml` file is located in the project root directory.

It defines the Maven project configuration, including:

- Project coordinates and version.
- Java source and target compatibility.
- Required dependencies.
- Maven build plugins.
- Test execution configuration.
- JaCoCo code coverage configuration.
- Executable JAR packaging.

### 18.7 Build Output

Maven generates its build files in the `target/` directory.

Important generated files include:

| File / Directory | Description |
|---|---|
| `target/classes/` | Compiled application classes. |
| `target/test-classes/` | Compiled test classes. |
| `target/surefire-reports/` | Automated test execution reports. |
| `target/site/jacoco/` | JaCoCo HTML coverage report. |
| `target/DevOps_Group8-1.0-SNAPSHOT-jar-with-dependencies.jar` | Executable application JAR containing its dependencies. |

The `target/` directory is generated during the Maven build and does not need to be maintained manually.

This structure separates application logic, automated tests, database resources and deployment configuration, making the project easier to navigate and maintain.

## 19. Error Handling and Input Validation

The Population Reporting System includes input validation and error-handling mechanisms to improve reliability and provide meaningful feedback when unexpected situations occur.

These mechanisms help prevent invalid input from being processed and allow the application to report database and execution errors.

### 19.1 Input Validation

The application validates user input where numerical values are required, particularly when users specify the number of results to display in Top-N reports.

The `InputValidator` class provides a reusable method for validating positive integer values.

The validation checks that:

- The input is a valid whole number.
- The value is greater than zero.
- Invalid or non-positive values are rejected.

For example, the following inputs are handled as shown:

| Input | Result |
|---|---|
| `10` | Accepted |
| `1` | Accepted |
| `0` | Rejected |
| `-5` | Rejected |
| `abc` | Rejected |
| Empty input | Rejected |

If the input is invalid, the application displays an appropriate message rather than proceeding with an invalid Top-N value.

### 19.2 Database Connection Error Handling

The application uses the `DatabaseConnection` class to establish connections to the MariaDB database.

Database connection failures are handled through SQL exception handling.

Potential causes include:

- The database container is not running.
- The database has not completed initialisation.
- The configured database password is incorrect or missing.
- The JDBC connection URL is incorrect.
- The database is temporarily unavailable.

The application reports connection errors so that users can identify and resolve configuration or database availability problems.

### 19.3 Report Execution Error Handling

Report execution can encounter errors while querying or processing database information.

The application handles SQL and runtime exceptions in its report execution paths and displays error messages rather than silently ignoring failures.

In Batch Mode, an unsuccessful report execution is treated as a failed batch process, allowing the application to terminate with a non-zero exit status.

This behaviour also allows automated environments such as Docker and GitHub Actions to identify unsuccessful application execution.

### 19.4 Handling Empty Results

Some geographical selections may not return matching records.

The reporting functionality provides informative output when no matching records are found, helping users distinguish between an empty result and an execution failure.

### 19.5 Population Calculations

The `PopulationCalculator` class provides reusable population calculation functionality.

It supports calculations involving:

- Total population.
- Urban population.
- Non-urban population.
- Urban population percentage.
- Non-urban population percentage.

The calculations also account for zero population values to avoid invalid percentage calculations.

### 19.6 Benefits of Error Handling

The application's validation and error-handling mechanisms provide several benefits:

- Reduce invalid user input.
- Improve the reliability of report execution.
- Provide useful feedback when database connections fail.
- Handle unexpected execution errors.
- Make batch execution failures visible to automated workflows.
- Improve the overall usability of the reporting system.

## 20. Known Limitations and Future Improvements

Although the Population Reporting System implements all 32 required reports, there are opportunities to extend its functionality and improve its usability in future versions.

### 20.1 Known Limitations

The current implementation has some limitations:

- **Console-based interface:** The application uses a text-based menu rather than a graphical user interface.
- **Predefined batch parameters:** Batch Mode uses predefined geographical selections and a fixed Top-N value of 10.
- **Database dependency:** Report execution requires a correctly configured and accessible MariaDB database.
- **Local configuration:** Users must configure the required database environment variables before running the application directly on their machines.
- **Static reporting output:** Reports are displayed in the console rather than exported directly into downloadable documents or spreadsheets.

These limitations do not prevent the application from fulfilling its reporting requirements but provide opportunities for further development.

### 20.2 Future Improvements

Potential enhancements include:

**Graphical User Interface**

Develop a graphical or web-based interface to make report selection and navigation more accessible.

**Customisable Batch Execution**

Allow users to specify geographical selections and Top-N values when running Batch Mode rather than relying on predefined parameters.

**Report Exporting**

Introduce functionality to export report results into formats such as CSV, Excel and PDF.

**Advanced Filtering**

Provide additional filtering and sorting options to help users explore population information more effectively.

**Visual Data Presentation**

Introduce charts and graphical representations of population distributions, rankings and urban population statistics.

**Improved Configuration Management**

Provide a more convenient configuration process for database connection settings and deployment environments.

**Expanded Automated Testing**

Continue improving test coverage and adding tests for additional edge cases as the application evolves.

### 20.3 Future Development Goals

Future development could focus on improving accessibility, flexibility and the presentation of population information while retaining the existing reporting functionality.

The modular application structure, automated testing setup and Docker configuration provide a foundation for extending the system without requiring a complete redesign.

## 21. Conclusion

The Population Reporting System was developed by DevOps Group 8 as part of the SET09803 DevOps module. The project delivers a Java-based reporting application connected to the MariaDB `world` database, providing 32 reports covering countries, cities, capital cities, population statistics and language information.

The application supports both interactive and batch execution modes, allowing users to navigate individual reports or execute the complete reporting suite automatically.

Throughout the project, the team applied key software development and DevOps practices, including:

- **Collaborative development:** Used Git and GitHub for version control, branching, code reviews and team collaboration.
- **Automated testing:** Used JUnit 5 to verify application functionality through unit and integration tests.
- **Code coverage:** Used JaCoCo to measure automated test coverage.
- **Build automation:** Used Apache Maven to manage dependencies, testing and application packaging.
- **Containerisation:** Used Docker and Docker Compose to manage the application and database environments.
- **Continuous Integration:** Used GitHub Actions to automate building, testing and application execution.
- **Project management:** Applied Scrum roles and divided reporting requirements among team members.

The completed system demonstrates the integration of application development, database management, automated testing, containerisation and continuous integration within a collaborative DevOps project.

Overall, the project provided practical experience in developing and maintaining a software application while applying collaborative development and DevOps principles throughout its lifecycle.

