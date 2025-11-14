package dev.elysia.seelelang.codegen;

import dev.elysia.seelelang.CompileException;
import dev.elysia.seelelang.ast.NodeExpression;
import dev.elysia.seelelang.ast.NodeProgram;
import dev.elysia.seelelang.ast.NodeStatement;

import java.util.Map;

public class Generator {
    private final NodeProgram nodeProgram;
    private final StringBuilder output = new StringBuilder();
    private final Map<String, VariableData> variables = Map.of();
    private int stackSize;

    public Generator(NodeProgram nodeProgram) {
        this.nodeProgram = nodeProgram;
    }

    public String generate() {
        output.append("global _start\n");
        output.append("_start:\n");

        for (NodeStatement statement : nodeProgram.getStatements()) {
            statement.generate(this);
        }

        // exit by 0 by default (if you use exit earlier on the program the program will just exit)
        output.append("    mov rax, 60\n");
        output.append("    mov rdi, 0\n");
        output.append("   syscall");
        return output.toString();
    }

    public void push(String reg) {
        output.append("    push ").append(reg).append("\n");
        stackSize++;
    }

    public void pop(String reg) {
        output.append("    pop ").append(reg).append("\n");
        stackSize--;
    }

    public StringBuilder getOutput() {
        return output;
    }

    public void addVariable(String ident, NodeExpression expression) {
        if (getVariables().containsKey(ident)) {
            throw new CompileException("Variable already declared: " + ident);
        }

        variables.put(ident, new VariableData(stackSize));
        expression.moveToReg(this, "rax");
        push("rax");
    }

    public Map<String, VariableData> getVariables() {
        return variables;
    }

    public NodeProgram getAst() {
        return nodeProgram;
    }

    public int getStackSize() {
        return stackSize;
    }
}
