package dev.elysia.seelelang.ast;

import dev.elysia.seelelang.codegen.Generator;

public interface NodeStatement extends Node {
    void generate(Generator generator);
}
