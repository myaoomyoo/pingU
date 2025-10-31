package com.pingu.server

import com.pingu.common.Message
import com.pingu.common.User
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.cio.*
import io.ktor.server.routing.*
import io.ktor.server.websocket.*
import io.ktor.websocket.*
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.time.Duration
import java.util.Collections
import java.util.UUID

class Connection(val session: DefaultWebSocketSession, val user: User)

val users = Collections.synchronizedSet<User>(LinkedHashSet())
val connections = Collections.synchronizedSet<Connection>(LinkedHashSet())

fun main() {
    embeddedServer(CIO, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(WebSockets) {
        pingPeriod = Duration.ofSeconds(15)
        timeout = Duration.ofSeconds(15)
        maxFrameSize = Long.MAX_VALUE
        masking = false
    }

    routing {
        webSocket("/chat/{username}") {
            val username = call.parameters["username"] ?: "user-${UUID.randomUUID()}"
            val user = User(id = UUID.randomUUID().toString(), username = username)
            users += user

            val thisConnection = Connection(this, user)
            connections += thisConnection
            try {
                for (frame in incoming) {
                    if (frame is Frame.Text) {
                        val text = frame.readText()
                        if (text.startsWith("/search ")) {
                            val query = text.substringAfter("/search ")
                            val results = users.filter { it.username.contains(query, ignoreCase = true) }
                            val response = Message(
                                id = UUID.randomUUID().toString(),
                                author = "Server",
                                content = "Search results: ${Json.encodeToString(results)}",
                                timestamp = System.currentTimeMillis()
                            )
                            thisConnection.session.send(Frame.Text(Json.encodeToString(response)))
                        } else if (text.startsWith("/dm ")) {
                            val parts = text.split(" ", limit = 3)
                            if (parts.size == 3) {
                                val recipientUsername = parts[1]
                                val content = parts[2]
                                val recipientConnection = connections.find { it.user.username == recipientUsername }
                                if (recipientConnection != null) {
                                    val message = Message(
                                        id = UUID.randomUUID().toString(),
                                        author = user.username,
                                        content = content,
                                        timestamp = System.currentTimeMillis()
                                    )
                                    recipientConnection.session.send(Frame.Text(Json.encodeToString(message)))
                                } else {
                                    val response = Message(
                                        id = UUID.randomUUID().toString(),
                                        author = "Server",
                                        content = "User '$recipientUsername' not found.",
                                        timestamp = System.currentTimeMillis()
                                    )
                                    thisConnection.session.send(Frame.Text(Json.encodeToString(response)))
                                }
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                println(e.localizedMessage)
            } finally {
                connections -= thisConnection
                users -= user
            }
        }
    }
}
