package com.pingu.client

import com.pingu.common.Message
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.websocket.*
import io.ktor.websocket.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.util.*

fun main() = runBlocking {
    println("--- PingU Client ---")
    println("This application is designed to run in a real terminal, not this sandboxed environment.")
    println("The UI will not be displayed, but the client will attempt to connect to the server.")
    println("--------------------")

    val client = HttpClient(CIO) {
        install(WebSockets)
    }

    val history = ChatHistory("pingu-history.json")
    val messages = history.load()

    println("--- Chat History ---")
    messages.forEach {
        println("${it.author}: ${it.content}")
    }
    println("--------------------")

    val username = "jules-${UUID.randomUUID().toString().take(4)}"

    try {
        client.webSocket(method = io.ktor.http.HttpMethod.Get, host = "localhost", port = 8080, path = "/chat/$username") {
            val messageOutputRoutine = launch {
                for (frame in incoming) {
                    if (frame is Frame.Text) {
                        val receivedText = frame.readText()
                        val message = Json.decodeFromString<Message>(receivedText)
                        messages.add(message)
                        history.save(messages)
                        println("${message.author}: ${message.content}")
                    }
                }
            }

            val userInputRoutine = launch {
                while (true) {
                    val line = withContext(Dispatchers.IO) {
                        readLine()
                    }
                    if (line == "/exit") {
                        close(CloseReason(CloseReason.Codes.NORMAL, "User exited"))
                        break
                    }
                    if (line != null) {
                        send(Frame.Text(line))
                    }
                }
            }

            userInputRoutine.join()
            messageOutputRoutine.join()
        }
    } catch (e: Exception) {
        println("Could not connect to server: ${e.localizedMessage}")
    } finally {
        client.close()
        println("Client closed.")
    }
}
