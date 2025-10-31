package com.pingu.client

import com.pingu.common.Message
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

class ChatHistory(private val historyFileName: String) {

    private val historyFile = File(historyFileName)
    private val json = Json { prettyPrint = true }

    fun load(): MutableList<Message> {
        if (!historyFile.exists() || historyFile.readText().isBlank()) {
            return mutableListOf()
        }
        return json.decodeFromString(historyFile.readText())
    }

    fun save(messages: List<Message>) {
        historyFile.writeText(json.encodeToString(messages))
    }
}
