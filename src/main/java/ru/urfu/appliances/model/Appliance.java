package ru.urfu.appliances.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Objects;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "deviceType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = WashingMachine.class, name = "washingMachine"),
        @JsonSubTypes.Type(value = Refrigerator.class, name = "refrigerator")
})
public abstract class Appliance implements Comparable<Appliance> {
    private String brand;
    private double powerWatts;
    private ApplianceStatus status;
    private WarrantyRecord warranty;

    protected Appliance() {
    }

    protected Appliance(String brand, double powerWatts, ApplianceStatus status, WarrantyRecord warranty) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Бренд не может быть пустым");
        }
        if (powerWatts <= 0) {
            throw new IllegalArgumentException("Мощность должна быть больше нуля");
        }
        this.brand = brand.trim();
        this.powerWatts = powerWatts;
        this.status = Objects.requireNonNull(status, "Статус не может быть null");
        this.warranty = Objects.requireNonNull(warranty, "Гарантия не может быть null");
    }

    public String getBrand() {
        return brand;
    }

    public double getPowerWatts() {
        return powerWatts;
    }

    public ApplianceStatus getStatus() {
        return status;
    }

    public void setStatus(ApplianceStatus status) {
        this.status = Objects.requireNonNull(status, "Статус не может быть null");
    }

    public WarrantyRecord getWarranty() {
        return warranty;
    }

    public void setWarranty(WarrantyRecord warranty) {
        this.warranty = Objects.requireNonNull(warranty, "Гарантия не может быть null");
    }

    public abstract String describeOperation();

    @Override
    public int compareTo(Appliance other) {
        int byPower = Double.compare(this.powerWatts, other.powerWatts);
        return byPower != 0 ? byPower : this.brand.compareToIgnoreCase(other.brand);
    }

    @Override
    public String toString() {
        return String.format("%s [%.1f Вт, %s, гарантия %d мес.]",
                brand, powerWatts, status.getTitle(), warranty.termMonths());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Appliance appliance = (Appliance) o;
        return Double.compare(appliance.powerWatts, powerWatts) == 0
                && Objects.equals(brand, appliance.brand)
                && status == appliance.status
                && Objects.equals(warranty, appliance.warranty);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, powerWatts, status, warranty);
    }
}
