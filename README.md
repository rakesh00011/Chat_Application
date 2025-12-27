# Java Chat Application

A simple multi-client chat application built with Java that allows multiple clients to communicate through a central server.

## Features

- Multiple clients can connect to the server simultaneously
- Real-time message broadcasting between all connected clients
- Client name identification
- Graceful disconnect handling
- Simple command-line interface

## How to Run

### Prerequisites

- Java Development Kit (JDK) 8 or higher installed
- Command line/terminal access

### Running the Server

1. Open a terminal/command prompt
2. Navigate to the project directory
3. Compile the server:
   ```
   javac ChatServer.java ClientHandler.java
   ```
4. Run the server:
   ```
   java ChatServer
   ```
   The server will start on port 12345 and wait for client connections.

### Running the Clients

1. Open **another** terminal/command prompt (you can open multiple for multiple clients)
2. Navigate to the project directory
3. Compile the client:
   ```
   javac ChatClient.java
   ```
4. Run the client:
   ```
   java ChatClient
   ```
5. Enter your name when prompted
6. Start typing messages! Messages will be broadcast to all other connected clients.

### Usage

- Type your message and press Enter to send
- Type `/quit` to disconnect from the server
- Messages from other clients will appear automatically

## Project Structure

- `ChatServer.java` - Main server that handles client connections
- `ClientHandler.java` - Manages individual client connections on the server
- `ChatClient.java` - Client application that connects to the server

## Example Session

**Terminal 1 (Server):**

```
Chat Server starting on port 12345...
Server is running and waiting for clients...
New client connected: /127.0.0.1
Alice has joined the chat
New client connected: /127.0.0.1
Bob has joined the chat
Alice: Hello everyone!
Bob: Hi Alice!
```

**Terminal 2 (Client 1 - Alice):**

```
Enter your name: Alice
Connected to server! Type '/quit' to exit.
Alice: Hello everyone!
Bob: Hi Alice!
```

**Terminal 3 (Client 2 - Bob):**

```
Enter your name: Bob
Connected to server! Type '/quit' to exit.
Alice has joined the chat
Alice: Hello everyone!
Bob: Hi Alice!
```

## Notes

- The server must be running before clients can connect
- Default server address is `localhost` (127.0.0.1)
- Default server port is `12345`
- To change the server address or port, modify the constants in `ChatClient.java` and `ChatServer.java`
