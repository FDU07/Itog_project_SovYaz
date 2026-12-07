package ru.urfu.appliances.app;

import java.util.List;
import java.util.Scanner;
import ru.urfu.appliances.exception.ApplianceFaultException;
import ru.urfu.appliances.exception.PowerOverloadException;
import ru.urfu.appliances.model.Appliance;
import ru.urfu.appliances.model.ApplianceStatus;
import ru.urfu.appliances.model.Refrigerator;
import ru.urfu.appliances.model.WarrantyRecord;
import ru.urfu.appliances.model.WashingMachine;
import ru.urfu.appliances.service.ApplianceService;

public class ConsoleApp {
    private final ApplianceService service;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleApp(ApplianceService service) {
        this.service = service;
    }

    public void start() {
        boolean active = true;
        while (active) {
            printMenu();
            try {
                int option = readInt("Выберите действие: ");
                active = executeOption(option);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка ввода: ожидалось целое число.");
            } catch (IllegalArgumentException | PowerOverloadException | IndexOutOfBoundsException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (ApplianceFaultException e) {
                System.out.println("Операция не выполнена: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Учёт бытовой техники ---");
        System.out.println("1. Показать приборы (по возрастанию мощности)");
        System.out.println("2. Добавить стиральную машину");
        System.out.println("3. Добавить холодильник");
        System.out.println("4. Запустить прибор по индексу");
        System.out.println("5. Показать суммарную мощность");
        System.out.println("0. Выход");
    }

    private boolean executeOption(int option) throws ApplianceFaultException {
        return switch (option) {
            case 1 -> {
                List<Appliance> items = service.listSortedByPower();
                for (int i = 0; i < items.size(); i++) {
                    System.out.println(i + ". " + items.get(i));
                }
                yield true;
            }
            case 2 -> {
                String brand = readText("Бренд: ");
                double power = readDouble("Мощность (Вт): ");
                int capacity = readInt("Загрузка барабана (кг): ");
                WarrantyRecord warranty = new WarrantyRecord(brand + "-WM", "SN-" + System.currentTimeMillis(), 24);
                service.registerAppliance(
                        new WashingMachine(brand, power, ApplianceStatus.STANDBY, warranty, capacity));
                System.out.println("Стиральная машина сохранена.");
                yield true;
            }
            case 3 -> {
                String brand = readText("Бренд: ");
                double power = readDouble("Мощность (Вт): ");
                boolean noFrost = readBoolean("NoFrost (true/false): ");
                WarrantyRecord warranty = new WarrantyRecord(brand + "-RF", "SN-" + System.currentTimeMillis(), 36);
                service.registerAppliance(
                        new Refrigerator(brand, power, ApplianceStatus.MAINTENANCE, warranty, noFrost));
                System.out.println("Холодильник добавлен со статусом 'На обслуживании'.");
                yield true;
            }
            case 4 -> {
                int index = readInt("Индекс прибора: ");
                System.out.println(service.startAppliance(index));
                yield true;
            }
            case 5 -> {
                System.out.println("Суммарная мощность: " + service.calculateTotalPowerWatts() + " Вт");
                yield true;
            }
            case 0 -> false;
            default -> {
                System.out.println("Выберите пункт из списка.");
                yield true;
            }
        };
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine();
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Поле не может быть пустым");
        }
        return value.trim();
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private double readDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }

    private boolean readBoolean(String prompt) {
        System.out.print(prompt);
        return Boolean.parseBoolean(scanner.nextLine().trim());
    }
}
