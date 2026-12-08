package counters;

import java.util.ArrayList;
import java.util.List;

abstract class AbstractCounter implements Counter {

    int counterValue = 0;

    private final List<CounterListener> listeners = new ArrayList<>();

    @Override
    public void addListener(CounterListener listener) {
        listeners.add(listener);
    }

    // Konkretne liczniki definiują sposób zwiększania wartości
    protected abstract void step();

    // Powiadamia wszystkich zarejestrowanych słuchaczy
    private void notifyListeners() {
        for (CounterListener listener : listeners) {
            listener.counterChanged(this);
        }
    }

    // Metoda szablonowa – określa kolejność wykonywanych operacji
    @Override
    public final void increase() {
        step();
        notifyListeners();
    }

    @Override
    public int currentValue() {
        return counterValue;
    }

    @Override
    public void reset() {
        counterValue = 0;
        notifyListeners();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": " + currentValue();
    }
}
