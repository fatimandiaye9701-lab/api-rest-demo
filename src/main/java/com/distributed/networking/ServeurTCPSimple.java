package com.distributed.networking;

import java.io.*;
import java.net.*;

public class ServeurTCPSimple {
    public static void main(String[] args) {
        System.out.println("=== SERVEUR TCP ===");
        System.out.println("D?marrage sur port 5000...");
        
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("? Serveur d?marr? !");
            
            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {
                    System.out.println("\nClient connect?: " + clientSocket.getInetAddress());
                    
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                    
                    String message = in.readLine();
                    System.out.println("Message: " + message);
                    
                    if ("exit".equalsIgnoreCase(message)) {
                        out.println("Au revoir");
                        continue;
                    }
                    
                    out.println("ECHO: " + message);
                    System.out.println("R?ponse envoy?e");
                    
                } catch (Exception e) {
                    System.out.println("Erreur client: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur serveur: " + e.getMessage());
        }
    }
}