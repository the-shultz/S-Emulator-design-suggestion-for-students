package mta.semulator.logic.instruction;

import mta.semulator.logic.api.InstructionData;
import mta.semulator.logic.label.Label;
import mta.semulator.logic.variable.Variable;

public class JumpNotZeroInstruction extends AbstractInstruction{


    public JumpNotZeroInstruction(Variable variable) {
        super(InstructionData.JUMP_NOT_ZERO, variable);
    }

    public JumpNotZeroInstruction(Variable variable, Label label) {
        super(InstructionData.JUMP_NOT_ZERO, variable, label);
    }

    @Override
    public void execute() {

    }
}
