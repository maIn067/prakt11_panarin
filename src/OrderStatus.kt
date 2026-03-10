enum class OrderStatus(val description: String, val code: Int) {
    CREATED("Создан", 1) {
        override fun nextStatus(): OrderStatus = CONFIRMED
        override fun canCancel(): Boolean = true
        override fun getColor(): String = "#808080"
        override fun getAction(): String = "Ожидает подтверждения"
    },
    CONFIRMED("Подтвержден", 2) {
        override fun nextStatus(): OrderStatus = PACKING
        override fun canCancel(): Boolean = true
        override fun getColor(): String = "#0000FF"
        override fun getAction(): String = "Готовится к отправке"
    },
    PACKING("Упаковывается", 3) {
        override fun nextStatus(): OrderStatus = SHIPPED
        override fun canCancel(): Boolean = false
        override fun getColor(): String = "#FFFF00"
        override fun getAction(): String = "Передан в службу доставки"
    },
    SHIPPED("Отправлен", 4) {
        override fun nextStatus(): OrderStatus = DELIVERED
        override fun canCancel(): Boolean = false
        override fun getColor(): String = "#FFA500"
        override fun getAction(): String = "В пути"
    },
    DELIVERED("Доставлен", 5) {
        override fun nextStatus(): OrderStatus = COMPLETED
        override fun canCancel(): Boolean = false
        override fun getColor(): String = "#00FF00"
        override fun getAction(): String = "Ожидает получения"
    },
    COMPLETED("Завершен", 6) {
        override fun nextStatus(): OrderStatus = this
        override fun canCancel(): Boolean = false
        override fun getColor(): String = "#008000"
        override fun getAction(): String = "Заказ получен"
    },
    CANCELLED("Отменен", 0) {
        override fun nextStatus(): OrderStatus = this
        override fun canCancel(): Boolean = false
        override fun getColor(): String = "#FF0000"
        override fun getAction(): String = "Заказ отменен"
    };

    abstract fun nextStatus(): OrderStatus
    abstract fun canCancel(): Boolean
    abstract fun getColor(): String
    abstract fun getAction(): String

    fun isActive(): Boolean {
        return this != CANCELLED && this != COMPLETED
    }

    fun isFinished(): Boolean {
        return this == COMPLETED || this == CANCELLED
    }

    fun getProgress(): Int {
        return (this.ordinal * 100) / (values().size - 1)
    }
}