package mta.semulator;

import mta.semulator.logic.api.SInstruction;
import mta.semulator.logic.instruction.DecreaseInstruction;
import mta.semulator.logic.instruction.IncreaseInstruction;
import mta.semulator.logic.instruction.NoOpInstruction;

public class Main {

    public static void main(String[] args) {
        SInstruction increase = new IncreaseInstruction();
        SInstruction decrease = new DecreaseInstruction();
        SInstruction noop = new NoOpInstruction();

    }
}
