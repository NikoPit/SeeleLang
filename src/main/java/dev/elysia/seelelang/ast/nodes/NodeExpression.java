package dev.elysia.seelelang.ast.nodes;

import dev.elysia.seelelang.ast.Node;
import dev.elysia.seelelang.lexer.Token;

public class NodeExpression extends Node {
    private final Token number;

    public NodeExpression(Token number) {
        this.number = number;
    }

    public Token getNumber() {
        return number;
    }
}
