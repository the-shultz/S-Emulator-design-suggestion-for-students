package mta.semulator.logic.instruction;

import mta.semulator.logic.api.InstructionData;
import mta.semulator.logic.api.SInstruction;

public abstract class AbstractInstruction implements SInstruction {

    private final InstructionData instructionData;

    public AbstractInstruction(InstructionData instructionData) {
        this.instructionData = instructionData;
    }

    @Override
    public String getName() {
        return instructionData.getName();
    }

    @Override
    public int cycles() {
        return instructionData.getCycles();
    }
}
