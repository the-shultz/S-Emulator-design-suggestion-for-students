package mta.semulator.logic.impl;

import mta.semulator.logic.model.SInstruction;

public class IncreaseInstruction implements SInstruction {

    private final String name;
    private final int cycles;

    public IncreaseInstruction() {
        this.name = "Increase";
        this.cycles = 1;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void execute() {

    }

    @Override
    public int cycles() {
        return cycles;
    }
}
