package com.ezscript;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class EZScript {
    // Keep the interpreter static so it remembers variables across commands
    private static final Interpreter interpreter = new Interpreter();

    static boolean hadError = false;
    static boolean hadRuntimeError = false;

    public static void main(String[] args) throws IOException {
        if (args.length > 1) {
            System.out.println("Usage: ezscript [script]");
            System.exit(64);
        } else if (args.length == 1) {
            runFile(args[0]);
        } else {
            // No file provided? Launch the Interactive Menu
            showMainMenu();
        }
    }

    /**
     * Displays the startup menu to choose the mode.
     */
    private static void showMainMenu() throws IOException {
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        System.out.println("=========================================");
        System.out.println("       Welcome to EZScript Shell         ");
        System.out.println("=========================================");
        System.out.println("Choose your mode:");
        System.out.println(" 1) Standard Mode (Type EZScript code directly)");
        System.out.println(" 2) AI Mode       (Type English, AI writes code)");
        System.out.print("\nEnter choice (1 or 2): ");

        String choice = reader.readLine();

        if (choice != null && choice.trim().equals("2")) {
            runAIPrompt(reader);
        } else {
            runStandardPrompt(reader);
        }
    }

    /**
     * MODE 1: Standard REPL
     */
    private static void runStandardPrompt(BufferedReader reader) throws IOException {
        System.out.println("\n--- Standard Mode (Type 'exit' to quit) ---");

        for (;;) {
            System.out.print("EZ> ");
            String line = reader.readLine();
            if (line == null || line.equalsIgnoreCase("exit")) break;

            run(line);
            hadError = false;
        }
    }

    /**
     * MODE 2: AI-Powered REPL
     */
    private static void runAIPrompt(BufferedReader reader) throws IOException {
        LLMClient ai = new LLMClient();
        System.out.println("\n--- AI Mode (Type 'exit' to quit) ---");

        for (;;) {
            System.out.print("User> ");
            String line = reader.readLine();
            if (line == null || line.equalsIgnoreCase("exit")) break;

            System.out.print("AI Thinking... ");

            // 1. Get Translation
            String ezScriptCode = ai.translate(line);
            System.out.println("\nGenerated: " + ezScriptCode);
            System.out.println("-------------------------");

            // 2. Run the generated code
            run(ezScriptCode);
            hadError = false;
        }
    }

    // --- Core Execution Pipeline (Unchanged) ---

    private static void runFile(String path) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        run(new String(bytes, Charset.defaultCharset()));
        if (hadError) System.exit(65);
        if (hadRuntimeError) System.exit(70);
    }

    private static void run(String source) {
        Scanner scanner = new Scanner(source);
        List<Token> tokens = scanner.scanTokens();

        Parser parser = new Parser(tokens);
        List<Stmt> statements = parser.parse();

        if (hadError) return;

        interpreter.interpret(statements);
    }

    // --- Error Reporting (Unchanged) ---

    static void error(int line, String message) {
        report(line, "", message);
    }

    private static void report(int line, String where, String message) {
        System.err.println("[line " + line + "] Error" + where + ": " + message);
        hadError = true;
    }

    static void error(Token token, String message) {
        if (token.type == TokenType.EOF) {
            report(token.line, " at end", message);
        } else {
            report(token.line, " at '" + token.lexeme + "'", message);
        }
    }

    static void runtimeError(RuntimeError error) {
        System.err.println(error.getMessage() + "\n[line " + error.token.line + "]");
        hadRuntimeError = true;
    }
}