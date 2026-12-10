import java.time.LocalDate
import java.time.format.DateTimeFormatter

abstract class Employee(
    login: String,
    password: String,
    name: String,
    surname: String,
    patronymic: String? = null,
    protected var baseSalary: Double = 0.0,
    protected var commissionRate: Double = 0.0,
    employmentDate: String? = null
) : User(login, password, name, surname, patronymic) {

    var employmentDate: String = employmentDate
        ?: LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
        private set

    var isOnDuty: Boolean = false
    var dealsCount: Int = 0

    fun hire(baseSalary: Double, commissionRate: Double, employmentDate: String? = null) {
        this.baseSalary = baseSalary
        this.commissionRate = commissionRate
        this.employmentDate = employmentDate
            ?: LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
    }

    abstract fun calculateMonthlyPay(): Double
}

class SalesManager(
    login: String,
    password: String,
    name: String,
    surname: String,
    patronymic: String? = null,
    baseSalary: Double = 0.0,
    commissionRate: Double = 0.0,
    employmentDate: String? = null
) : Employee(login, password, name, surname, patronymic, baseSalary, commissionRate, employmentDate) {

    override fun calculateMonthlyPay(): Double {
        return baseSalary + (dealsCount * 50000.0 * commissionRate)
    }

    fun processDeal(payer: Payer, payee: Payee, vehicle: Vehicle) {
        payer.withdraw(vehicle.price)
        if (payer is Fleet) {
            println(" [ Транзакция]: Списание ${vehicle.price} руб. с корпоративного счета холдинга Fleet.")
        } else if (payer is Client) {
            println(" [ Транзакция]: Списание ${vehicle.price} руб. со счета клиента ${payer.shortName} (Текущий баланс клиента: ${payer.budget} руб.)")
        }

        payee.deposit(vehicle.price)
        if (payee is Fleet) {
            println(" [ Транзакция]: Зачисление ${vehicle.price} руб. на корпоративный счет холдинга Fleet.")
        } else if (payee is Client) {
            println(" [ Транзакция]: Зачисление ${vehicle.price} руб. на счет клиента ${payee.shortName}.")
        }

        if (payee is Fleet) {
            payee.removeVehicle(vehicle)
            println(" [ Учет]: Новый ТС ${vehicle::class.simpleName} (VIN: ${vehicle.vin}) удален со склада компании и передан собственнику.")
        } else if (payer is Fleet) {
            payer.addVehicle(vehicle)
            println(" [ Учет]: Б/у ТС ${vehicle::class.simpleName} (VIN: ${vehicle.vin}) успешно принято на баланс и добавлено на склад.")
        }
    }
}

class AppraisalManager(
    login: String,
    password: String,
    name: String,
    surname: String,
    patronymic: String? = null,
    baseSalary: Double = 0.0,
    commissionRate: Double = 0.0,
    employmentDate: String? = null
) : Employee(login, password, name, surname, patronymic, baseSalary, commissionRate, employmentDate) {

    override fun calculateMonthlyPay(): Double {
        return baseSalary + (dealsCount * 30000.0 * commissionRate)
    }

    fun calculateAppraisalValue(vehicle: Vehicle): Double {
        return if (vehicle is Movable) {
            val residualValue = vehicle.price * (1.0 - (vehicle.mileage / 500000.0))
            if (residualValue < 50000.0) 50000.0 else residualValue
        } else {
            vehicle.price * 0.5
        }
    }
}
