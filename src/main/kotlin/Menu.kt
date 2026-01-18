import java.util.Scanner

abstract class Menu<T>(protected val title: String) {
    protected val scanner = Scanner(System.`in`)
    protected val items = mutableListOf<Pair<String, () -> Boolean>>()

    protected fun addItem(label: String, action: () -> Boolean) {
        items.add(Pair(label, action))
    }

    fun show() {
        while (true) {
            println("\n${"-".repeat(20)}")
            println(title)
            items.forEachIndexed { index, pair ->
                println("${index + 1}. ${pair.first}")
            }
            print("Выберите пункт: ")

            try {
                val choice = scanner.nextLine().toInt() - 1
                if (choice in items.indices) {
                    val shouldExit = items[choice].second()
                    if (shouldExit) return
                } else {
                    println("Ошибка: неверный пункт меню!")
                }
            } catch (e: NumberFormatException) {
                println("Ошибка: введите число!")
            }
        }
    }

    abstract fun onCreate(): Boolean
    abstract fun onExit(): Boolean
}