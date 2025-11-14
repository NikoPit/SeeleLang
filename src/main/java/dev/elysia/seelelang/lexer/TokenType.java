package dev.elysia.seelelang.lexer;

public enum TokenType {
    EXIT("exit"),VAR("var"), EQUAL("="),
    INTEGER(null), SEMICOLON(";"),

    OPEN_PAREN("("), CLOSE_PAREN(")"),

    IDENTIFIER(null),;

    private final String word;

    TokenType(String word) {
        this.word = word;
    }

    public String getWord() {
        return word;
    }

    public static TokenType fromString(String word) {
        for (TokenType tokenType : TokenType.values()) {
            if (tokenType.word != null && tokenType.word.equals(word)) {
                return tokenType;
            }
        }
        return null;
    }
}

