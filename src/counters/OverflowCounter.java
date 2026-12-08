package counters;

public class OverflowCounter extends AbstractCounter {
    protected void step() {
        if(counterValue == 10) {
            counterValue = 0;
        } else {
            ++counterValue;
        }
    }
}
