package dev.elysia.seelelang.lexer;

public enum TokenType {
    EXIT(true), INTEGER(false), SEMICOLON(false);

    private final boolean isWord;

    TokenType(boolean isWord) {
        this.isWord = isWord;
    }

    public boolean isWord() {
        return isWord;
    }

    public static TokenType fromString(String string) {
        for (TokenType value : values()) {
            if (value.isWord() && value.name().equalsIgnoreCase(string)) {
                return value;
            }
        }
        return null;
    }
}

