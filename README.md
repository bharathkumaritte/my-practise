# Java Practice Programs

Core Java exercises written in Eclipse, organised by topic. They cover the fundamentals from conditionals and loops through object-oriented programming, exception handling and threads.

## Topics

| Folder | What it covers |
|---|---|
| [basics](src/basics) | Conditional statements, loops and patterns |
| [methods](src/methods) | Parameters, return values and menu-style programs |
| [arrays](src/arrays) | One and two dimensional arrays and the `Arrays` class |
| [strings](src/strings) | String processing |
| [oop](src/oop) | Classes, objects, constructors and static blocks |
| [inheritance](src/inheritance) | Parent and child classes, `super` and method overriding |
| [polymorphism](src/polymorphism) | Method overloading and overriding |
| [exceptions](src/exceptions) | Try-catch and custom exceptions |
| [threads](src/threads) | Creating threads with `Thread` and `Runnable` |
| [projects](src/projects) | Account creation exercise |

## Requirements

JDK 17 or newer.

## Running a Program

**Eclipse:** create a Java project, copy the `src` folders into it, then right-click a class with a `main` method and choose **Run As > Java Application**.

**Command line:**

```bash
javac -d bin $(find src -name "*.java")
java -cp bin basics.loops.Factorial
```

`methods.CommandLineSalary` needs six numbers as arguments. The command line steps use a Bash shell.
