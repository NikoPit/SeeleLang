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
        StringBuilder buffer = new StringBuilder();

        while (!peekString().isEmpty()) {
            if (Character.isAlphabetic(peek())) {
                buffer.append(consume());

                while (peek() != ' ' && peek() != ';') {
                    buffer.append(consume());
                }

                // words check
                TokenType tokenType = TokenType.fromString(buffer.toString());
                if (tokenType != null) {
                    tokens.add(new Token(tokenType, null));
                    buffer.delete(0, buffer.length());
                    continue;
                } else {
                    throw new RuntimeException();
                }
            } else if (Character.isDigit(peek())) {
                buffer.append(consume());

                while (Character.isDigit(peek())) {
                    buffer.append(consume());
                }

                tokens.add(new Token(TokenType.INTEGER, buffer.toString()));
                buffer.delete(0, buffer.length());
            } else if (peek() == ';') {
                tokens.add(new Token(TokenType.SEMICOLON, null));
                consume();
            } else if (peek() == ' ') {
                consume();
            } else if (peek() == '(') {
                consume();
                tokens.add(new Token(TokenType.OPEN_PAREN, null));
            } else if (peek() == ')')  {
                consume();
                tokens.add(new Token(TokenType.CLOSE_PAREN, null));
            } else {
                throw new RuntimeException("Unknown character at index " + index);
            }
        }

        index = 0;
        return tokens;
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
