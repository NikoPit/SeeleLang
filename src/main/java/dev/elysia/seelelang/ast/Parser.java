package dev.elysia.seelelang.ast;

import dev.elysia.seelelang.CompileException;
import dev.elysia.seelelang.ast.nodes.*;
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
            return new NodeExprNumber(consume());
        } else if (peek().getType() == TokenType.IDENTIFIER) {
            return new NodeExprIdentifier(consume());
        } else throw new RuntimeException();
    }

    private NodeStatement parseStatement() {
        if (peek().getType() == TokenType.EXIT) {
            consume();
            NodeExpression nodeExpr = parseExpression();

            if (peek().getType() != TokenType.SEMICOLON) {
                throw new CompileException("Expected ;");
            } else consume();

            return new NodeExit(nodeExpr);
        } else if (peek().getType() == TokenType.VAR) {
            if (peek(1).getType() != TokenType.IDENTIFIER) throw new CompileException("Expected identifier");
            if (peek(2).getType() != TokenType.EQUAL) throw new CompileException("Expected =");
            if (peek(4).getType() != TokenType.SEMICOLON) throw new CompileException("Expected ;");

            consume();
            Token identifier = consume();
            consume();
            NodeExpression expr = parseExpression();
            consume();

            return new NodeVar(identifier, expr);
        } else throw new CompileException("Expected exit statement");
    }

    public NodeProgram parse() {
        NodeProgram rootNode = new NodeProgram();

        // loops through everything until theres nothing left
        while (peek() != null) {
            rootNode.getStatements().add(parseStatement());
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
        return peek(0);
    }

    private Token peek(int offset) {
        if (index >= tokens.size()) {
            return null; // Return null character if at end of input
        }
        return tokens.get(index + offset);
    }
}
