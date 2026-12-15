package com.bsut.stations;

import com.bsut.stations.describe.StationDescriber;
import com.bsut.stations.factory.StationFactory;
import com.bsut.stations.model.Station;
import com.bsut.stations.model.StationType;
import com.bsut.stations.registry.StationRegistry;
import com.bsut.stations.report.ReportPrinter;
import com.bsut.stations.tariff.DiscountTariff;
import com.bsut.stations.tariff.StandardTariff;

public class Main {

    public static void main(String[] args) {
        Config config = Config.getInstance();
        System.out.println(config.getDepartment());

        StationFactory factory = new StationFactory();
        StationRegistry registry = new StationRegistry();
        registry.addListener(s -> System.out.println("Добавлена: " + s.getName()));

        Station gomel = factory.create(StationType.PASSENGER, "Гомель-Пассажирский", 8);
        Station zhlobin = factory.create(StationType.FREIGHT, "Жлобин-Сортировочный", 12);
        registry.addStation(gomel);
        registry.addStation(zhlobin);

        ReportPrinter printer = new ReportPrinter();
        System.out.println(printer.print(registry.getStations(), "text"));
        System.out.println(printer.print(registry.getStations(), "csv"));
        System.out.println(printer.print(registry.getStations(), "html"));

        StationDescriber describer = new StationDescriber();
        registry.getStations().forEach(s -> System.out.println(describer.describe(s)));

        System.out.println("Standard: " + new StandardTariff().calculate(gomel, 10));
        System.out.println("Discount: " + new DiscountTariff().calculate(gomel, 10));
    }
}