package mta.semulator.logic.api;

public interface SInstruction {

    String getName();
    void execute();
    int cycles();

}
