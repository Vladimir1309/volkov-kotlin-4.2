class Fleet : Payer, Payee {
    override var budget: Double = 0.0

    private val _staff = mutableListOf<Employee>()
    private val _clients = mutableListOf<Client>()
    private val _stock = mutableListOf<Vehicle>()

    val stock: List<Vehicle>
        get() = _stock

    override fun withdraw(amount: Double) {
        if (amount > 0.0 && budget >= amount) {
            budget -= amount
        }
    }

    override fun deposit(amount: Double) {
        if (amount > 0.0) {
            budget += amount
        }
    }

    fun hireEmployee(employee: Employee) {
        _staff.add(employee)
    }

    fun fireEmployee(employee: Employee) {
        _staff.remove(employee)
    }

    fun registerClient(client: Client) {
        _clients.add(client)
    }

    fun addVehicle(vehicle: Vehicle) {
        _stock.add(vehicle)
    }

    fun removeVehicle(vehicle: Vehicle) {
        _stock.remove(vehicle)
    }

    fun makeDeal(employeeId: Int, clientId: Int, vin: String) {
        val employee = _staff.find { it.id == employeeId }
        val client = _clients.find { it.id == clientId }
        val vehicle = _stock.find { it.vin == vin }

        if (employee == null || client == null || vehicle == null) {
            println("[Критическая ошибка] Сделка сорвана: один или несколько участников/ТС не найдены в системе.")
            return
        }

        if (client.budget < vehicle.price) {
            println("[Ошибка транзакции] У клиента ${client.shortName} недостаточно средств (${client.budget} руб.) для покупки ${vehicle.brand} за ${vehicle.price} руб.")
            return
        }

        client.withdraw(vehicle.price)
        deposit(vehicle.price)
        employee.dealsCount++
        removeVehicle(vehicle)
    }

    fun makeDeal(payer: Payer, payee: Payee, vehicle: Vehicle) {
        val isBuyback = payer is Fleet
        val isDirectSale = payee is Fleet

        if (!isBuyback && !isDirectSale) {
            println("[Критическая ошибка] Прямые сделки между клиентами без участия Fleet запрещены.")
            return
        }

        if (payer.budget < vehicle.price) {
            println("[Ошибка транзакции] Недостаточно средств на счете покупателя для оплаты ${vehicle.price} руб.")
            return
        }

        val salesManager = _staff
            .filterIsInstance<SalesManager>()
            .filter { it.isOnDuty }
            .minByOrNull { it.dealsCount }

        if (salesManager == null) {
            println("[Критическая ошибка] На смене отсутствует доступный менеджер по продажам.")
            return
        }

        val appraisalManager = if (isBuyback) {
            _staff
                .filterIsInstance<AppraisalManager>()
                .filter { it.isOnDuty }
                .minByOrNull { it.dealsCount }
        } else {
            null
        }

        if (isBuyback && appraisalManager == null) {
            println("[Критическая ошибка] На смене отсутствует доступный специалист по выкупу.")
            return
        }

        if (isBuyback) {
            println("[ Fleet Оркестратор]: Инициация сделки ОБРАТНЫЙ ВЫКУП.")
            println(" [ Агенты]: Сделку оформляет Менеджер по продажам ${salesManager.shortName}")
        } else {
            println("[ Fleet Оркестратор]: Инициация сделки ПРЯМАЯ ПРОДАЖА.")
            println(" [ Агенты]: Сделку оформляет Менеджер по продажам ${salesManager.shortName}")
        }

        salesManager.processDeal(payer, payee, vehicle)

        salesManager.dealsCount++
        if (appraisalManager != null) {
            appraisalManager.dealsCount++
        }

        println(" [ Статус]: Транзакция успешно зафиксирована. Начислен KPI участвующим агентам.")
    }

    fun printEnergyReport() {
        for (vehicle in _stock) {
            when {
                vehicle is CombustionMovable && vehicle is ElectricMovable -> {
                    println("[ГИБРИД] Складской номер: ${vehicle.brand} ${vehicle.model} (VIN: ${vehicle.vin}) | Топливо: ${vehicle.fuelLevel}/${vehicle.tankCapacity} л | Заряд: ${vehicle.chargeLevel}/${vehicle.batteryCapacity} кВт⋅ч | Запас хода: ${vehicle.range} км")
                }
                vehicle is CombustionMovable -> {
                    println("[ДВС] Складской номер: ${vehicle.brand} ${vehicle.model} (VIN: ${vehicle.vin}) | Топливо: ${vehicle.fuelLevel} / ${vehicle.tankCapacity} л | Запас хода: ${vehicle.range} км")
                }
                vehicle is ElectricMovable -> {
                    if (vehicle is Trolleybus) {
                        println("[ЭЛЕКТРО] Складской номер: ${vehicle.brand} ${vehicle.model} (VIN: ${vehicle.vin}) | Сетевое питание | Запас хода: Бесконечен")
                    } else {
                        println("[ЭЛЕКТРО] Складской номер: ${vehicle.brand} ${vehicle.model} (VIN: ${vehicle.vin}) | Заряд: ${vehicle.chargeLevel} / ${vehicle.batteryCapacity} кВт⋅ч | Запас хода: ${vehicle.range} км")
                    }
                }
            }
        }
    }
}
