# Project 2 — Control Flow Challenge (Counter)

This exercise practices control flow with input validation and a custom exception.

The program:
1. Reads two integer parameters from the terminal
2. Validates that the second parameter is greater than the first
3. Prints a sequence from 1 up to `(second - first)`
4. Throws a custom business exception when the parameters are invalid

## Entry point

Run: `Counter` (the class containing `public static void main`).

## What I practiced

- Reading user input with `Scanner`
- `try / catch` and `throws`
- Creating a custom exception (`MyInvalidParametersException`)
- Looping with `for` based on a computed difference
