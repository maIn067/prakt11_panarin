fun main() {
    try {
        println("дни недели")
        println("Все дни: ${DayOfWeek.values().joinToString { it.russianName }}")

        println("Выберите день (введите номер от 1 до 7 или название на английском):")
        val input = readln()
        val today = when {
            input.toIntOrNull() != null -> {
                val num = input.toInt()
                if (num in 1..7) {
                    DayOfWeek.values()[num - 1]
                } else {
                    throw IllegalArgumentException("Номер дня должен быть от 1 до 7")
                }
            }
            else -> {
                try {
                    DayOfWeek.valueOf(input.uppercase())
                } catch (e: IllegalArgumentException) {
                    throw IllegalArgumentException("Некорректное название дня")
                }
            }
        }

        println("Сегодня: ${today.russianName} (${today.dayNumber})")
        println("Тип дня: ${today.getType()}")
        println("Выходной? ${today.isWeekend()}")
        println("Завтра: ${today.nextDay().russianName}")
        println("Вчера: ${today.previousDay().russianName}")

    } catch (e: NumberFormatException) {
        println("Ошибка: введите число")
    } catch (e: IllegalArgumentException) {
        println("Ошибка: ${e.message}")
    }

    try {
        println("цвета")
        println("Все цвета: ${Color.values().joinToString { it.name }}")

        println("\nВыберите цвет (введите название на английском):")
        val colorInput = readln().uppercase()

        val color = try {
            Color.valueOf(colorInput)
        } catch (e: IllegalArgumentException) {
            throw IllegalArgumentException("Некорректное название цвета")
        }

        println("Цвет: ${color.getRussianName()} (${color.hex})")
        println("RGB: ${color.rgb}")
        println("Теплый? ${if (color.isWarm()) "Да" else "Нет"}")
        println("Холодный? ${if (color.isCold()) "Да" else "Нет"}")
        println("Яркость: ${"%.2f".format(color.getBrightness())}")
        println("Дополнительный цвет: ${color.getComplementary().getRussianName()}")

    } catch (e: IllegalArgumentException) {
        println("Ошибка: ${e.message}")
    }

    try {
        println("статусы заказа")
        println("Все статусы:")
        OrderStatus.values().forEach { status ->
            println("  ${status.name} - ${status.description} (код ${status.code})")
        }

        println("Выберите статус (введите название на английском):")
        val statusInput = readln().uppercase()

        val order = try {
            OrderStatus.valueOf(statusInput)
        } catch (e: IllegalArgumentException) {
            throw IllegalArgumentException("Некорректное название статуса")
        }

        println("Текущий статус: ${order.name} - ${order.description}")
        println("Цвет статуса: ${order.getColor()}")
        println("Действие: ${order.getAction()}")
        println("Можно отменить? ${if (order.canCancel()) "Да" else "Нет"}")
        println("Активен? ${if (order.isActive()) "Да" else "Нет"}")
        println("Завершен? ${if (order.isFinished()) "Да" else "Нет"}")
        println("Прогресс: ${order.getProgress()}%")
        println("Следующий статус: ${order.nextStatus().name}")

        println("функции:")
        println("values(): ${Color.values().asList()}")
        println("valueOf('RED'): ${Color.valueOf("RED")}")
        println("enumValues<Color>(): ${enumValues<Color>().joinToString()}")
        val colorRed = Color.RED
        println("name: ${colorRed.name}")
        println("ordinal: ${colorRed.ordinal}")
    } catch (e: NumberFormatException) {
        println("Ошибка")
    }
}