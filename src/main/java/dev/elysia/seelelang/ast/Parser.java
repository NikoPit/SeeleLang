package dev.elysia.seelelang.ast;

import dev.elysia.seelelang.ast.nodes.NodeExpression;
import dev.elysia.seelelang.lexer.Token;
import dev.elysia.seelelang.lexer.TokenType;

import java.util.List;

public class Parser {
    private final List<Token> tokens;
    private int index;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    private NodeExpression parseExpression() {
        if (peek().getType() == TokenType.INTEGER) {
            return new NodeExpression(consume());
        } else throw new RuntimeException();
    }

    public NodeProgram parse() {
        NodeProgram rootNode = null;

        // loops through everything until theres nothing left
        while (peek() != null) {
            if (peek().getType() == TokenType.EXIT) {
                consume();
                rootNode = new NodeProgram(parseExpression());

                if (peek() != null && peek().getType() == TokenType.SEMICOLON) {
                    consume();
                } else {
                    throw new RuntimeException("Expected semicolon");
                }
            }
        }

        index = 0;
        return rootNode;
    }

    private Token consume() {
        if (index >= tokens.size()) {
            throw new IndexOutOfBoundsException("No more characters to consume");
        }
        return tokens.get(index++);
    }

    private Token peek() {
        if (index >= tokens.size()) {
            return null; // Return null character if at end of input
        }
        return tokens.get(index);
    }
}
