package dev.elysia.seelelang.ast;

import dev.elysia.seelelang.ast.nodes.NodeExit;
import dev.elysia.seelelang.ast.nodes.NodeExpression;

public class AST extends NodeExit {
    public AST(NodeExpression expression) {
        super(expression);
    }
}
