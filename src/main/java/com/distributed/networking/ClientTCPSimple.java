package com.distributed.networking;

import java.io.*;
import java.net.*;

public class ClientTCPSimple {
    public static void main(String[] args) {
        System.out.println("=== CLIENT TCP ===");
        System.out.println("Connexion ? localhost:5000...");
        
        try (Socket socket = new Socket("localhost", 5000)) {
            System.out.println("? Connect? !");
            
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
            
            System.out.println("\nTapez un message (ou 'exit' pour quitter):");
            
            while (true) {
                System.out.print("> ");
                String message = console.readLine();
                
                if (message == null || message.equalsIgnoreCase("exit")) {
                    out.println("exit");
                    System.out.println("D?connexion...");
                    break;
                }
                
                out.println(message);
                System.out.println("Envoy?: " + message);
                
                String response = in.readLine();
                System.out.println("R?ponse: " + response);
            }
            
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}