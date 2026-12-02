# Java Project

## Overview

This project is a Java application that starts from the `main` class. The `main()` method creates an object of `Daostart` using the `DaoInterface` type and then calls its `ask()` method.

## Project Structure

```text
project-folder/
├── main.java
├── .gitattributes
├── DaoNaiDikhega/
│   └── DaoInterface.java
└── DaoWorking/
    └── Daostart.java
```

## Requirements

- Java Development Kit (JDK) installed
- A Java editor or IDE, such as Visual Studio Code, IntelliJ IDEA, or Eclipse

Check that Java is installed by opening a terminal and running:

```bash
java -version
javac -version
```

## How to Run

1. Keep `main.java`, `DaoNaiDikhega/DaoInterface.java`, and `DaoWorking/Daostart.java` in the folder structure shown above.
2. Open a terminal in the project folder.
3. Compile the Java files:

```bash
javac DaoNaiDikhega/DaoInterface.java DaoWorking/Daostart.java main.java
```

4. Run the main class:

```bash
java main
```

## Main Class

The entry point is `main.java`. It:

1. Imports `DaoInterface` and `Daostart`.
2. Creates a `Daostart` object using a `DaoInterface` reference.
3. Calls `ask()` on that object.

## Note

Only `main.java` and `.gitattributes` were included with this README request. The implementation of `DaoInterface` and `Daostart` was not included, so add those files before compiling and running the complete project.
