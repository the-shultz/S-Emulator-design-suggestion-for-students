package mta.semulator.logic.instruction;

import mta.semulator.logic.api.InstructionData;
import mta.semulator.logic.label.Label;

public class IncreaseInstruction extends AbstractInstruction {

    public IncreaseInstruction() {
        super(InstructionData.INCREASE);
    }

    public IncreaseInstruction(Label label) {
        super(InstructionData.INCREASE, label);
    }

    @Override
    public void execute() {

    }

}