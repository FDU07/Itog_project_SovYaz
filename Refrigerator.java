package ru.urfu.appliances.model;

import java.util.Objects;

public class Refrigerator extends Appliance {
    private boolean noFrostEnabled;

    public Refrigerator() {
    }

    public Refrigerator(String brand, double powerWatts, ApplianceStatus status,
                        WarrantyRecord warranty, boolean noFrostEnabled) {
        super(brand, powerWatts, status, warranty);
        this.noFrostEnabled = noFrostEnabled;
    }

    public boolean isNoFrostEnabled() {
        return noFrostEnabled;
    }

    @Override
    public String describeOperation() {
        return "Холодильник " + getBrand() + " поддерживает температуру (NoFrost: "
                + (noFrostEnabled ? "да" : "нет") + ").";
    }

    @Override
    public String toString() {
        return super.toString() + " | NoFrost: " + (noFrostEnabled ? "да" : "нет");
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Refrigerator that = (Refrigerator) o;
        return noFrostEnabled == that.noFrostEnabled;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), noFrostEnabled);
    }
}
