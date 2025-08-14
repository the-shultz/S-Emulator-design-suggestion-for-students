package mta.semulator.logic.api;

import mta.semulator.logic.label.Label;

public interface SInstruction {

    String getName();
    void execute();
    int cycles();
    Label getLabel();
}
