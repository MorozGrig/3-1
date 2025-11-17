fun main() {
    print("Введите количество строк: ")
    val rows = readln().toInt()
    print("Введите количество столбцов: ")
    val cols = readln().toInt()
    val array = Array(rows) { IntArray(cols) }
    val digits = mutableSetOf<Char>()

    for (i in 0 until rows) {
        for (j in 0 until cols) {
            while (true) {
                print("Введите трёхзначное число [$i;$j]: ")
                val input = readln()
                if (input.length != 3 || !input.all { it.isDigit() }) {
                    println("Ошибка: введите корректное трёхзначное число!")
                    continue
                }
                val num = input.toIntOrNull()
                if (num == null) {
                    println("Ошибка: введено не число!")
                    continue
                }
                array[i][j] = num
                digits.addAll(input.toCharArray().toList())
                break
            }
        }
    }

    println("Введённый массив:")
    for (row in array) {
        println(row.joinToString("\t"))
    }
    println("В массиве использовано ${digits.size} различных цифр")
}