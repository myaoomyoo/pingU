# PingU 🐧 - Terminal Chatroom

PingU is a modern, terminal-styled peer-to-peer chat application written in Kotlin. It is inspired by the minimal, neon cyber-terminal aesthetic of [shubh.sh](https://shubh.sh/).

## Features

*   **One-to-One Messaging:** Send and receive direct messages with other users.
*   **User Discovery:** Find other users with the `/search` command.
*   **Persistent Chat History:** Your chat history is saved locally to a `pingu-history.json` file.
*   **Terminal User Interface:** A stylish, terminal-based UI built with Lanterna.

## Project Structure

The project is a Gradle multi-project build with three modules:

*   `server`: The Ktor WebSocket server that manages connections and messages.
*   `client`: The terminal-based UI application that users will run.
*   `common`: Shared data classes and logic used by both the client and server.

## How to Build and Run

### Prerequisites

*   Java 17 or higher
*   Gradle

### Build

To build the entire project, run the following command from the root directory:

```bash
./gradlew build
```

This will create executable JAR files in the `build/libs` directory of each module.

### Run the Server

To run the server, use the following command:

```bash
./gradlew :server:run
```

The server will start on `localhost:8080`.

### Run the Client

To run the client's core logic, use the following command:

```bash
./gradlew :client:run
```

**Note:** The client's Terminal User Interface (TUI) is built with the Lanterna library and is designed to run in a real terminal. The sandboxed development environment cannot run the TUI, so the client will run as a simple command-line application. In a real terminal, the TUI would be displayed.

## How to Use

1.  Start the server.
2.  Start two or more clients in separate terminals.
3.  Each client will be assigned a unique username (e.g., `jules-xxxx`).
4.  From one client, use the `/search` command to find another user. For example: `/search jules`
5.  Once you know another user's username, you can send them a direct message with the `/dm` command. For example: `/dm jules-abcd Hello!`
6.  The message will be delivered to the other user's client.
7.  Use `/exit` to close the client.
