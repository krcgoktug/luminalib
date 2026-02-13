# LuminaLib - Advanced Java OOP Library System

LuminaLib is a modular Java course project focused on strong OOP architecture and clean domain modeling.

## Tech Stack
- Java 17
- Object-Oriented Design
- Read/Write Lock for thread-safe catalog operations

## Highlights
- Encapsulated domain models (`Book`, `User`, `Member`, `Admin`)
- Role hierarchy for `Admin` and `Member` behaviors
- Automated fine policy for late returns
- Multi-layer search on title, author, and tags
- Thread-safe catalog service using `ReentrantReadWriteLock`

## Project Structure
```
src/
  Main.java
  library/
    core/
    model/
    search/
    service/
```

## Run
Compile and run from the repository root:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

> Note: On Windows PowerShell, use `Get-ChildItem -Recurse src\\*.java` to build a source list.
