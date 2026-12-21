# stations-patterns

Учебный проект: реестр станций Гомельского отделения Белорусской железной дороги.
Java 17, Maven, JUnit 5.

## Запуск

    mvn test
    mvn exec:java -Dexec.mainClass=com.bsut.stations.Main

## Шаблоны в проекте

- Singleton — Config
- Factory — StationFactory
- Observer — StationRegistry / StationListener
- Strategy — TariffStrategy, StandardTariff, DiscountTariff