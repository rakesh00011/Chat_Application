import java.io.*;
import java.net.*;
import java.util.Set;

/**
 * Handles individual client connections on the server
 */
public class ClientHandler implements Runnable {
    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private String clientName;
    private Set<ClientHandler> clients;

    public ClientHandler(Socket socket, Set<ClientHandler> clients) {
        this.socket = socket;
        this.clients = clients;
        try {
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);
        } catch (IOException e) {
            System.err.println("Error setting up client handler: " + e.getMessage());
        }
    }

    @Override
    public void run() {
        try {
            // Get client name
            clientName = reader.readLine();
            System.out.println(clientName + " has joined the chat");

            // Broadcast that client joined
            String joinMessage = clientName + " has joined the chat";
            broadcastToOthers(joinMessage);

            String message;
            while ((message = reader.readLine()) != null) {
                if (message.equalsIgnoreCase("/quit")) {
                    break;
                }
                String formattedMessage = clientName + ": " + message;
                System.out.println(formattedMessage);
                broadcastToOthers(formattedMessage);
            }
        } catch (IOException e) {
            System.err.println("Error reading from client: " + e.getMessage());
        } finally {
            try {
                socket.close();
                ChatServer.removeClient(this);
                String leaveMessage = clientName + " has left the chat";
                broadcastToOthers(leaveMessage);
            } catch (IOException e) {
                System.err.println("Error closing client socket: " + e.getMessage());
            }
        }
    }

    private void broadcastToOthers(String message) {
        for (ClientHandler client : clients) {
            if (client != this) {
                client.sendMessage(message);
            }
        }
    }

    public void sendMessage(String message) {
        writer.println(message);
    }
}
