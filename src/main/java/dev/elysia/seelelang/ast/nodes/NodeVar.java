package dev.elysia.seelelang.ast.nodes;

import dev.elysia.seelelang.CompileException;
import dev.elysia.seelelang.ast.NodeExpression;
import dev.elysia.seelelang.ast.NodeStatement;
import dev.elysia.seelelang.codegen.Generator;
import dev.elysia.seelelang.lexer.Token;

public class NodeVar implements NodeStatement {
    private final Token identifier;
    private final NodeExpression value;

    public NodeVar(Token identifier, NodeExpression value) {
        this.identifier = identifier;
        this.value = value;
    }

    public NodeExpression getValue() {
        return value;
    }

    public Token getIdentifier() {
        return identifier;
    }

    @Override
    public void generate(Generator generator) {
        generator.addVariable(identifier.getValue(), value);
    }
}
