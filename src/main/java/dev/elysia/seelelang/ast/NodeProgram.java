package dev.elysia.seelelang.ast;

import dev.elysia.seelelang.ast.nodes.NodeExit;
import dev.elysia.seelelang.ast.nodes.NodeExpression;

public class NodeProgram extends NodeExit {
    public NodeProgram(NodeExpression expression) {
        super(expression);
    }
}
