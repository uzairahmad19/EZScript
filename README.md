# EZScript

EZScript is a lightweight, Java-based interpreter for a custom scripting language. It provides a simple foundation for understanding how programming languages work, featuring a hand-written scanner, recursive descent parser, and a tree-walking interpreter.

## Features

Currently, EZScript supports the following core language features:

* **Data Types**:
  * **Numbers**: Double-precision floating point numbers (e.g., `10`, `3.14`).
  * **Strings**: Text enclosed in double quotes (e.g., `"Hello World"`).
  * **Booleans**: `true` and `false`.  
  * **Nil**: Represents a null value (`nil`).


* **Arithmetic Operations**: Addition (`+`), Subtraction (`-`), Multiplication (`*`), Division (`/`).
  * *Note: The `+` operator also supports string concatenation.*


* **Comparison Operations**: Equality (`==`, `!=`) and Relational (`<`, `<=`, `>`, `>=`).
* **Logical Operations**: Unary negation (`!`) and boolean logic.
* **Variables**:
  * Dynamic typing.
  * Variable declaration using `var`.
  * Variable assignment and reassignment.


* **Input/Output**: `print` statement for outputting to the console.
* **Execution Modes**:
  * **REPL (Read-Eval-Print Loop)**: Interactive shell for line-by-line execution.
  * **File Execution**: Run `.ezs` script files directly.



## Requirements

* **Java Development Kit (JDK)**: Version 17 or higher.

## Project Structure

The source code is organized in the `com.ezscript` package:

* **`EZScript.java`**: The main entry point. Handles arguments to determine if it should run in REPL mode or file mode.
* **`Scanner.java`**: Tokenizes source code, handling keywords, literals, and operators.
* **`Parser.java`**: A recursive descent parser that converts tokens into abstract syntax tree (AST) nodes.
* **`Interpreter.java`**: Walks the AST to execute the program logic and manage runtime state.
* **`Expr.java`** & **`Stmt.java`**: Define the grammar structure for Expressions and Statements.
* **`Environment.java`**: Manages variable scopes and storage.

## Installation & Build

1. **Clone the repository:**
```bash
git clone https://github.com/uzairahmad19/ezscript.git
cd ezscript

```


2. **Compile the source code:**
```bash
javac -d out src/com/ezscript/*.java

```



## Usage

### Running the REPL

To start the interactive shell, run the program without arguments:

```bash
java -cp out com.ezscript.EZScript

```

*Output:*

```text
> var x = 10;
> print x * 2;
20.0
>

```

### Running a Script

To execute a file (e.g., `test.ezs`), pass the file path as an argument:

```bash
java -cp out com.ezscript.EZScript test.ezs

```

## Syntax Example

Here is an example script (`test.ezs`) demonstrating variables, arithmetic, and printing:

```javascript
// Define variables
var a = 1;
var b = 2;

// Perform arithmetic
var result = a + b;

// Output results
print "The result of a + b is:";
print result; // Output: 3

// Reassignment and multiplication
result = result * 10;
print "After multiplying by 10, it is:";
print result; // Output: 30

```

## Roadmap / Unimplemented Features

The scanner currently reserves keywords for features that are not yet fully implemented in the parser or interpreter, including:

* Control flow (`if`, `else`, `while`, `for`)
* Functions (`fun`, `return`)
* Classes (`class`, `this`, `super`)
* Logical operators (`and`, `or`)

## License

This project is open-source.
