# Student Result Management System

A console-based Java application using MySQL and JDBC for managing academic records. Supports CRUD, search, tabular results, automatic grading, input validation and SQL aggregate reports.

## Requirements
- JDK 11 or newer
- MySQL Server 8.0.16 or newer (running locally)
- MySQL Connector/J JDBC driver (https://dev.mysql.com/downloads/connector/j/)
- VS Code or any terminal

## Setup (Windows PowerShell)
1. Open `database/schema.sql` in MySQL Workbench and execute the entire script. Optionally execute `database/sample_data.sql` once on a fresh database for demo records.
2. Download the platform-independent Connector/J ZIP, extract it, and put its connector JAR in a `lib` folder inside this project. Do not commit the JAR or credentials.
3. Open this project folder in VS Code. Run these commands in its PowerShell terminal:

```powershell
$env:DB_USER = "root"
$credential = Get-Credential -UserName $env:DB_USER -Message "Enter your MySQL password"
$env:DB_PASSWORD = $credential.GetNetworkCredential().Password
javac --release 11 -d out src/DatabaseConnection.java src/StudentResultManagement.java
java -cp "out;lib/*" StudentResultManagement
```

For a different server/database, set `DB_URL` (default `jdbc:mysql://localhost:3306/student_results`). On Linux/macOS use `:` instead of `;` in the Java classpath and export the database environment variables securely. Use a restricted database account for normal application use when possible.

## Features
1. Add student (unique ID, marks 0–100)
2. Update student
3. Delete student
4. Search student by ID
5. View all students in a formatted table
6. Class report (COUNT, SUM, AVG, MAX)
7. Exit

The database persists records after exiting. The application uses prepared statements, try-with-resources, Java classes and collections. SQL scripts show schema, demo data and additional query examples.

## Grading policy
Three subjects: English, Mathematics, Science. Total is out of 300; average is out of 100. Any subject below 40 gives F. Otherwise: A+ >=90, A >=80, B >=70, C >=60, D >=50, E >=40.

## Example output (illustrative)
```
ID           Name                             Eng  Math   Sci  Total  Average Grade
S001         Arun                              85    90    80    255    85.00     A
S002         Kumar                             75    80    70    225    75.00     B
S003         Priya                             95    92    98    285    95.00    A+
```

## Verification checklist
- Add a new ID, then attempt a duplicate ID.
- Enter invalid marks and verify input validation.
- Search, update and delete a record; verify changes in MySQL Workbench.
- Exit and reopen to verify persistence.
- Compare the class report with `database/queries.sql`.

The source was compiled targeting Java 11 and the included unit tests passed. Live database integration must be tested against your MySQL installation. This version replaces the previous TSV storage; existing TSV records are not imported automatically.

## Repository layout
```text
database/   SQL schema, sample data and queries
docs/       Architecture and setup instructions
examples/   Illustrative console output
src/        Java source files
tests/      Grade tests and database test checklist
```

## Run unit tests (no database needed)
```powershell
javac --release 11 -d out src/DatabaseConnection.java src/StudentResultManagement.java tests/StudentResultManagementTest.java
java -cp out StudentResultManagementTest
```
See [setup instructions](docs/setup_guide.md), [architecture](docs/architecture.md), and [manual test cases](tests/test_cases.md).
