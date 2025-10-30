package dev.elysia.seelelang.ast.nodes;

import dev.elysia.seelelang.ast.Node;

public class NodeExit extends Node {
    private final NodeExpression expression;

    public NodeExit(NodeExpression expression) {
        this.expression = expression;
    }

    public NodeExpression getExpression() {
        return expression;
    }
}
