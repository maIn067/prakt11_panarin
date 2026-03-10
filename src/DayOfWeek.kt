enum class DayOfWeek(val russianName: String, val dayNumber: Int) {
    MONDAY("Понедельник", 1),
    TUESDAY("Вторник", 2),
    WEDNESDAY("Среда", 3),
    THURSDAY("Четверг", 4),
    FRIDAY("Пятница", 5),
    SATURDAY("Суббота", 6),
    SUNDAY("Воскресенье", 7);

    fun isWeekend(): Boolean {
        return this == SATURDAY || this == SUNDAY
    }

    fun nextDay(): DayOfWeek {
        val nextOrdinal = (this.ordinal + 1) % values().size
        return values()[nextOrdinal]
    }

    fun previousDay(): DayOfWeek {
        val prevOrdinal = (this.ordinal - 1 + values().size) % values().size
        return values()[prevOrdinal]
    }

    fun getType(): String {
        return if (isWeekend()) "Выходной" else "Будний"
    }
}