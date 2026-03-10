enum class Colors {
    RED, GREEN, BLUE, YELLOW, BLACK, WHITE;

    fun getText(): String = when(this)
    {
        RED -> "Красный"
        GREEN -> "Зелёный"
        BLUE -> "Синий"
        YELLOW -> "Жёлтый"
        BLACK -> "Чёрный"
        WHITE -> "Белый"
    }
    fun getNumber(): Int = ordinal + 1
    fun getCode(): String = when(this)
    {
        RED -> "#FF0000"
        GREEN -> "#00FF00"
        BLUE -> "#000FFF"
        YELLOW -> "#FFFF00"
        BLACK -> "#000000"
        WHITE -> "#FFFFFF"
    }
    fun isBright(): Boolean = this == YELLOW || this == WHITE
}