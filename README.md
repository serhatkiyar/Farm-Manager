# Farm Manager

Desktop farm and livestock management application built with Java and JavaFX.

## Features

- Dashboard showing barn occupancy, animal counts, and health status charts
- Filtering by ear tag, species, gender, health status, barn, and weight
- Add and remove animals with automatic ear tag generation
- Create barns and transfer animals between barns
- Record and track vaccination history per animal

## Getting Started

You can download the latest build from [Releases](../../releases):

- `FarmManager-v1.1.0-Windows-x64.zip`: Bundled with a Java runtime (JRE). Extract and run `FarmManager.exe`.
- `FarmManager-v1.1.0.exe`: Standalone executable for systems with Java 21+ installed.
- `FarmManager-v1.1.0.jar`: Run from the terminal:
  ```bash
  java -jar FarmManager-v1.1.0.jar
  ```

Default login credentials:
- Username: `admin`
- Password: `Ruhi1234`

### Run from Source

```bash
./mvnw clean javafx:run
```

## Screenshots

### Animal Search

![Animal Search](https://github.com/user-attachments/assets/9bc7ecbc-dbb9-45c3-b1f1-7b6d4311d2d3)

### Main Menu

![Main Menu](https://github.com/user-attachments/assets/9abf7c84-9d6e-4ef5-a31a-6a7d15c8b262)