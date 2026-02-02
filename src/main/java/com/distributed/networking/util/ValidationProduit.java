package com.distributed.networking.util;

import com.distributed.networking.model.Produit;

public class ValidationProduit {
    public static String valider(Produit produit) {
        if (produit.getNom() == null || produit.getNom().trim().isEmpty()) {
            return "Le nom du produit est requis";
        }
        if (produit.getNom().length() > 100) {
            return "Le nom ne peut pas dépasser 100 caractères";
        }
        if (produit.getPrix() < 0) {
            return "Le prix doit être positif";
        }
        if (produit.getPrix() > 1000000) {
            return "Le prix ne peut pas dépasser 1 000 000";
        }
        if (produit.getStock() < 0) {
            return "Le stock ne peut pas être négatif";
        }
        if (produit.getStock() > 10000) {
            return "Le stock ne peut pas dépasser 10 000 unités";
        }
        return null; // Pas d'erreur
    }
    
    public static String validerId(String idStr) {
        if (idStr == null || idStr.isEmpty()) {
            return "L'ID est requis";
        }
        try {
            int id = Integer.parseInt(idStr);
            if (id <= 0) {
                return "L'ID doit être un nombre positif";
            }
            return null;
        } catch (NumberFormatException e) {
            return "L'ID doit être un nombre valide";
        }
    }
}