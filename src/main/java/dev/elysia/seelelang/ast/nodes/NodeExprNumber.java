package dev.elysia.seelelang.ast.nodes;

import dev.elysia.seelelang.ast.NodeExpression;
import dev.elysia.seelelang.lexer.Token;

public class NodeExprNumber implements NodeExpression {
    private final Token number;

    public NodeExprNumber(Token number) {
        this.number = number;
    }

    public Token getNumber() {
        return number;
    }

    @Override
    public int getResult() {
        return Integer.parseInt(getNumber().getValue());
    }
}
