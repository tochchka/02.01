fun main() {
    println("Введите символы:")
    val input = readLine() ?: ""

    if (input.isEmpty()) {
        println("Пустая строка")
        return
    }

    val result = StringBuilder()
    var Char = input[0]
    var count: Int = 1

    for (i in 1 until input.length) {
        if (input[i] == Char) {
            val count1 = count++
        } else {
            result.append(Char)
            if (count > 1) result.append(count)
            Char = input[i]
            count = 1
        }
    }

    result.append(Char)
    if (count > 1) result.append(count)

    println("Результат: $result")
}