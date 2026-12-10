interface Movable {
    var mileage: Double
    val range: Double
}

interface CombustionMovable : Movable {
    val tankCapacity: Double
    var fuelLevel: Double
}

interface ElectricMovable : Movable {
    val batteryCapacity: Double
    var chargeLevel: Double
}
