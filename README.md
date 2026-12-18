# Infix to Prefix/Postfix Calculator

A mini Java CLI calculator that converts Infix expressions to Prefix and Postfix notation and evaluates numeric expressions using stacks.

## Features
- Convert Infix expressions to **Prefix** and **Postfix** notation (supports `+`, `-`, `*`, `/`, `^`, and parentheses)
- Evaluate Infix expressions via Postfix conversion (multi digit numbers, negative numbers and negative parentheses)

## Project Structure
- `src/Main.java` — CLI menu and user input
- `src/Converter.java` — Infix to Prefix/Postfix conversions
- `src/Calculator.java` — Expression evaluation using Postfix
- `src/Helper.java` — Operator precedence and string combining helpers

## How to Run
```bash
javac src/*.java
java src.Main
