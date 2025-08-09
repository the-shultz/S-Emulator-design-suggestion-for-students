package mta.semulator.logic.instruction;

public class NoOpInstruction extends AbstractInstruction {


    public NoOpInstruction() {
        super("NoOp", 0);
    }

    @Override
    public void execute() {

    }
}
