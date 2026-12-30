# Java-Day-102-Multithreaded-Chat-Application
# Java Day 102 - Multithreaded TCP Chat Application

## Description
A console-based Java chat application that allows multiple clients to communicate through a central TCP server.

## Features
- TCP client-server communication.
- Supports multiple connected clients.
- Uses a separate thread for each client.
- Broadcasts messages to connected clients.
- Allows clients to disconnect using `/exit`.

## Technologies Used
- Java
- Socket
- ServerSocket
- Multithreading
- ConcurrentHashMap
- BufferedReader
- PrintWriter

## Files
- `ChatServer.java` - Server application.
- `ChatClient.java` - Client application.

## How to Compile
```bash
javac ChatServer.java ChatClient.java
```

## How to Run
Start the server:
```bash
java ChatServer
```

Start each client in a separate terminal:
```bash
java ChatClient
```

## Learning Outcome
Learned TCP networking, socket programming, multithreading and client-server communication.

## Note
This is an educational local chat application. It does not provide authentication or encrypted communication.
