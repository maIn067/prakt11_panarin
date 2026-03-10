
enum class Color(val hex: String, val rgb: Triple<Int, Int, Int>) {
    RED("#FF0000", Triple(255, 0, 0)) {
        override fun getRussianName() = "Красный"
        override fun getComplementary(): Color {
            return CYAN
        }
    },
    GREEN("#00FF00", Triple(0, 255, 0)) {
        override fun getRussianName() = "Зеленый"
        override fun getComplementary(): Color {
            return MAGENTA
        }
    },
    BLUE("#0000FF", Triple(0, 0, 255)) {
        override fun getRussianName() = "Синий"
        override fun getComplementary(): Color {
            return YELLOW
        }
    },
    YELLOW("#FFFF00", Triple(255, 255, 0)) {
        override fun getRussianName() = "Желтый"
        override fun getComplementary(): Color {
            return BLUE
        }
    },
    CYAN("#00FFFF", Triple(0, 255, 255)) {
        override fun getRussianName() = "Голубой"
        override fun getComplementary(): Color {
            return RED
        }
    },
    MAGENTA("#FF00FF", Triple(255, 0, 255)) {
        override fun getRussianName() = "Пурпурный"
        override fun getComplementary(): Color {
            return GREEN
        }
    };
    abstract fun getRussianName(): String
    abstract fun getComplementary(): Color
    fun isWarm(): Boolean {
        return this == RED || this == YELLOW || this == MAGENTA
    }
    fun isCold(): Boolean {
        return this == BLUE || this == CYAN || this == GREEN
    }
    fun getBrightness(): Double {
        return (rgb.first + rgb.second + rgb.third) / (3.0 * 255)
    }
}