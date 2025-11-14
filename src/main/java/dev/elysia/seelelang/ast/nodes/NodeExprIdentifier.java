package dev.elysia.seelelang.ast.nodes;

import dev.elysia.seelelang.CompileException;
import dev.elysia.seelelang.ast.NodeExpression;
import dev.elysia.seelelang.codegen.Generator;
import dev.elysia.seelelang.lexer.Token;

public class NodeExprIdentifier implements NodeExpression {
    private final Token identifier;

    public NodeExprIdentifier(Token identifier) {
        this.identifier = identifier;
    }

    public Token getIdentifier() {
        return identifier;
    }

    @Override
    public void moveToReg(Generator generator, String register) {
        if (!generator.getVariables().containsKey(identifier.getValue())) {
            throw new CompileException("Undeclared variable: " + identifier.getValue());
        }

        generator.push("[rsp + " + (generator.getStackSize() - generator.getVariables().get(identifier.getValue()).getStackIndex()) + "]");
    }
}
