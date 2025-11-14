package dev.elysia.seelelang.ast;

import dev.elysia.seelelang.codegen.Generator;

public interface NodeExpression extends Node {
    default int getResult() {
        throw new RuntimeException("Not implemented");
    }

    default void moveToReg(Generator generator, String register) {
        generator.getOutput().append("mov ").append(register).append(", ").append(getResult()).append("\n");
    }
}
