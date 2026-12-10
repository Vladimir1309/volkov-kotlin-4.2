var userIdCounter = 1

abstract class User(
    val login: String,
    private val password: String,
    var name: String,
    var surname: String,
    var patronymic: String? = null,
    var birthDate: String? = null,
    var address: String? = null
) {
    val id: Int = userIdCounter++

    var email: String = ""
        set(value) {
            if (value.contains("@")) {
                field = value
            } else {
                println("[Ошибка валидации] Некорректный email для пользователя $login: $value (отсутствует '@')")
            }
        }

    val fullName: String
        get() = if (patronymic != null) {
            "$surname $name $patronymic"
        } else {
            "$surname $name"
        }

    val shortName: String
        get() {
            val nameInitial = name.firstOrNull()?.let { "$it." } ?: ""
            val patronymicInitial = patronymic?.firstOrNull()?.let { " $it." } ?: ""
            return "$surname $nameInitial$patronymicInitial".trim()
        }
}
