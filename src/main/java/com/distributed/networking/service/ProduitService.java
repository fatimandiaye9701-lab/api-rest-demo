package com.distributed.networking.service;

import com.distributed.networking.model.Produit;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ProduitService {
    private Map<Integer, Produit> produits = new ConcurrentHashMap<>();
    private AtomicInteger compteurId = new AtomicInteger(1);

    public ProduitService() {
        // Initialiser avec quelques produits de test
        creerProduit(new Produit(0, "Laptop Gaming", "Ordinateur portable gaming", 1299.99, 10));
        creerProduit(new Produit(0, "Souris sans fil", "Souris gaming RGB", 49.99, 50));
        creerProduit(new Produit(0, "Clavier mécanique", "Clavier mécanique RGB", 89.99, 25));
        System.out.println("📦 Base initialisée avec 3 produits");
    }

    // CREATE - Créer un nouveau produit
    public Produit creerProduit(Produit produit) {
        int id = compteurId.getAndIncrement();
        produit.setId(id);
        produits.put(id, produit);
        System.out.println("✨ Produit créé #" + id + ": " + produit.getNom());
        return produit;
    }

    // READ - Obtenir tous les produits
    public List<Produit> obtenirTousProduits() {
        List<Produit> liste = new ArrayList<>(produits.values());
        System.out.println("📋 " + liste.size() + " produits récupérés");
        return liste;
    }

    // READ - Obtenir un produit par ID
    public Produit obtenirProduitParId(int id) {
        Produit produit = produits.get(id);
        if (produit != null) {
            System.out.println("🔍 Produit trouvé #" + id + ": " + produit.getNom());
            return produit;
        } else {
            System.out.println("❌ Produit non trouvé - ID: " + id);
            return null;
        }
    }

    // UPDATE - Mettre à jour un produit
    public Produit mettreAJourProduit(int id, Produit produitMaj) {
        if (!produits.containsKey(id)) {
            System.out.println("❌ Échec mise à jour - ID non trouvé: " + id);
            return null;
        }
        produitMaj.setId(id);
        produits.put(id, produitMaj);
        System.out.println("🔄 Produit mis à jour #" + id + ": " + produitMaj.getNom());
        return produitMaj;
    }

    // DELETE - Supprimer un produit
    public boolean supprimerProduit(int id) {
        Produit supprime = produits.remove(id);
        if (supprime != null) {
            System.out.println("🗑️ Produit supprimé #" + id + ": " + supprime.getNom());
            return true;
        } else {
            System.out.println("❌ Échec suppression - ID non trouvé: " + id);
            return false;
        }
    }

    // Vérifier si un produit existe
    public boolean existe(int id) {
        return produits.containsKey(id);
    }

    // Compter le nombre de produits
    public int compterProduits() {
        return produits.size();
    }

    // Rechercher par nom
    public List<Produit> rechercherParNom(String terme) {
        List<Produit> resultats = new ArrayList<>();
        for (Produit p : produits.values()) {
            if (p.getNom().toLowerCase().contains(terme.toLowerCase())) {
                resultats.add(p);
            }
        }
        System.out.println("🔎 Recherche '" + terme + "': " + resultats.size() + " résultats");
        return resultats;
    }
}