class ArchiveMenu : Menu<Archive>("Список архивов:") {
    private val archives = mutableListOf<Archive>()

    init {
        updateMenuItems()
    }

    private fun updateMenuItems() {
        items.clear()
        addItem("Создать архив") { onCreate() }
        archives.forEachIndexed { index, arch ->
            addItem(arch.name) { onArchiveSelected(index) }
        }
        addItem("Выйти из программы") { onExit() }
    }

    override fun onCreate(): Boolean {
        print("Введите название архива: ")
        val name = scanner.nextLine().trim()

        if (name.isEmpty()) {
            println("Ошибка: название не может быть пустым!")
            return false
        }

        val newArchive = Archive(name)
        archives.add(newArchive)
        println("Архив '$name' создан!")

        updateMenuItems()
        return false
    }

    private fun onArchiveSelected(index: Int): Boolean {
        val selectedArchive = archives[index]
        val notesMenu = NotesMenu(selectedArchive)
        notesMenu.show()
        return false
    }

    override fun onExit(): Boolean {
        println("Выход из программы.")
        return true
    }
}
