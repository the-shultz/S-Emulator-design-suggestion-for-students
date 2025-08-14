package mta.semulator.logic.instruction;

import mta.semulator.logic.api.InstructionData;
import mta.semulator.logic.label.Label;
import mta.semulator.logic.variable.Variable;

public class DecreaseInstruction extends AbstractInstruction {

    public DecreaseInstruction(Variable variable) {
        super(InstructionData.DECREASE, variable);
    }

    public DecreaseInstruction(Variable variable, Label label) {
        super(InstructionData.DECREASE, variable, label);
    }

    @Override
    public void execute() {

    }

}