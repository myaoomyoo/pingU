package com.pingu.client

import com.googlecode.lanterna.TextColor
import com.googlecode.lanterna.gui2.*
import com.googlecode.lanterna.screen.Screen
import com.googlecode.lanterna.screen.TerminalScreen
import com.googlecode.lanterna.terminal.DefaultTerminalFactory
import com.googlecode.lanterna.terminal.Terminal

/**
 * Encapsulates all the logic for the Terminal User Interface (TUI).
 * This class is designed to be run in a real terminal, not the sandboxed environment.
 */
class Tui {

    private val terminal: Terminal = DefaultTerminalFactory().createTerminal()
    private val screen: Screen = TerminalScreen(terminal)
    private val gui = MultiWindowTextGUI(screen, DefaultWindowManager(), EmptySpace(TextColor.ANSI.BLACK))

    // UI components
    private val messageListBox = ActionListBox()
    private val contactListBox = ActionListBox()
    private val inputTextBox = TextBox()

    fun start() {
        screen.startScreen()

        val window = BasicWindow("PingU -- Terminal Chatroom")
        window.setHints(listOf(Window.Hint.FULL_SCREEN, Window.Hint.NO_DECORATIONS))

        // --- Layout ---
        val mainPanel = Panel(LinearLayout(Direction.VERTICAL))

        // Header
        val header = Panel(LinearLayout(Direction.HORIZONTAL))
        header.addComponent(Label("""
             <(〇_〇<)  PINGU
        """.trimIndent()).withBorder(Borders.singleLine()))
        mainPanel.addComponent(header.withBorder(Borders.singleLine("Header")))

        // Content
        val contentPanel = Panel(LinearLayout(Direction.HORIZONTAL))
        contentPanel.addComponent(messageListBox.withBorder(Borders.singleLine("Messages")))
        contentPanel.addComponent(contactListBox.withBorder(Borders.singleLine("Contacts")))
        mainPanel.addComponent(contentPanel)

        // Input
        mainPanel.addComponent(inputTextBox.withBorder(Borders.singleLine("Input")))

        window.component = mainPanel
        gui.addWindowAndWait(window)
    }

    /**
     * Adds a message to the message list box.
     * This is a placeholder and will be expanded to handle formatted messages.
     */
    fun addMessage(message: String) {
        // This would be run on the GUI thread in a real application
        // gui.getGUIThread().runInEventThread { ... }
        messageListBox.addItem(message, null)
    }

    /**
     * Updates the contact list.
     */
    fun updateContactList(contacts: List<String>) {
        contactListBox.clearItems()
        contacts.forEach {
            contactListBox.addItem(it, null)
        }
    }

    /**
     * Returns the current text from the input box and clears it.
     */
    fun getInput(): String {
        val text = inputTextBox.text
        inputTextBox.text = ""
        return text
    }

    fun stop() {
        screen.stopScreen()
    }
}
