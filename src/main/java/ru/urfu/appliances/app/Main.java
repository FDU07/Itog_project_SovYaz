package ru.urfu.appliances.app;

import java.nio.file.Path;
import ru.urfu.appliances.service.ApplianceRepository;
import ru.urfu.appliances.service.ApplianceService;

public class Main {
    public static void main(String[] args) {
        ApplianceRepository repository = new ApplianceRepository(Path.of("data", "appliances.json"));
        ApplianceService service = new ApplianceService(6000.0, repository);
        new ConsoleApp(service).start();
    }
}
