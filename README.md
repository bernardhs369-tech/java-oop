# Java OOP

Exercises I'm solving while learning Object-Oriented Programming in Java. Each exercise lives in its own folder and can be run on its own.

## Exercises

| Folder | Main class | What it practices |
|---|---|---|
| `bank-account/` | `BankAccountDemo` | Private attributes, constructor, methods with business rules (`deposit`, `withdraw`), validation |
| `media-catalog/` | `Main` | Inheritance (`extends`), method overriding (`@Override`, `super`), packages, validation with exceptions |
| `person/` | `PersonDemo` | Private attributes, constructor, getters/setters, `if/else`, input validation |
| `product/` | `ProductDemo` | Constructor, methods with parameters, validation, changing object state ||

## How to run

1. Open the project in IntelliJ IDEA (or any Java IDE).
2. Open the main class of the exercise you want (see the table above).
3. Click the green run button next to the `main` method.

Or from the terminal, inside an exercise folder:

```bash
javac *.java
java PersonDemo
```

(Replace `PersonDemo` with the main class of the exercise.)

For `media-catalog/`, which uses packages, run this inside the `media-catalog` folder:

```bash
javac Main.java catalog/model/*.java
java Main
```

## Concepts covered

- Encapsulation (private attributes with getters and setters)
- Constructors
- Methods with and without parameters
- Input validation with `if` and exceptions
- Inheritance and method overriding
- Packages

## Tools

- Java
- IntelliJ IDEA
- Git and GitHub

## Notes

This repository is a work in progress. New exercises are added as I learn, and each one is listed in the table above.

The `media-catalog/` exercise was reviewed and refactored with help from AI (Claude).
