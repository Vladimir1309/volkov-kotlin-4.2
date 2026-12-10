class Client(
    login: String,
    password: String,
    name: String,
    surname: String,
    patronymic: String? = null,
    initialBudget: Double = 0.0,
    var phoneNumber: String = ""
) : User(login, password, name, surname, patronymic), Payer, Payee {

    override var budget: Double = 0.0
        set(value) {
            if (value >= 0.0) {
                field = value
            } else {
                println("[Защита данных] Ошибка: бюджет клиента $shortName не может быть отрицательным! Попытка записать: $value")
            }
        }

    init {
        budget = initialBudget
    }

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
}
