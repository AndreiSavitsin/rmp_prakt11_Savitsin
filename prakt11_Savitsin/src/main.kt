import java.lang.NumberFormatException
fun main()
{
    try{
        println("Дни недели")
        for (day in Days.values())
        {
            println("${day.getNumber()}. ${day.getText()}")
        }
        println("Выберите день (1-7)")
        var d = readln()!!.toInt()
        while (d < 1 || d > 7)
        {
            println("День должен быть 1-7")
            println("Выберите день (1-7)")
            d = readln()!!.toInt()
        }
        val day = Days.values()[d-1]
        println("${day.getNumber()}. ${day.getText()} | коротко: ${day.getShortName()} | выходной: ${day.isWeekend()}")

        println("Цвета")
        for (color in Colors.values())
        {
            println("${color.getNumber()}. ${color.getText()}")
        }
        println("Выберите цвет (1-6):")
        var c = readln()!!.toInt()
        while (c < 1 || c > 6)
        {
            println("Цвет должен быть 1-6")
            println("Выберите цвет (1-6):")
            c = readln()!!.toInt()
        }
        val color = Colors.values()[c-1]
        println("${color.getNumber()}. ${color.getText()} | код: ${color.getCode()} | яркий: ${color.isBright()}")

        println("Статусы")
        for (status in Status.values())
        {
            println("${status.getNumber()}. ${status.getText()}")
        }
        println("Выберите статус 1-6:")
        var s = readln()!!.toInt()
        while (s < 1 || s > 6)
        {
            println("Статус должен быть 1-6")
            println("Выберите статус 1-6:")
            s = readln()!!.toInt()
        }
        var status = Status.values()[s-1]
        println("${status.getNumber()}. ${status.getText()} | время ожидания: ${status.getTimeLeft()} |" +
                " можно отменить: ${status.canCancel()}")
}catch(e: NumberFormatException)
{
    println("Неправильное значение")
}}