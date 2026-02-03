# EZScript 🚀

**A robust, hand-crafted programming language interpreter built in Java, featuring an AI-powered "Natural Language to Code" engine.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Gemini AI](https://img.shields.io/badge/Gemini_AI-8E75B2?style=for-the-badge&logo=google&logoColor=white)
![Design Patterns](https://img.shields.io/badge/Design_Patterns-Visitor-blue?style=for-the-badge)

## 📖 Overview

EZScript is a dynamically typed scripting language implemented from scratch in Java. Unlike standard interpreters, EZScript bridges the gap between traditional coding and modern AI by integrating a **Generative AI pipeline**. Users can choose to write raw EZScript code or use the **AI Mode**, which translates English commands into executable script in real-time.

This project demonstrates deep understanding of compiler design, recursive descent parsing, tree-walk interpretation, and REST API integration.

## ✨ Key Features

### 🧠 Core Language Architecture
* **Lexical Analysis (Scanner):** Tokenizes source code, handling keywords, literals, and operators.
* **Recursive Descent Parser:** A hand-written parser that constructs an Abstract Syntax Tree (AST) without using external parser generators (like ANTLR).
* **Tree-Walk Interpreter:** Executes the AST using the **Visitor Design Pattern** for modularity and type safety.
* **Scope & Environment:** Implements lexical scoping with support for global and block-level local variables (`{ ... }`), handling variable shadowing and closures.

### 🤖 AI Integration (The "Magic" Part)
* **Natural Language Processing:** Integrates with **Google's Gemini 2.5 Flash API** to transpile English prompts into valid EZScript syntax.
* **Robust JSON Handling:** Uses `Google Gson` for type-safe serialization and deserialization of API payloads.
* **Secure Configuration:** Implements `Dotenv` to manage sensitive API keys via environment variables, ensuring security best practices.

## 🏗️ Architecture

The application follows a strict pipeline architecture:

1.  **Input:** User types `var x = 10 + 5;` (or asks AI to do it).
2.  **Scanner:** Converts text to `Token` objects (IDENTIFIER, EQUAL, NUMBER, etc.).
3.  **Parser:** Matches tokens against grammar rules to create `Expr` and `Stmt` objects.
4.  **Resolver/Interpreter:** Traverses the tree.
    * *Expression Visitor:* Evaluates math (`Binary`), logic (`Unary`), and groupings.
    * *Statement Visitor:* Execute side effects (Variable definition, Print).

## 🚀 Getting Started

### Prerequisites
* Java Development Kit (JDK) 11 or higher.
* A Google Gemini API Key.

### Dependencies
* `com.google.code.gson:gson` (JSON Parsing)
* `io.github.cdimascio:dotenv-java` (Environment Variables)

### Installation
1.  **Clone the repository:**
    ```bash
    git clone https://github.com/uzairahmad19/EZScript.git
    cd EZScript
    ```

2.  **Configure Security:**
    Create a `.env` file in the `src` root directory and add your API key:
    ```env
    API_KEY=AIzaSy...YourKeyHere
    ```

3.  **Compile and Run:**
    ```bash
    javac -d bin -cp "lib/*" src/com/ezscript/*.java
    java -cp "bin:lib/*" com.ezscript.EZScript
    ```

## 🎮 Usage

Upon launching, EZScript offers a CLI Menu:

```text
=========================================
       Welcome to EZScript Shell         
=========================================
Choose your mode:
 1) Standard Mode (Type EZScript code directly)
 2) AI Mode       (Type English, AI writes code)
Mode 1: Standard REPL
Ideal for testing language syntax manually.

EZ> var a = 10;
EZ> var b = 20;
EZ> print a + b;
30.0

Mode 2: AI-Powered Coding
Ideal for natural language interaction.

User> Create a variable named score set to 100
AI Thinking...
Generated: var score = 100;

User> Check if score is greater than 50 and print "Win"
AI Thinking...
Generated: if (score > 50) print "Win";
Win
```

## 🛠️ Technical Implementation Details
* **Error Handling**: Custom RuntimeError and synchronization logic in the parser prevent the interpreter from crashing on syntax errors, allowing for a smooth REPL experience.

* **Prompt Engineering**: The LLMClient constructs a structured JSON payload with specific "system instructions" to ensure the AI outputs strict code without conversational filler.

* **Modularity**: The project separates concerns strictly—Lexing, Parsing, and Interpreting are in isolated classes, adhering to the Single Responsibility Principle.
