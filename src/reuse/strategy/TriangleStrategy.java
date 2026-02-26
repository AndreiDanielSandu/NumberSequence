package reuse.strategy;

public class TriangleStrategy implements SequenceStrategy {
    @Override
    public int calculate(int i) {
        return (i + 1) * (i + 2) / 2;
    }
}