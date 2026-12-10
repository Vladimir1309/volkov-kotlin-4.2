abstract class Vehicle(
    val vin: String = generateRandomVin(),
    val brand: String,
    val model: String,
    var color: String,
    initialPrice: Double
) {
    var price: Double = 1.0
        set(value) {
            if (value > 0.0) {
                field = value
            } else {
                println("[Защита данных] Ошибка: Цена для $brand $model должна быть строго больше нуля! Попытка записать: $value")
            }
        }

    init {
        price = initialPrice
    }
}

class Bicycle(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double
) : Vehicle(vin, brand, model, color, price)

class Motorcycle(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    override var mileage: Double = 0.0,
    override var tankCapacity: Double = 0.0,
    override var fuelLevel: Double = 0.0
) : Vehicle(vin, brand, model, color, price), CombustionMovable {

    override val range: Double
        get() = fuelLevel * 25.0
}

class Car(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    val bodyType: String,
    override var mileage: Double = 0.0,
    override var tankCapacity: Double = 0.0,
    override var fuelLevel: Double = 0.0
) : Vehicle(vin, brand, model, color, price), CombustionMovable {

    override val range: Double
        get() = fuelLevel * 12.5
}

class ElectricCar(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    override var mileage: Double = 0.0,
    override var batteryCapacity: Double = 0.0,
    override var chargeLevel: Double = 0.0
) : Vehicle(vin, brand, model, color, price), ElectricMovable {

    override val range: Double
        get() = chargeLevel * 5.0
}

class HybridCar(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    override var mileage: Double = 0.0,
    override var tankCapacity: Double = 0.0,
    override var fuelLevel: Double = 0.0,
    override var batteryCapacity: Double = 0.0,
    override var chargeLevel: Double = 0.0
) : Vehicle(vin, brand, model, color, price), CombustionMovable, ElectricMovable {

    override val range: Double
        get() = (fuelLevel * 12.5) + (chargeLevel * 5.0)
}

class Truck(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    val loadCapacity: Double,
    override var mileage: Double = 0.0,
    override var tankCapacity: Double = 0.0,
    override var fuelLevel: Double = 0.0
) : Vehicle(vin, brand, model, color, price), CombustionMovable {

    override val range: Double
        get() = fuelLevel * 4.0
}

class Bus(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    val passengerCapacity: Int,
    override var mileage: Double = 0.0,
    override var tankCapacity: Double = 0.0,
    override var fuelLevel: Double = 0.0
) : Vehicle(vin, brand, model, color, price), CombustionMovable {

    override val range: Double
        get() = fuelLevel * 4.0
}

class Trolleybus(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    override var mileage: Double = 0.0
) : Vehicle(vin, brand, model, color, price), ElectricMovable {

    override val batteryCapacity: Double = 0.0
    override var chargeLevel: Double = 0.0
    override val range: Double = Double.MAX_VALUE
}
