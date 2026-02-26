package reuse.strategy;

import org.junit.Test;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.fail;

public abstract class BaseSequenceTest {

    protected abstract Sequence getSequence();

    @Test
    public void isUndefinedForNegativeIndices() {
        try {
            getSequence().term(-1);
            fail("should have thrown exception");
        } catch (IllegalArgumentException e) {
            assertThat(e.getMessage(), containsString("Not defined for indices < 0"));
        }
    }
}