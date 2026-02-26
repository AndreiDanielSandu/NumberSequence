package reuse.strategy;

public class FibonacciStrategy implements SequenceStrategy {
    @Override
    public int calculate(int i) {
        if (i < 2) return 1;
        return calculate(i - 1) + calculate(i - 2);
    }
}
