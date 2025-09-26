// src/com/ezscript/EZScript.java

package com.ezscript;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class EZScript {
    // Keep a single instance of the interpreter.
    private static final Interpreter interpreter = new Interpreter();

    // Error flags to manage program state.
    static boolean hadError = false;
    static boolean hadRuntimeError = false;

    /**
     * The main entry point for the EZScript interpreter.
     */
    public static void main(String[] args) throws IOException {
        if (args.length > 1) {
            System.out.println("Usage: ezscript [script]");
            System.exit(64); // Exit code for incorrect command-line usage
        } else if (args.length == 1) {
            runFile(args[0]);
        } else {
            runPrompt();
        }
    }

    /**
     * Executes an EZScript file.
     * @param path The path to the script file.
     */
    private static void runFile(String path) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        run(new String(bytes, Charset.defaultCharset()));

        // Exit with an error code if there was a syntax or runtime error.
        if (hadError) System.exit(65);
        if (hadRuntimeError) System.exit(70);
    }

    /**
     * Starts the interactive REPL (Read-Eval-Print Loop).
     */
    private static void runPrompt() throws IOException {
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        for (;;) { // Infinite loop
            System.out.print("> ");
            String line = reader.readLine();
            if (line == null) break; // User pressed Ctrl+D
            run(line);

            // Reset the error flag in interactive mode so the session can continue.
            hadError = false;
        }
    }

    /**
     * The core pipeline: runs the scanner, parser, and interpreter.
     * @param source The raw source code string.
     */
    private static void run(String source) {
        Scanner scanner = new Scanner(source);
        List<Token> tokens = scanner.scanTokens();
        Parser parser = new Parser(tokens);
        List<Stmt> statements = parser.parse();

        // If the parser found syntax errors, stop before interpreting.
        if (hadError) return;

        // Run the interpreter.
        interpreter.interpret(statements);
    }

    // --- Error Reporting Methods ---

    /**
     * Reports a syntax error at a specific line.
     */
    static void error(int line, String message) {
        report(line, "", message);
    }

    /**
     * Helper to print the error message to stderr.
     */
    private static void report(int line, String where, String message) {
        System.err.println("[line " + line + "] Error" + where + ": " + message);
        hadError = true;
    }

    /**
     * Reports a syntax error at a specific token (used by the parser).
     */
    static void error(Token token, String message) {
        if (token.type == TokenType.EOF) {
            report(token.line, " at end", message);
        } else {
            report(token.line, " at '" + token.lexeme + "'", message);
        }
    }

    /**
     * Reports a runtime error (used by the interpreter).
     */
    static void runtimeError(RuntimeError error) {
        System.err.println(error.getMessage() + "\n[line " + error.token.line + "]");
        hadRuntimeError = true;
    }
}