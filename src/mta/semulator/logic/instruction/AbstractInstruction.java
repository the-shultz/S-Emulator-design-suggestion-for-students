package mta.semulator.logic.instruction;

import mta.semulator.logic.api.SInstruction;

public abstract class AbstractInstruction implements SInstruction {

    private final String name;
    private final int cycles;

    public AbstractInstruction(String name, int cycles) {
        this.name = name;
        this.cycles = cycles;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int cycles() {
        return cycles;
    }
}
