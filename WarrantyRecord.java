package ru.urfu.appliances.model;

public record WarrantyRecord(String modelName, String serialNumber, int termMonths)
        implements Comparable<WarrantyRecord> {

    public WarrantyRecord {
        if (modelName == null || modelName.isBlank()) {
            throw new IllegalArgumentException("Модель прибора не может быть пустой");
        }
        if (serialNumber == null || serialNumber.isBlank()) {
            throw new IllegalArgumentException("Серийный номер не может быть пустым");
        }
        if (termMonths < 0) {
            throw new IllegalArgumentException("Срок гарантии не может быть отрицательным");
        }
        modelName = modelName.trim();
        serialNumber = serialNumber.trim();
    }

    public WarrantyRecord extendMonths(int extraMonths) {
        if (extraMonths <= 0) {
            throw new IllegalArgumentException("Количество добавляемых месяцев должно быть больше нуля");
        }
        return new WarrantyRecord(modelName, serialNumber, termMonths + extraMonths);
    }

    @Override
    public int compareTo(WarrantyRecord other) {
        int byTerm = Integer.compare(this.termMonths, other.termMonths);
        return byTerm != 0 ? byTerm : this.serialNumber.compareTo(other.serialNumber);
    }
}
