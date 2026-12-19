package compute;

import java.util.stream.LongStream;

public enum Operation {

    ADD(n -> LongStream.of(n).reduce(0, (a, b) -> a+b), "+"),

    SUB(n -> LongStream.of(n).reduce((a, b) -> a - b).orElse(0), "-");

    private final Calculation calc;

    private final String operationSymbol;

    Operation(Calculation calc, String opSymbol) {
        this.calc = calc;
        this.operationSymbol = opSymbol;
    }

    public Calculation getCalculation() {
        return calc;
    }

    public String getSymbol() {
        return operationSymbol;
    }
}
