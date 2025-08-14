package mta.semulator;

import mta.semulator.logic.api.SInstruction;
import mta.semulator.logic.instruction.DecreaseInstruction;
import mta.semulator.logic.instruction.IncreaseInstruction;
import mta.semulator.logic.instruction.NoOpInstruction;
import mta.semulator.logic.label.LabelImpl;

public class Main {

    public static void main(String[] args) {
        SInstruction increase = new IncreaseInstruction(new LabelImpl(1));
        SInstruction decrease = new DecreaseInstruction();
        SInstruction noop = new NoOpInstruction();

    }
}
