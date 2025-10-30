package dev.elysia.seelelang.codegen;

import dev.elysia.seelelang.ast.AST;

public class Generator {
    private final AST ast;

    public Generator(AST ast) {
        this.ast = ast;
    }

    public String generate() {
        StringBuilder assembly = new StringBuilder();
        assembly.append("global _start\n");
        assembly.append("_start:\n");
        assembly.append("    mov rax, 60\n");
        assembly.append("    mov rdi, ").append(ast.getExpression().getNumber().getValue()).append("\n");
        assembly.append("   syscall");
        return assembly.toString();
    }

    public AST getAst() {
        return ast;
    }
}
