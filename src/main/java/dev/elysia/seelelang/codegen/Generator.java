package dev.elysia.seelelang.codegen;

import dev.elysia.seelelang.ast.NodeProgram;

public class Generator {
    private final NodeProgram nodeProgram;

    public Generator(NodeProgram nodeProgram) {
        this.nodeProgram = nodeProgram;
    }

    public String generate() {
        StringBuilder assembly = new StringBuilder();
        assembly.append("global _start\n");
        assembly.append("_start:\n");
        assembly.append("    mov rax, 60\n");
        assembly.append("    mov rdi, ").append(nodeProgram.getExpression().getNumber().getValue()).append("\n");
        assembly.append("   syscall");
        return assembly.toString();
    }

    public NodeProgram getAst() {
        return nodeProgram;
    }
}
