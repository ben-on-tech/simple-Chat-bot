import java.net.*;
import java.io.*;

public class ChatBotServer {
    private static final int PORT = 8080;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("ChatBot Server started. Listening on port " + PORT + "...");
            
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress().getHostAddress());
                
                
                new Thread(new ClientHandler(clientSocket)).start();
            }

        } catch (IOException e) {
            System.err.println("Could not listen on port " + PORT);
            e.printStackTrace();
        }
    }
}


class ClientHandler implements Runnable {
    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try {
            
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);

            String clientMessage;
            out.println("SERVER: Hello! I'm the simple chatbot. Ask me something or type 'bye'.");

            
            while ((clientMessage = in.readLine()) != null) {
                System.out.println("CLIENT: " + clientMessage);
                String botResponse = generateBotResponse(clientMessage);
                out.println("SERVER: " + botResponse);

                if (clientMessage.equalsIgnoreCase("bye")) {
                    break;
                }
            }

        } catch (IOException e) {
           
            System.out.println("Client disconnected.");
        } finally {
           
            try {
                if (out != null) out.close();
                if (in != null) in.close();
                if (clientSocket != null) clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

   
    private String generateBotResponse(String message) {
        message = message.toLowerCase();
        
        if (message.contains("hello") || message.contains("hi")) {
            return "Hello there! How can I help you today?";
        } else if (message.contains("weather")) {
            return "I am just a simple Java program, I don't know the weather.";
        } else if (message.contains("java")) {
            return "Java is an amazing language for network programming! Just like this app.";
        } else if (message.contains("bye")) {
            return "Goodbye! The chat window will close now.";
        } else {
            return "I see you said: '" + message + "'. I don't have a specific answer for that.";
        }
    }
}