class NoteScreen(private val note: Note) {
    fun show() {
        println("\n ${note.title}")
        println(note.content)
        println("\nНажмите Enter для возврата...")
        readLine()
    }
}