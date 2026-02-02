package com.distributed.networking;

public class TestEnvironnement {
    public static void main(String[] args) {
        System.out.println("✅ Java fonctionne correctement !");
        System.out.println("Version Java : " + System.getProperty("java.version"));
        System.out.println("Répertoire de travail : " + System.getProperty("user.dir"));
        
        System.out.println("\n=== Test des bibliothèques ===");
        
        // Test de la bibliothèque JSON
        try {
            Class.forName("com.google.gson.Gson");
            System.out.println("✅ Bibliothèque GSON disponible");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ GSON non trouvé");
        }
        
        // Test du serveur HTTP (intégré à Java)
        try {
            Class.forName("com.sun.net.httpserver.HttpServer");
            System.out.println("✅ API HttpServer disponible");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ HttpServer non trouvé");
        }
        
        // Test du module HTTP
        try {
            Class.forName("java.net.http.HttpClient");
            System.out.println("✅ HTTP Client (Java 11+) disponible");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ HTTP Client non trouvé");
        }
    }
}