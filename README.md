# SCD Expense Tracker

A Java Swing desktop application for managing personal and business expenses. Built for the **SCD Lab** semester project to demonstrate event handling, exception handling, design patterns, unit testing, Maven build management, and Git version control.

## Features

- Add, view, and delete expenses through a graphical user interface
- Input validation with user-friendly error messages
- SQLite database persistence
- CSV import and export
- SLF4J logging to console and `expense-tracker.log`
- Automated JUnit 5 test suite

## Course Concepts Implemented

| Topic | Implementation |
|-------|----------------|
| **Event Handling** | Swing buttons, menus, forms, and action listeners |
| **Exception Handling** | Validation, database, file I/O, and runtime error handling with SLF4J |
| **Design Patterns** | Singleton, Factory, Abstract Factory, Observer, Decorator |
| **Unit Testing** | JUnit 5 tests for validation, factories, decorators, and service logic |
| **Build Tool** | Maven (`pom.xml`) |
| **Git & GitHub** | Git repository with incremental commits |

## Design Patterns

- **Singleton**: `DatabaseManager` provides one shared SQLite connection
- **Factory / Abstract Factory**: `PersonalExpenseFactory` and `BusinessExpenseFactory` create related expense objects
- **Observer**: `ExpenseSubject` notifies UI observers when expenses change
- **Decorator**: `TaxDecorator` and `NoteDecorator` enhance expense display text

## Requirements

- Java 21 or later
- Maven 3.9+ (or use the Maven Wrapper if added)

## Setup Instructions

1. Clone the repository:
   ```bash
   git clone <your-github-repo-url>
   cd scd-expense-tracker
   ```

2. Build the project:
   ```bash
   mvn clean package
   ```

3. Run unit tests:
   ```bash
   mvn test
   ```

4. Run the application:
   ```bash
   java -jar target/expense-tracker-1.0.0.jar
   ```

   Or run directly with Maven:
   ```bash
   mvn exec:java -Dexec.mainClass="com.scdlab.expensetracker.App"
   ```

## Usage

1. Launch the app.
2. Fill in description, amount, date, category, and profile type.
3. Click **Add Expense** to save the record.
4. Select a row and click **Delete Selected** to remove an expense.
5. Use **File > Export CSV** or **File > Import CSV** for file operations.
6. Try invalid input (empty fields, negative amount, bad date) to see validation messages.

Sample import file: `sample-data/expenses-sample.csv`

## Project Structure

```
src/main/java/com/scdlab/expensetracker/
├── App.java
├── db/              # Singleton + repository
├── decorator/       # Decorator pattern
├── exception/       # Custom exceptions
├── factory/         # Factory + Abstract Factory
├── io/              # CSV file handling
├── model/           # Domain models
├── observer/        # Observer pattern
├── service/         # Business logic
├── ui/              # Swing GUI
└── validation/      # Input validation

src/test/java/       # JUnit tests
```

## Screenshots

> Add screenshots here after running the app:
>
> 1. Main window with expense list
> 2. Validation error dialog
> 3. CSV export/import success message

Example placeholder paths:
- `docs/screenshots/main-window.png`
- `docs/screenshots/validation-error.png`

## GitHub Submission

1. Create a public or private GitHub repository.
2. Push this project:
   ```bash
   git remote add origin <your-github-repo-url>
   git push -u origin main
   ```
3. Submit the repository link with your project report.

## Author

SCD Lab Semester Project

## License

Educational use only.
