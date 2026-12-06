package counters.test;

import static org.junit.Assert.assertEquals;
import counters.SimpleCounter;
import org.junit.jupiter.api.Test;

public class TestSimpleCounter {
    @Test
    void startsAtZero() {
        assertEquals(0, new SimpleCounter().currentValue());
    }

    @Test
    void po3Wywolaniach() {
        SimpleCounter trzy = new SimpleCounter();

        trzy.increase();
        trzy.increase();
        trzy.increase();

        assertEquals(3, trzy.currentValue());
    }

    @Test
    void reset() {
        SimpleCounter reset = new SimpleCounter();

        reset.increase();
        reset.increase();
        reset.reset();

        assertEquals(0, reset.currentValue());
    }
}
