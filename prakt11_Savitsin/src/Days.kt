enum class Days {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;

    fun getText(): String = when(this)
    {
        MONDAY -> "Понедельник"
        TUESDAY -> "Вторник"
        WEDNESDAY -> "Среда"
        THURSDAY -> "Четверг"
        FRIDAY -> "Пятница"
        SATURDAY -> "Суббота"
        SUNDAY -> "Воскресенье"
    }
    fun getNumber(): Int = ordinal + 1
    fun isWeekend() : Boolean = this == SATURDAY || this == SUNDAY
    fun getShortName(): String = name.substring(0,3)
}