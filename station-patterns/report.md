# Лабораторная работа № 11. Шаблоны проектирования на готовом коде

Выполнил: Курьянович В.А., группа СИ-41, вариант 13.

## Этап 2. Поиск шаблонов

### 1. Singleton (Одиночка)

**Классы:** `Config`

**Фрагмент кода:**
```java
private static Config instance;
private Config() { ... }
public static synchronized Config getInstance() {
    if (instance == null) instance = new Config();
    return instance;
}
```

**Признак:** закрытый (`private`) конструктор и статический метод `getInstance()`, который возвращает единственный экземпляр класса.

**Зачем нужен:** общие настройки программы (название отделения, формат отчёта по умолчанию) должны существовать в одном экземпляре и быть доступны из любой точки кода.

---

### 2. Factory (Фабрика)

**Классы:** `StationFactory`, `Station`, `PassengerStation`, `FreightStation`, `StationType`

**Фрагмент кода:**
```java
public Station create(StationType type, String name, int tracks) {
    return switch (type) {
        case PASSENGER -> new PassengerStation(name, tracks);
        case FREIGHT -> new FreightStation(name, tracks);
    };
}
```

**Признак:** отдельный класс-фабрика с методом `create(...)`, который по параметру (типу) выбирает и создаёт конкретный подкласс. Вызывающий код не знает, какой именно класс создаётся.

**Зачем нужен:** скрывает от вызывающего кода конкретные классы станций и логику выбора; при добавлении нового типа станции меняется только фабрика.

---

### 3. Observer (Наблюдатель)

**Классы:** `StationRegistry` (издатель), `StationListener` (подписчик)

**Фрагмент кода:**
```java
public interface StationListener {
    void onStationAdded(Station station);
}
// в StationRegistry:
public void addListener(StationListener listener) { listeners.add(listener); }
public void addStation(Station station) {
    stations.add(station);
    for (StationListener listener : listeners) listener.onStationAdded(station);
}
```

**Признак:** интерфейс-подписчик с одним методом, список подписчиков в издателе и рассылка уведомлений при изменении состояния (`addStation`).

**Зачем нужен:** при добавлении станции в реестр автоматически уведомляются все подписчики (например, логгер в `Main`), без жёсткой связи реестра с конкретными получателями.

---

### 4. Strategy (Стратегия)

**Классы:** `TariffStrategy`, `StandardTariff`, `DiscountTariff`

**Фрагмент кода:**
```java
public interface TariffStrategy {
    double calculate(Station station, int wagons);
}
public class DiscountTariff implements TariffStrategy {
    public double calculate(Station station, int wagons) {
        return BASE_RATE * wagons * station.getTracks() * DISCOUNT;
    }
}
```

**Признак:** интерфейс с одним методом и несколько его реализаций, которые подменяют друг друга без изменения вызывающего кода.

**Зачем нужен:** позволяет менять способ расчёта тарифа (стандартный/со скидкой) и добавлять новые тарифы, не трогая код, который их вызывает.