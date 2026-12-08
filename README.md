# Appliances Manager

Консольное приложение на Java 17 с Maven и Jackson для учёта бытовой техники, контроля суммарной мощности и сохранения состояния в JSON.

## Структура пакетов
- `ru.urfu.appliances.app` — точка входа и консольное меню (`Main`, `ConsoleApp`).
- `ru.urfu.appliances.model` — иерархия приборов (`Appliance`, `WashingMachine`, `Refrigerator`), `ApplianceStatus` и `WarrantyRecord`.
- `ru.urfu.appliances.service` — логика учёта и работы с JSON (`ApplianceService`, `ApplianceRepository`).
- `ru.urfu.appliances.exception` — пользовательские исключения (`ApplianceFaultException`, `PowerOverloadException`).

## Запуск
1. Откройте проект в IntelliJ IDEA (или перейдите в корень репозитория в терминале).
2. Запустите `ru.urfu.appliances.app.Main` (либо выполните `mvn compile exec:java -Dexec.mainClass="ru.urfu.appliances.app.Main"`).
3. Данные сохраняются в `data/appliances.json`.
