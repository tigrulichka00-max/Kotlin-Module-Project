class NotesMenu(private val archive: Archive) : Menu<Note>("Архив '${archive.name}':") {
    init {
        updateMenuItems()
    }

    private fun updateMenuItems() {
        items.clear()
        addItem("Создать заметку") { onCreate() }
        archive.notes.forEachIndexed { index, noteItem ->
            addItem(noteItem.title) { onNoteSelected(index) }
        }
        addItem("Назад") { onExit() }
    }

    override fun onCreate(): Boolean {
        print("Введите название заметки: ")
        val title = scanner.nextLine().trim()

        if (title.isEmpty()) {
            println("Ошибка: название не может быть пустым!")
            return false
        }

        print("Введите текст заметки: ")
        val content = scanner.nextLine().trim()

        if (content.isEmpty()) {
            println("Ошибка: текст не может быть пустым!")
            return false
        }

        val newNote = Note(title, content)
        archive.notes.add(newNote)
        println("Заметка '$title' создана!")

        updateMenuItems()
        return false
    }

    private fun onNoteSelected(index: Int): Boolean {
        val selectedNote = archive.notes[index]
        println("\n=== ${selectedNote.title} ===")
        println(selectedNote.content)
        println("\nНажмите Enter для возврата...")
        scanner.nextLine()
        return false
    }

    override fun onExit(): Boolean {
        return true
    }
}
