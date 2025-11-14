package dev.elysia.seelelang.lexer;

import java.util.ArrayList;
import java.util.List;

public class Lexer {
    private final String src;
    private int index;

    public Lexer(String src) {
        this.src = src;
    }

    public String getSrc() {
        return src;
    }

    public int getIndex() {
        return index;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (!peekString().isEmpty()) {
            skipWhitespace();

            if (Character.isDigit(peek())) {
                tokens.add(readNumber());
                continue;
            }

            tokens.add(readWord());
        }

        index = 0;
        return tokens;
    }

    private Token readWord() {
        StringBuilder buffer = new StringBuilder();

        buffer.append(consume());

        while (peek() != ' ' && peek() != ';' && peek() != '(' && peek() != ')' && peek() != ',' && !peekString().isEmpty()) {
            buffer.append(consume());
        }

        // words check
        TokenType tokenType = TokenType.fromString(buffer.toString());
        if (tokenType != null) {
            return new Token(tokenType, null);
        } else {
            return new Token(TokenType.IDENTIFIER,buffer.toString());
        }
    }

    private Token readNumber() {
        StringBuilder buffer = new StringBuilder();

        while (index < src.length() && Character.isDigit(peek())) {
            buffer.append(consume());
        }

        return new Token(TokenType.INTEGER, buffer.toString());
    }

    private void skipWhitespace() {
        while (Character.isWhitespace(peek())) {
            consume();
        }
    }

    public char consume() {
        if (index >= src.length()) {
            throw new IndexOutOfBoundsException("No more characters to consume");
        }
        return src.charAt(index++);
    }

    public char peek() {
        if (index >= src.length()) {
            return '\0'; // Return null character if at end of input
        }
        return src.charAt(index);
    }

    public String peekString() {
        return peek(1);
    }

    public String peek(int amount) {
        if (index >= src.length()) {
            return ""; // Return empty string if at end of input
        }
        int endIndex = Math.min(index + amount, src.length());
        return src.substring(index, endIndex);
    }
}
