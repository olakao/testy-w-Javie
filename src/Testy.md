# Testy i wyjątki
Testy przeprowadzono na programie "Licznik".

## Licznik

Aplikacja okienkowa napisana w języku Java z wykorzystaniem biblioteki Swing. Umożliwia obsługę różnych typów liczników, zwiększanie i resetowanie ich wartości oraz wyświetlanie aktualnego stanu za pomocą etykiety i paska postępu.

### Funkcjonalności

- Wybór różnych typów liczników.
- Zwiększanie i resetowanie wartości licznika.
- Wyświetlanie aktualnej wartości.
- Wizualizacja wartości za pomocą paska postępu.
- Dodatkowe funkcjonalności w postaci sygnałów dźwiękowych i tykania.

### Dostępne liczniki

- `SimpleCounter` – podstawowy licznik.
- `DoubleCounter` – licznik zwiększający wartość dwukrotnie.
- `OverflowCounter` – licznik z obsługą przepełnienia.
- `Beeping` – dekorator dodający sygnał dźwiękowy.
- `Ticking` – dekorator dodający efekt tykania.

### Technologie i wzorce projektowe

- Java
- Java Swing
- Observer
- Decorator
- Template Method

### Uruchomienie

Aby uruchomić aplikację, należy uruchomić metodę `main()` w klasie `CounterApp`.

## Testy Simple Counter

Przeprowadzono trzy testy Licznika 'SimpleCounter'
```java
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
```
Testy sprawdzają:

- Czy nowo powstały licznik wskazuje wartość `0`.
- Czy po trzech wywołaniach `increase()` licznik wskazuje 3.
- Czy po `reset()` licznik znowu wskazuje 0.

Wszystkie testy przeszły pomyślnie.

Następnie celowo zepsuto metodę `step()` w klasie `SimpleCounter`, 
żeby zwiększała licznik o 2.

Pojawił się następujący błąd:
![błąd](1.png)


### Eksperyment: zamiana kolejności argumentów `assertEquals()`

#### Standardowa kolejność argumentów

Metoda `assertEquals()` przyjmuje dwa argumenty:

```java
assertEquals(expected, actual);
```

- `expected` – wartość oczekiwana,
- `actual` – wartość rzeczywista zwrócona przez testowany kod.

#### 2. Zamiana kolejności argumentów

W eksperymencie zamieniono argumenty miejscami:

```java
assertEquals(trzy.currentValue(), 3);
```

Test nadal sprawdza równość obu wartości, jednak w przypadku niepowodzenia zmienia się komunikat błędu.


```text
Expected :6
Actual   :3
```

#### Dlaczego kolejność ma znaczenie?

Równość matematyczna jest symetryczna, jednak metoda `assertEquals()` rozróżnia pierwszy i drugi argument.

- Pierwszy argument to wartość oczekiwana (`expected`).
- Drugi argument to wartość rzeczywista (`actual`).

Zamiana argumentów nie zmienia wyniku samego porównania, ale zmienia interpretację wartości prezentowanych w komunikacie błędu.

#### Wnioski

- Zamiana argumentów `assertEquals()` nie zmienia wyniku porównania.
- Kolejność argumentów wpływa na treść komunikatu o błędzie.
- Prawidłowa kolejność ułatwia analizowanie wyników testów i identyfikowanie błędów.

**Dobra praktyka:** Zawsze stosować zapis `assertEquals(expected, actual)`, czyli najpierw podawać wartość oczekiwaną, a następnie rzeczywistą.

### Modyfikatory dostępu a dostęp w obrębie pakietu i poza nim

Klasy `AbstractCounter` i `SimpleCounter` znajdują się w pakiecie `counters`. Klasa `AbstractCounter` oraz pole `counter` nie mają określonego modyfikatora dostępu, dlatego są dostępne w obrębie tego pakietu. Lista `listeners` ma modyfikator `private`, więc można się do niej odwoływać wyłącznie wewnątrz klasy `AbstractCounter`. Metody `step()` i `notifyListeners()` mają modyfikator `protected`, który umożliwia dostęp do nich w obrębie pakietu oraz w klasach dziedziczących.

Testy korzystają z publicznej klasy `SimpleCounter` i jej publicznych metod. Nie odwołują się bezpośrednio do pola `counter` ani do klasy `AbstractCounter`. Mogłyby więc znajdować się w innym pakiecie i nadal się kompilować.


### Testowanie działania klasy

Testy powinny sprawdzać, czy klasa działa poprawnie z punktu widzenia użytkownika, czyli czy jej publiczne metody wykonują to, co powinny. W przypadku licznika sprawdzamy na przykład, czy `increase()` zwiększa wartość, a `reset()` ją zeruje.

Nie powinniśmy sprawdzać bezpośrednio pola `counter`, ponieważ jest ono szczegółem wewnętrznej implementacji klasy.

Dzięki temu możemy w przyszłości zmienić sposób działania klasy, np. zmienić nazwę pola `counter` na `value`, bez konieczności poprawiania testów. Testy sprawdzające publiczne metody nadal będą działać, ponieważ sposób korzystania z licznika się nie zmieni. Natomiast testy odwołujące się bezpośrednio do pola `counter` przestałyby działać.


## Plan testów klasy OverflowCounter

Zamierzam sprawdzić następujące przypadki:

1. **Wartość początkowa** – sprawdzę, czy nowy licznik ma wartość `0`.
2. **Zwiększanie wartości** – sprawdzę, czy wywołanie `increase()` zwiększa wartość o `1`.
3. **Osiągnięcie wartości 10** – sprawdzę, czy licznik może osiągnąć wartość `10`.
4. **Przepełnienie licznika** – sprawdzę, czy po osiągnięciu wartości `10` kolejne wywołanie `increase()` zeruje licznik.

Wybrałam te przypadki, ponieważ pozwalają sprawdzić podstawowe działanie licznika oraz jego przepełnienie.

```java
public class TestOverflowCounter {
    @Test
    void shouldStartAtZero() {
        assertEquals(0, new OverflowCounter().currentValue());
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
```

W sytuacji, gdy ktoś by próbował zmienić metodę `increase()` na następujące sposoby:
```java
// wersja A
void step() { counter = (counter + 1) % 9; }

// wersja B
void step() {
    if (counter <= 9) {
        ++counter;
    } else {
        counter = 0;
    }
}

// wersja C
void step() { counter = (counter + 1) % 10; }
```
Testy nie przeszłyby pomyślnie.


