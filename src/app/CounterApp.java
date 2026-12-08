package app;

import counters.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
Główna klasa aplikacji okienkowej obsługującej różne typy liczników.

Aplikacja umożliwia zwiększanie i resetowanie wartości licznika,
wybór jego rodzaju oraz wyświetlanie aktualnej wartości
za pomocą etykiety i paska postępu.

Klasa implementuje interfejs ActionListener z biblioteki Java,
aby obsługiwać zdarzenia generowane przez przyciski.
Implementuje również własny interfejs CounterListener,
dzięki któremu odbiera powiadomienia o zmianach wartości liczników
i aktualizuje interfejs graficzny.
*/

public class CounterApp implements ActionListener, CounterListener {

    // Główne okno aplikacji.
    private final JFrame frame = new JFrame("Licznik");

    // Przycisk zwiększający wartość wybranego licznika.
    private final JButton button = new JButton("Kliknij!");

    // Etykieta wyświetlająca aktualną wartość licznika.
    private final JLabel label = new JLabel("0");

    // Pasek postępu prezentujący wartość licznika w zakresie 0–20.
    private final JProgressBar progressBar = new JProgressBar(0, 20);

    // Przycisk przywracający licznik do wartości początkowej.
    private final JButton reset = new JButton("Reset");

    // Lista dostępnych liczników i ich wariantów.
    // Oprócz podstawowych liczników dostępne są również
    // wersje z dodatkowymi funkcjonalnościami (Beeping, Ticking).
    private final JComboBox<Counter> counters = new JComboBox<>(
            new CounterListModel(new Counter[]{
                    new SimpleCounter(),
                    new DoubleCounter(),
                    new OverflowCounter(),
                    new Beeping(new SimpleCounter()),
                    new Beeping(new DoubleCounter()),
                    new Beeping(new OverflowCounter()),
                    new Ticking(new SimpleCounter()),
                    new Ticking(new DoubleCounter()),
                    new Ticking(new OverflowCounter()),
            })
    );

    public static void main(String[] args) {
        new CounterApp().run();
    }

    // Inicjalizacja interfejsu graficznego i konfiguracja obsługi zdarzeń.
    void run() {
        frame.setLayout(new FlowLayout());
        frame.add(button);
        frame.add(label);
        frame.add(progressBar);
        frame.add(counters);
        frame.add(reset);

        button.addActionListener(this);
        reset.addActionListener(this);

        // Rejestrowanie aplikacji jako słuchacza każdego licznika.
        for (int i = 0; i < counters.getItemCount(); i++) {
            counters.getItemAt(i).addListener(this);
        }

        // Aktualizacja widoku po wybraniu innego licznika.
        counters.addActionListener(e -> {
            Counter selected = (Counter) counters.getSelectedItem();
            if (selected != null) {
                updateView(selected);
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    // Aktualizacja etykiety i paska postępu.
    private void updateView(Counter selectedCounter) {
        int value = selectedCounter.currentValue();
        label.setText(Integer.toString(value));
        progressBar.setValue(value);
        frame.pack();
    }

    // Aktualizacja widoku po otrzymaniu informacji o zmianie licznika.
    @Override
    public void counterChanged(Counter source) {
        if (source == counters.getSelectedItem()) {
            updateView(source);
        }
    }

    // Obsługa zdarzeń generowanych przez przyciski aplikacji.
    @Override
    public void actionPerformed(ActionEvent e) {
        Counter counter = (Counter) counters.getSelectedItem();

        // Sprawdzenie, czy wybrano licznik.
        if (counter == null) {
            return;
        }

        // Obsługa kliknięcia przycisku.
        if (e.getSource() == button) {
            counter.increase();
        } else if (e.getSource() == reset) {
            counter.reset();
        }
    }
}
