package mta.semulator.logic.impl;

import mta.semulator.logic.model.SInstruction;

public class DecreaseInstruction implements SInstruction {

    private final String name;
    private final int cycles;

    public DecreaseInstruction() {
        this.name = "Decrease";
        this.cycles = 3;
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
