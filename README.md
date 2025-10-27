# Tasks – Java

A collection of small Java tasks. Each task is self-contained and focuses on core concepts like classes, enums, I/O, simple services, and basic testing.

## Requirements
- Java 17+
- No external libs required

## Setup
# compile everything in the folder
javac *.java

## Run
Pick the class that has a public static void main(String[] args) and run it:
   - java <MainClassName>
If you have a central runner, use that:
   - java Test

## Inputs and Outputs
   - Some tasks may read from plain text files or standard input
   - Keep input files in the same folder as the sources or pass a path as an argument
   - Output is printed to the console unless stated otherwise

## Structure
   - Multiple small tasks in one repo
   - Each file solves one piece of functionality
   - No hard dependency between tasks unless documented in code

## Conventions
   - One public class per file
   - Class names match file names
   - Keep methods small and clear
   - Prefer enums for fixed sets

## Testing
   - Lightweight console tests
   - Add your own quick checks inside main methods
   - For larger checks, create a simple Test runner

## Adding a new task
   - Create a new .java file with a main method
   - Keep it independent of other tasks when possible
   - Document assumptions at the top of the file

## Notes
   - Run from the project folder so relative paths work
   - If a task needs arguments, pass them after the class name
   - java <MainClassName> arg1 arg2
   - Keep data files small and plain text
