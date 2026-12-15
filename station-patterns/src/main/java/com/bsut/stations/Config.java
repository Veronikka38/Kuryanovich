package com.bsut.stations;

/**
 * Общие настройки программы.
 * Singleton: закрытый конструктор + статический getInstance().
 */
public final class Config {

    private static Config instance;

    private final String department;
    private final String defaultFormat;

    private Config() {
        this.department = "Гомельское отделение Белорусской железной дороги";
        this.defaultFormat = "text";
    }

    public static synchronized Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }

    public String getDepartment() {
        return department;
    }

    public String getDefaultFormat() {
        return defaultFormat;
    }
}