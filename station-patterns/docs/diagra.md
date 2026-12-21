# Диаграмма классов: Singleton и Strategy

Вариант 13. Шаблоны: Singleton, Strategy.

## Singleton — класс Config

```mermaid
classDiagram
    class Config {
        -static Config instance
        -String department
        -String defaultFormat
        -Config()
        +static Config getInstance() Config
        +String getDepartment() String
        +String getDefaultFormat() String
    }
    note for Config "Одиночка (Singleton)\nзакрытый конструктор\n+ статический getInstance()"
```

Роли:
- `Config` — **Одиночка (Singleton)**: гарантирует единственный экземпляр настроек.

## Strategy — тарифы

```mermaid
classDiagram
    class TariffStrategy {
        <<interface>>
        +calculate(Station station, int wagons) double
    }
    class StandardTariff {
        +calculate(Station station, int wagons) double
    }
    class DiscountTariff {
        +calculate(Station station, int wagons) double
    }
    class Station {
        <<abstract>>
        +getName() String
        +getTracks() int
        +getType() StationType
    }

    TariffStrategy <|.. StandardTariff : реализует
    TariffStrategy <|.. DiscountTariff : реализует
    TariffStrategy ..> Station : использует
```

Роли:
- `TariffStrategy` — **Стратегия (Strategy)**: интерфейс способа расчёта.
- `StandardTariff`, `DiscountTariff` — **Конкретные стратегии**: разные алгоритмы расчёта.
- `Station` — данные, с которыми работает стратегия.