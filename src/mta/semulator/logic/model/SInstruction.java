package mta.semulator.logic.model;

public interface SInstruction {

    String getName();
    void execute();
    int cycles();

}
