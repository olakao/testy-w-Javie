package counters.test;

import counters.OverflowCounter;
import org.junit.Assert;
import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertEquals;

public class TestOverflowCounter {
    @Test
    void shouldStartAtZero() {
        Assert.assertEquals(0, new OverflowCounter().currentValue());
    }

    @Test
    void shouldIncreaseValue() {
        OverflowCounter increase = new OverflowCounter();
        increase.increase();
        assertEquals(1, increase.currentValue());
    }

    @Test
    void shouldReachTen() {
        OverflowCounter ten = new OverflowCounter();

        for (int i = 1; i <=10; i++) {
            ten.increase();
        }

        assertEquals(10, ten.currentValue());
    }

    @Test
    void shouldResetAtTen() {
        OverflowCounter reset = new OverflowCounter();

        for (int i = 1; i<=11; i++) {
            reset.reset();
        }
    }
}
