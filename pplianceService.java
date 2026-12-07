package ru.urfu.appliances.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.urfu.appliances.exception.ApplianceFaultException;
import ru.urfu.appliances.exception.PowerOverloadException;
import ru.urfu.appliances.model.Appliance;
import ru.urfu.appliances.model.ApplianceStatus;

public class ApplianceService {
    private final double powerLimitWatts;
    private final ApplianceRepository repository;
    private final List<Appliance> appliances;

    public ApplianceService(double powerLimitWatts, ApplianceRepository repository) {
        if (powerLimitWatts <= 0) {
            throw new IllegalArgumentException("Лимит мощности сети должен быть больше нуля");
        }
        this.powerLimitWatts = powerLimitWatts;
        this.repository = repository;
        this.appliances = repository.loadAll();
    }

    public void registerAppliance(Appliance appliance) {
        double nextTotalPower = calculateTotalPowerWatts() + appliance.getPowerWatts();
        if (nextTotalPower > powerLimitWatts) {
            throw new PowerOverloadException(
                    String.format("Превышен лимит сети %.1f Вт: при добавлении будет %.1f Вт",
                            powerLimitWatts, nextTotalPower));
        }
        appliances.add(appliance);
        repository.saveAll(appliances);
    }

    public String startAppliance(int index) throws ApplianceFaultException {
        Appliance item = findByIndex(index);
        if (!item.getStatus().canStart()) {
            throw new ApplianceFaultException(
                    "Нельзя запустить '" + item.getBrand() + "' в статусе: " + item.getStatus().getTitle());
        }
        item.setStatus(ApplianceStatus.RUNNING);
        repository.saveAll(appliances);
        return item.describeOperation();
    }

    public List<Appliance> listSortedByPower() {
        List<Appliance> sorted = new ArrayList<>(appliances);
        Collections.sort(sorted);
        return sorted;
    }

    public double calculateTotalPowerWatts() {
        double total = 0;
        for (Appliance item : appliances) {
            total += item.getPowerWatts();
        }
        return total;
    }

    private Appliance findByIndex(int index) {
        if (index < 0 || index >= appliances.size()) {
            throw new IndexOutOfBoundsException("Некорректный индекс прибора: " + index);
        }
        return appliances.get(index);
    }
}
