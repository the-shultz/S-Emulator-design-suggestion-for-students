package mta.semulator;

import mta.semulator.logic.instruction.SInstruction;
import mta.semulator.logic.instruction.DecreaseInstruction;
import mta.semulator.logic.instruction.IncreaseInstruction;
import mta.semulator.logic.instruction.JumpNotZeroInstruction;
import mta.semulator.logic.instruction.NoOpInstruction;
import mta.semulator.logic.label.LabelImpl;
import mta.semulator.logic.program.SProgram;
import mta.semulator.logic.program.SProgramImpl;
import mta.semulator.logic.variable.Variable;
import mta.semulator.logic.variable.VariableImpl;
import mta.semulator.logic.variable.VariableType;

public class Main {

    public static void main(String[] args) {

        Variable x1 = new VariableImpl(VariableType.INPUT, 1);
        Variable z1 = new VariableImpl(VariableType.WORK, 1);

        LabelImpl l1 = new LabelImpl(1);
        LabelImpl l2 = new LabelImpl(1);

        SInstruction increase = new IncreaseInstruction(x1, l1);
        SInstruction decrease = new DecreaseInstruction(z1, l2);
        SInstruction noop = new NoOpInstruction(Variable.RESULT);
        SInstruction jnz = new JumpNotZeroInstruction(x1, l2);

        SProgram p = new SProgramImpl("test");
        p.addInstruction(increase);
        p.addInstruction(increase);
        p.addInstruction(decrease);
        p.addInstruction(jnz);

    }
}
