package dev.elysia.seelelang.codegen;

public class VariableData {
    private final int stackIndex;

    public VariableData(int stackIndex) {
        this.stackIndex = stackIndex;
    }

    public int getStackIndex() {
        return stackIndex;
    }
}
