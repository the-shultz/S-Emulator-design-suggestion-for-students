package mta.semulator.logic.instruction;

import mta.semulator.logic.api.InstructionData;
import mta.semulator.logic.label.Label;

public class DecreaseInstruction extends AbstractInstruction {

    public DecreaseInstruction() {
        super(InstructionData.DECREASE);
    }

    public DecreaseInstruction(Label label) {
        super(InstructionData.DECREASE, label);
    }

    @Override
    public void execute() {

    }

}