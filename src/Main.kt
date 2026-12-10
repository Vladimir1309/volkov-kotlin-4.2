import java.util.UUID

// Вспомогательная функция для генерации случайного 17-значного VIN-кода
fun generateRandomVin(): String {
    return UUID.randomUUID()
        .toString()
        .replace("-", "")
        .take(17)
        .uppercase()
}

fun main() {
    println("=== Запуск бизнес-симуляции мультибрендового холдинга «В движении» ===\n")

    // Шаг 1. Инициализация управляющего центра
    val dlcFleet = Fleet()
    dlcFleet.budget = 10000000.0

    // Шаг 2. Наполнение штата и регистрация контрагентов
    // Создаем сотрудников (через конкретные классы-наследники Employee)
    val salesManager = SalesManager("best_seller", "p@ss123", "Петр", "Николаев", "Иванович")
    salesManager.email = "petr@v-dvizhenii.ru"
    salesManager.isOnDuty = true // Выводим сотрудника на смену

    val appraisalManager = AppraisalManager("expert_appraiser", "boss777", "Мария", "Иванова", "Петровна")
    appraisalManager.email = "maria@v-dvizhenii.ru"
    appraisalManager.isOnDuty = true // Выводим оценщика на смену

    // Нанимаем сотрудников в холдинг
    salesManager.hire(baseSalary = 70000.0, commissionRate = 0.05) // Автогенерация текущей даты
    appraisalManager.hire(baseSalary = 80000.0, commissionRate = 0.06, employmentDate = "10.02.2025")

    dlcFleet.hireEmployee(salesManager)
    dlcFleet.hireEmployee(appraisalManager)

    // Создаем и регистрируем клиентов (напрямую реализующих Payer и Payee)
    val privateClient = Client("rich_buyer", "123456", "Алексей", "Смирнов", "Сергеевич")
    privateClient.phoneNumber = "+79991112233"
    privateClient.deposit(6000000.0) // Стартовый бюджет через интерфейс Payee

    val corporateClient = Client("budget_buyer", "654321", "Иван", "Петров", null)
    corporateClient.phoneNumber = "+79995554433"
    corporateClient.deposit(400000.0)

    dlcFleet.registerClient(privateClient)
    dlcFleet.registerClient(corporateClient)

    // Шаг 3. Формирование мультибрендового склада холдинга (Приемка ТС)
    val carVin = "2HGES16515H559795"
    val electricCarVin = "1HELECTRICCAR5597"
    val hybridVin = "3HHYBRIDVEHICLE77"
    val trolleybusVin = generateRandomVin()

    // Наполнение склада разнообразными типами двигателей
    val newCar = Car(carVin, "Volvo", "XC90", "серебро", 2500000.0, "Внедорожник")
    newCar.tankCapacity = 50.0
    newCar.fuelLevel = 15.0 // Расчет range: 15 * 12.5 = 187.5 км

    val electricCar = ElectricCar(electricCarVin, "Tesla", "Model Y", "черный", 5000000.0)
    electricCar.batteryCapacity = 80.0
    electricCar.chargeLevel = 40.0 // Расчет range: 40 * 5.0 = 200.0 км

    val hybridCar = HybridCar(hybridVin, "LiXiang", "L9", "серый", 8000000.0)
    hybridCar.tankCapacity = 60.0
    hybridCar.fuelLevel = 20.0     // 20 * 12.5 = 250 км
    hybridCar.batteryCapacity = 40.0
    hybridCar.chargeLevel = 15.0   // 15 * 5.0 = 75 км. Итого range = 325.0 км

    val trolleybus = Trolleybus(trolleybusVin, "ПК Транспортные системы", "Адмирал", "синий", 12000000.0)

    dlcFleet.addVehicle(newCar)
    dlcFleet.addVehicle(electricCar)
    dlcFleet.addVehicle(hybridCar)
    dlcFleet.addVehicle(trolleybus)

    // Шаг 4. Предварительный энергетический аудит склада (Полиморфный отчет)
    println("--- [Аудит] Проверка полиморфного отчета по остаткам энергии ТС ---")
    dlcFleet.printEnergyReport()
    println("------------------------------------------------------------------\n")

    // Шаг 5. Техническая экспертиза б/у имущества (Тест оценщика)
    println("--- [Тест] Экспертиза и расчет износа ТС специалистом по выкупу ---")
    // Создаем б/у технику клиента (пока вне склада)
    val clientOldTruck = Truck(generateRandomVin(), "SANY", "D350", "оранжевый", 4000000.0, 25.0)
    clientOldTruck.mileage = 150000.0 // Пробег 150 тыс. км. Коэффициент износа для тяжелого ТС

    val clientBicycle = Bicycle(generateRandomVin(), "Cube", "Aim Pro", "зеленый", 60000.0)

    val appraisedTruckPrice = appraisalManager.calculateAppraisalValue(clientOldTruck)
    println("Оценка грузовика (Паспорт: 4 млн, Пробег: 150к): $appraisedTruckPrice руб. (Ожидается: 2800000.0)")

    val appraisedBicyclePrice = appraisalManager.calculateAppraisalValue(clientBicycle)
    println("Оценка безмоторного велосипеда (Паспорт: 60к): $appraisedBicyclePrice руб. (Ожидается: 30000.0)")
    println("------------------------------------------------------------------\n")

    // Шаг 6. Симуляция зеркальных сделок (Комплексный модуль Trade-in)
    println("--- [Сделка: Трейд-ин Этап 1] Выкуп старой техники клиента на баланс фирмы ---")
    // Фиксируем рассчитанную оценщиком стоимость перед транзакцией выкупа
    clientOldTruck.price = appraisedTruckPrice

    // Роли: Fleet выступает как Payer (платит), Клиент выступает как Payee (принимает деньги)
    // Функция makeDeal автоматически найдет на смене свободных сотрудников и начислит им KPI по завершении
    dlcFleet.makeDeal(payer = dlcFleet, payee = privateClient, vehicle = clientOldTruck)


    println("\n--- [Сделка: Трейд-ин Этап 2] Продажа нового электромобиля со склада клиенту ---")
    // Роли меняются: Клиент выступает как Payer (платит накопленные средства), Fleet — как Payee (принимает оплату)
    // Обновленный баланс клиента: 6 000 000 (старт) + 2 800 000 (за грузовик) = 8 800 000 руб. Этого хватает на Tesla за 5 млн.
    dlcFleet.makeDeal(payer = privateClient, payee = dlcFleet, vehicle = electricCar)


    // Шаг 7. Коммерческий аудит холдинга и расчет заработной платы
    println("\n=== Коммерческий аудит по итогам комплексной симуляции ===")
    // Ожидается: 10 000 000 (старт) - 2 800 000 (выкуп) + 5 000 000 (продажа) = 12 200 000.0 руб.
    println("Корпоративный баланс холдинга Fleet: ${dlcFleet.budget} руб. (Ожидается: 12200000.0)")

    println("\nРасчет зарплатной ведомости персонала за текущий месяц:")
    // SalesManager участвовал в 2-х фазах (выкуп и продажа). dealsCount = 2
    // Расчет: 70000.0 + (2 * 50000.0 * 0.05) = 75000.0
    val salesPay = salesManager.calculateMonthlyPay()
    println("Сотрудник ${salesManager.shortName} заработал за месяц: $salesPay руб. (Ожидается: 75000.0)")

    // AppraisalManager участвовал в 1-й сделке (выкуп б/у грузовика). dealsCount = 1
    // Расчет: 80000.0 + (1 * 30000.0 * 0.06) = 81800.0
    val appraisalPay = appraisalManager.calculateMonthlyPay()
    println("Сотрудник ${appraisalManager.shortName} заработал за месяц: $appraisalPay руб. (Ожидается: 81800.0)")
    println("=========================================================================")
}
