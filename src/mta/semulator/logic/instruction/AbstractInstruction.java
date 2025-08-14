package mta.semulator.logic.instruction;

import mta.semulator.logic.api.InstructionData;
import mta.semulator.logic.api.SInstruction;
import mta.semulator.logic.label.FixedLabel;
import mta.semulator.logic.label.Label;

public abstract class AbstractInstruction implements SInstruction {

    private final InstructionData instructionData;
    private final Label label;

    public AbstractInstruction(InstructionData instructionData) {
        this(instructionData, FixedLabel.EMPTY);
    }

    public AbstractInstruction(InstructionData instructionData, Label label) {
        this.instructionData = instructionData;
        this.label = label;
    }

    @Override
    public String getName() {
        return instructionData.getName();
    }

    @Override
    public int cycles() {
        return instructionData.getCycles();
    }

    @Override
    public Label getLabel() {
        return label;
    }
}
