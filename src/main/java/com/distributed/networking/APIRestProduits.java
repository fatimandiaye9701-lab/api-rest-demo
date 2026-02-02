package com.distributed.networking;

import com.distributed.networking.model.Produit;
import com.distributed.networking.model.ErreurAPI;
import com.distributed.networking.service.ProduitService;
import com.distributed.networking.util.ValidationProduit;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class APIRestProduits {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static final ProduitService produitService = new ProduitService();
    
    public static void main(String[] args) throws IOException {
        System.out.println("🚀 Démarrage de l'API REST Produits (Version Améliorée)...");
        System.out.println("📅 " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // Page d'accueil avec documentation
        server.createContext("/", new AccueilHandler());
        
        // API Produits - Collection
        server.createContext("/api/produits", new ProduitsHandler());
        
        // API Produits - Ressource spécifique
        server.createContext("/api/produits/", new ProduitHandler());
        
        // API Health Check
        server.createContext("/api/health", new HealthHandler());
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("✅ API REST démarrée sur http://localhost:8080");
        System.out.println("📊 " + produitService.compterProduits() + " produits disponibles");
        System.out.println("\n📡 Endpoints disponibles:");
        System.out.println("  GET    /                    - Documentation API");
        System.out.println("  GET    /api/health         - Vérification santé API");
        System.out.println("  GET    /api/produits       - Liste tous les produits");
        System.out.println("  GET    /api/produits/{id}  - Obtenir un produit spécifique");
        System.out.println("  POST   /api/produits       - Créer un nouveau produit");
        System.out.println("  PUT    /api/produits/{id}  - Mettre à jour un produit");
        System.out.println("  DELETE /api/produits/{id}  - Supprimer un produit");
    }
    
    static class AccueilHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            logRequete(exchange);
            
            String html = "<html>" +
                        "<head><title>API REST Produits - Documentation</title>" +
                        "<style>" +
                        "body { font-family: Arial, sans-serif; margin: 40px; line-height: 1.6; }" +
                        "h1 { color: #2c3e50; border-bottom: 3px solid #3498db; padding-bottom: 10px; }" +
                        "h2 { color: #34495e; margin-top: 30px; }" +
                        "code { background: #f8f9fa; padding: 2px 6px; border-radius: 3px; }" +
                        ".endpoint { margin: 15px 0; padding: 15px; background: #e8f4f8; border-left: 4px solid #3498db; }" +
                        ".success { background: #d4edda; border-color: #28a745; }" +
                        ".error { background: #f8d7da; border-color: #dc3545; }" +
                        ".info { background: #d1ecf1; border-color: #17a2b8; }" +
                        "pre { background: #2c3e50; color: #ecf0f1; padding: 15px; border-radius: 5px; overflow-x: auto; }" +
                        ".method { display: inline-block; padding: 3px 8px; border-radius: 3px; font-weight: bold; margin-right: 5px; }" +
                        ".get { background: #61affe; color: white; }" +
                        ".post { background: #49cc90; color: white; }" +
                        ".put { background: #fca130; color: white; }" +
                        ".delete { background: #f93e3e; color: white; }" +
                        "</style></head>" +
                        "<body>" +
                        "<h1>🎯 API REST Produits - Documentation</h1>" +
                        "<p>API REST complète pour la gestion des produits</p>" +
                        
                        "<h2>📋 Endpoints disponibles</h2>" +
                        "<div class='endpoint'><span class='method get'>GET</span> <code>/api/produits</code> - Liste tous les produits</div>" +
                        "<div class='endpoint'><span class='method get'>GET</span> <code>/api/produits/{id}</code> - Obtenir un produit spécifique</div>" +
                        "<div class='endpoint'><span class='method post'>POST</span> <code>/api/produits</code> - Créer un nouveau produit</div>" +
                        "<div class='endpoint'><span class='method put'>PUT</span> <code>/api/produits/{id}</code> - Mettre à jour un produit</div>" +
                        "<div class='endpoint'><span class='method delete'>DELETE</span> <code>/api/produits/{id}</code> - Supprimer un produit</div>" +
                        "<div class='endpoint info'><span class='method get'>GET</span> <code>/api/health</code> - Vérification santé API</div>" +
                        
                        "<h2>🔧 Exemples de requêtes curl</h2>" +
                        "<pre>" +
                        "# 1. Liste des produits\n" +
                        "curl http://localhost:8080/api/produits\n\n" +
                        "# 2. Créer un produit\n" +
                        "curl -X POST http://localhost:8080/api/produits \\\n" +
                        "  -H \"Content-Type: application/json\" \\\n" +
                        "  -d '\n" +
                        "  {\n" +
                        "    \"nom\": \"Nouveau Produit\",\n" +
                        "    \"description\": \"Description du produit\",\n" +
                        "    \"prix\": 99.99,\n" +
                        "    \"stock\": 50\n" +
                        "  }'\n\n" +
                        "# 3. Tester une erreur\n" +
                        "curl -X POST http://localhost:8080/api/produits \\\n" +
                        "  -H \"Content-Type: application/json\" \\\n" +
                        "  -d '{\"nom\": \"\"}'" +
                        "</pre>" +
                        
                        "<h2>📊 Codes de statut HTTP</h2>" +
                        "<div class='endpoint success'><strong>200 OK</strong> - Requête réussie</div>" +
                        "<div class='endpoint success'><strong>201 Created</strong> - Ressource créée</div>" +
                        "<div class='endpoint error'><strong>400 Bad Request</strong> - Données invalides</div>" +
                        "<div class='endpoint error'><strong>404 Not Found</strong> - Ressource non trouvée</div>" +
                        "<div class='endpoint error'><strong>405 Method Not Allowed</strong> - Méthode non supportée</div>" +
                        "<div class='endpoint error'><strong>500 Internal Server Error</strong> - Erreur serveur</div>" +
                        "</body></html>";
            
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            envoyerReponse(exchange, 200, html);
        }
    }
    
    static class HealthHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            logRequete(exchange);
            
            String healthJson = String.format(
                "{\"status\":\"OK\",\"timestamp\":\"%s\",\"products\":%d}",
                LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                produitService.compterProduits()
            );
            
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
            envoyerReponseJSON(exchange, 200, healthJson);
        }
    }
    
    static class ProduitsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            logRequete(exchange);
            String method = exchange.getRequestMethod();
            
            switch (method) {
                case "GET":
                    handleGetAll(exchange);
                    break;
                case "POST":
                    handleCreate(exchange);
                    break;
                default:
                    envoyerErreur(exchange, 405, "Méthode non autorisée. Utilisez GET ou POST.");
            }
        }
        
        private void handleGetAll(HttpExchange exchange) throws IOException {
            try {
                List<Produit> produits = produitService.obtenirTousProduits();
                String json = gson.toJson(produits);
                envoyerReponseJSON(exchange, 200, json);
            } catch (Exception e) {
                envoyerErreur(exchange, 500, "Erreur serveur: " + e.getMessage());
            }
        }
        
        private void handleCreate(HttpExchange exchange) throws IOException {
            try {
                String body = lireCorps(exchange);
                
                if (body == null || body.trim().isEmpty()) {
                    envoyerErreur(exchange, 400, "Le corps de la requête est vide");
                    return;
                }
                
                Produit produit = gson.fromJson(body, Produit.class);
                
                // Validation
                String erreurValidation = ValidationProduit.valider(produit);
                if (erreurValidation != null) {
                    envoyerErreur(exchange, 400, erreurValidation);
                    return;
                }
                
                Produit produitCree = produitService.creerProduit(produit);
                String json = gson.toJson(produitCree);
                
                exchange.getResponseHeaders().set("Location", "/api/produits/" + produitCree.getId());
                envoyerReponseJSON(exchange, 201, json);
                
            } catch (com.google.gson.JsonSyntaxException e) {
                envoyerErreur(exchange, 400, "JSON invalide: " + e.getMessage());
            } catch (Exception e) {
                envoyerErreur(exchange, 500, "Erreur serveur: " + e.getMessage());
            }
        }
    }
    
    static class ProduitHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            logRequete(exchange);
            String method = exchange.getRequestMethod();
            
            // Extraire l'ID
            String path = exchange.getRequestURI().getPath();
            String[] parts = path.split("/");
            
            if (parts.length < 4) {
                envoyerErreur(exchange, 400, "ID manquant dans l'URL");
                return;
            }
            
            String idStr = parts[3];
            String validationError = ValidationProduit.validerId(idStr);
            if (validationError != null) {
                envoyerErreur(exchange, 400, validationError);
                return;
            }
            
            int id = Integer.parseInt(idStr);
            
            switch (method) {
                case "GET":
                    handleGetById(exchange, id);
                    break;
                case "PUT":
                    handleUpdate(exchange, id);
                    break;
                case "DELETE":
                    handleDelete(exchange, id);
                    break;
                default:
                    envoyerErreur(exchange, 405, "Méthode non autorisée. Utilisez GET, PUT ou DELETE.");
            }
        }
        
        private void handleGetById(HttpExchange exchange, int id) throws IOException {
            try {
                Produit produit = produitService.obtenirProduitParId(id);
                
                if (produit != null) {
                    String json = gson.toJson(produit);
                    envoyerReponseJSON(exchange, 200, json);
                } else {
                    envoyerErreur(exchange, 404, "Produit non trouvé avec l'ID: " + id);
                }
            } catch (Exception e) {
                envoyerErreur(exchange, 500, "Erreur serveur: " + e.getMessage());
            }
        }
        
        private void handleUpdate(HttpExchange exchange, int id) throws IOException {
            try {
                String body = lireCorps(exchange);
                
                if (body == null || body.trim().isEmpty()) {
                    envoyerErreur(exchange, 400, "Le corps de la requête est vide");
                    return;
                }
                
                Produit produit = gson.fromJson(body, Produit.class);
                
                // Validation
                String erreurValidation = ValidationProduit.valider(produit);
                if (erreurValidation != null) {
                    envoyerErreur(exchange, 400, erreurValidation);
                    return;
                }
                
                Produit produitMaj = produitService.mettreAJourProduit(id, produit);
                if (produitMaj != null) {
                    String json = gson.toJson(produitMaj);
                    envoyerReponseJSON(exchange, 200, json);
                } else {
                    envoyerErreur(exchange, 404, "Produit non trouvé avec l'ID: " + id);
                }
                
            } catch (com.google.gson.JsonSyntaxException e) {
                envoyerErreur(exchange, 400, "JSON invalide: " + e.getMessage());
            } catch (Exception e) {
                envoyerErreur(exchange, 500, "Erreur serveur: " + e.getMessage());
            }
        }
        
        private void handleDelete(HttpExchange exchange, int id) throws IOException {
            try {
                boolean supprime = produitService.supprimerProduit(id);
                
                if (supprime) {
                    String json = String.format(
                        "{\"message\":\"Produit %d supprimé\",\"id\":%d}",
                        id, id
                    );
                    envoyerReponseJSON(exchange, 200, json);
                } else {
                    envoyerErreur(exchange, 404, "Produit non trouvé avec l'ID: " + id);
                }
            } catch (Exception e) {
                envoyerErreur(exchange, 500, "Erreur serveur: " + e.getMessage());
            }
        }
    }
    
    // Méthodes utilitaires
    private static String lireCorps(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        byte[] bytes = is.readAllBytes();
        return new String(bytes, StandardCharsets.UTF_8);
    }
    
    private static void envoyerReponseJSON(HttpExchange exchange, int code, String json) 
            throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(code, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
    
    private static void envoyerReponse(HttpExchange exchange, int code, String texte) 
            throws IOException {
        byte[] bytes = texte.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(code, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
    
    private static void envoyerErreur(HttpExchange exchange, int code, String message) 
            throws IOException {
        ErreurAPI erreur = new ErreurAPI(code, message, exchange.getRequestURI().getPath());
        String json = gson.toJson(erreur);
        envoyerReponseJSON(exchange, code, json);
    }
    
    private static void logRequete(HttpExchange exchange) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();
        
        System.out.printf("[%s] %s %s%n", timestamp, method, path);
    }
}