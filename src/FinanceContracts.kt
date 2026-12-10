interface Payer {
    var budget: Double
    fun withdraw(amount: Double)
}

interface Payee {
    fun deposit(amount: Double)
}
