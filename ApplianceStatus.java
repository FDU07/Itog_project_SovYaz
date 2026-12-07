package ru.urfu.appliances.model;

public enum ApplianceStatus {
    STANDBY("В режиме ожидания"),
    RUNNING("В работе"),
    MAINTENANCE("На обслуживании"),
    OUT_OF_SERVICE("Выведен из эксплуатации");

    private final String title;

    ApplianceStatus(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public boolean canStart() {
        return switch (this) {
            case STANDBY, RUNNING -> true;
            case MAINTENANCE, OUT_OF_SERVICE -> false;
        };
    }
}
