import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ChatBotClient {
    private static final String SERVER_ADDRESS = "127.0.0.1"; 
    private static final int SERVER_PORT = 8080;

    public static void main(String[] args) {
        try (
            
            Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
            
            
            BufferedReader serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter serverOut = new PrintWriter(socket.getOutputStream(), true);
            
           
            Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Connected to the ChatBot server.");
            
            
            System.out.println(serverIn.readLine()); 

            
            new Thread(() -> {
                try {
                    String serverResponse;
                    while ((serverResponse = serverIn.readLine()) != null) {
                        System.out.println(serverResponse);
                    }
                } catch (IOException e) {
                    
                    System.out.println("Server connection closed.");
                }
            }).start();
            
            
            String userInput;
            while (true) {
                System.out.print("You: ");
                userInput = scanner.nextLine();
                
                
                serverOut.println(userInput);

                if (userInput.equalsIgnoreCase("bye")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.err.println("Connection failed. Make sure the server is running.");
            e.printStackTrace();
        }
    }
}