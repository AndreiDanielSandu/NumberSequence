package reuse.strategy;

import java.util.Iterator;

public class Sequence implements Iterable<Integer> {

    private final SequenceStrategy strategy;

    public Sequence(SequenceStrategy strategy) {
        this.strategy = strategy;
    }

    public int term(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Not defined for indices < 0");
        }
        return strategy.calculate(i);
    }

    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            private int index = 0;
            public boolean hasNext() { return true; }
            public Integer next() { return term(index++); }
        };
    }
}
