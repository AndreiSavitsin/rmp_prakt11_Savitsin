enum class Status {
    NEW, CONFIRM, COOK, DELIVERY, DONE, GIVEN;

    fun getText(): String = when(this)
    {
        NEW -> "Новый заказ"
        CONFIRM -> "Подтвержден"
        COOK -> "Готовится"
        DELIVERY -> "В доставке"
        DONE -> "Выполнен"
        GIVEN -> "Выдан клиенту"
    }
    fun getNumber(): Int = ordinal + 1
    fun canCancel(): Boolean = this == NEW || this == CONFIRM || this == COOK
    fun getTimeLeft(): String = when(this)
    {
        NEW -> "~15 минут"
        CONFIRM -> "~12 минут"
        COOK -> "~8 минут"
        DELIVERY -> "~5 минут"
        DONE -> "0 минут"
        GIVEN -> "0 минут"
    }
}