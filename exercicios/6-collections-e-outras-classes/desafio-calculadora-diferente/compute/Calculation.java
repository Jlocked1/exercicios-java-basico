package compute;

@FunctionalInterface
public interface Calculation {

    long exec(long... numbers);
}
