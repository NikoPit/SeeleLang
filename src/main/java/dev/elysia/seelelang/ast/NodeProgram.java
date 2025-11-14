package dev.elysia.seelelang.ast;

import java.util.ArrayList;
import java.util.List;

public class NodeProgram {
    private final List<NodeStatement> statements = new ArrayList<>();

    public List<NodeStatement> getStatements() {
        return statements;
    }
}
