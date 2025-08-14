package mta.semulator.logic.instruction;

import mta.semulator.logic.label.Label;
import mta.semulator.logic.variable.Variable;

public interface SInstruction {

    String getName();
    void execute();
    int cycles();
    Label getLabel();
    Variable getVariable();
}
