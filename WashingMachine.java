package ru.urfu.appliances.model;

import java.util.Objects;

public class WashingMachine extends Appliance {
    private int drumCapacityKg;

    public WashingMachine() {
    }

    public WashingMachine(String brand, double powerWatts, ApplianceStatus status,
                          WarrantyRecord warranty, int drumCapacityKg) {
        super(brand, powerWatts, status, warranty);
        if (drumCapacityKg <= 0) {
            throw new IllegalArgumentException("Загрузка барабана должна быть больше нуля");
        }
        this.drumCapacityKg = drumCapacityKg;
    }

    public int getDrumCapacityKg() {
        return drumCapacityKg;
    }

    @Override
    public String describeOperation() {
        return "Стиральная машина " + getBrand() + " работает (загрузка до " + drumCapacityKg + " кг).";
    }

    @Override
    public String toString() {
        return super.toString() + " | загрузка: " + drumCapacityKg + " кг";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        WashingMachine that = (WashingMachine) o;
        return drumCapacityKg == that.drumCapacityKg;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), drumCapacityKg);
    }
}
