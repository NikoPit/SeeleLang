package dev.elysia.seelelang.ast.nodes;

import dev.elysia.seelelang.ast.NodeExpression;
import dev.elysia.seelelang.ast.NodeStatement;
import dev.elysia.seelelang.codegen.Generator;

public class NodeExit implements NodeStatement {
    private final NodeExpression expression;

    public NodeExit(NodeExpression expression) {
        this.expression = expression;
    }

    public NodeExpression getExpression() {
        return expression;
    }

    @Override
    public void generate(Generator generator) {
        generator.getOutput().append("    mov rax, 60\n");
        getExpression().moveToReg(generator, "rdi");
        generator.getOutput().append("   syscall\n");
    }
}
