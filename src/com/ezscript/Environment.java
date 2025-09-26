package com.ezscript;

import java.util.HashMap;
import java.util.Map;

class Environment {
    final Environment enclosing;
    private final Map<String, Object> values = new HashMap<>();

    // Constructor for the global scope
    Environment() {
        enclosing = null;
    }

    // Constructor for local scopes
    Environment(Environment enclosing) {
        this.enclosing = enclosing;
    }

    // Define a new variable in the current scope.
    void define(String name, Object value) {
        values.put(name, value);
    }

    // Get a variable's value.
    Object get(Token name) {
        if (values.containsKey(name.lexeme)) {
            return values.get(name.lexeme);
        }

        // If not in this scope, try the outer/enclosing scope.
        if (enclosing != null) return enclosing.get(name);

        throw new RuntimeError(name, "Undefined variable '" + name.lexeme + "'.");
    }

    // Assign a new value to an EXISTING variable.
    void assign(Token name, Object value) {
        if (values.containsKey(name.lexeme)) {
            values.put(name.lexeme, value);
            return;
        }

        // If not in this scope, try the outer/enclosing scope.
        if (enclosing != null) {
            enclosing.assign(name, value);
            return;
        }

        throw new RuntimeError(name, "Undefined variable '" + name.lexeme + "'.");
    }
}
